package cm.buslink.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import cm.buslink.domain.Booking;
import cm.buslink.domain.BookingStatus;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CancellationServiceTest {

  private static final ZoneId ZONE = ZoneId.of("Africa/Douala");
  private static final LocalDateTime NOW = LocalDateTime.of(2026, 12, 4, 10, 0);

  private InMemoryBookingRepository repository;
  private CancellationService service;

  @BeforeEach
  void setUp() {
    repository = new InMemoryBookingRepository();
    Clock fixed = Clock.fixed(NOW.atZone(ZONE).toInstant(), ZONE);
    service = new CancellationService(repository, fixed);
  }

  private Booking bookingDepartingAt(LocalDateTime departure) {
    Booking booking = new Booking("BL-7Q2K", "YDE-DLA-0800", departure, 12,
        "Ngum", "677000111", 5000);
    repository.save(booking);
    return booking;
  }

  @Test
  void cancelsBookingMoreThan24HoursBeforeDeparture() {
    bookingDepartingAt(NOW.plusDays(2));

    Booking cancelled = service.cancel("BL-7Q2K");

    assertEquals(BookingStatus.CANCELLED, cancelled.getStatus());
    assertEquals(BookingStatus.CANCELLED, repository.findByCode("BL-7Q2K").get().getStatus());
  }

  @Test
  void cancelsBookingExactly24HoursBeforeDeparture() {
    bookingDepartingAt(NOW.plusHours(24));

    assertEquals(BookingStatus.CANCELLED, service.cancel("BL-7Q2K").getStatus());
  }

  @Test
  void refusesCancellationLessThan24HoursBeforeDeparture() {
    Booking booking = bookingDepartingAt(NOW.plusHours(23).plusMinutes(59));

    assertThrows(CancellationException.class, () -> service.cancel("BL-7Q2K"));
    assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
  }

  @Test
  void refusesCancellationAfterDeparture() {
    bookingDepartingAt(NOW.minusHours(1));

    assertThrows(CancellationException.class, () -> service.cancel("BL-7Q2K"));
  }

  @Test
  void refusesUnknownCode() {
    assertThrows(CancellationException.class, () -> service.cancel("BL-0000"));
  }

  @Test
  void refusesBlankCode() {
    assertThrows(CancellationException.class, () -> service.cancel("  "));
    assertThrows(CancellationException.class, () -> service.cancel(null));
  }

  @Test
  void refusesAlreadyCancelledBooking() {
    bookingDepartingAt(NOW.plusDays(2));
    service.cancel("BL-7Q2K");

    assertThrows(CancellationException.class, () -> service.cancel("BL-7Q2K"));
  }

  @Test
  void refusesCheckedInBooking() {
    bookingDepartingAt(NOW.plusDays(2)).checkIn();

    assertThrows(CancellationException.class, () -> service.cancel("BL-7Q2K"));
  }

  @Test
  void checkCancellableDoesNotChangeTheBooking() {
    Booking booking = bookingDepartingAt(NOW.plusDays(2));

    assertEquals(booking, service.checkCancellable("BL-7Q2K"));
    assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
  }

  @Test
  void checkCancellableAppliesThe24HourRule() {
    bookingDepartingAt(NOW.plusHours(3));

    assertThrows(CancellationException.class, () -> service.checkCancellable("BL-7Q2K"));
  }

  @Test
  void acceptsCodeInLowerCaseWithSpaces() {
    bookingDepartingAt(NOW.plusDays(2));

    assertEquals(BookingStatus.CANCELLED, service.cancel("  bl-7q2k ").getStatus());
  }
}
