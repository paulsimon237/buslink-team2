package cm.buslink.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class BookingTest {

  private Booking newBooking() {
    return new Booking("BL-7Q2K", "YDE-DLA-0800", LocalDateTime.of(2026, 12, 6, 8, 0), 12,
        "Ngum", "677000111", 5000);
  }

  @Test
  void newBookingIsConfirmed() {
    assertEquals(BookingStatus.CONFIRMED, newBooking().getStatus());
  }

  @Test
  void cancelChangesStatusToCancelled() {
    Booking booking = newBooking();
    booking.cancel();
    assertEquals(BookingStatus.CANCELLED, booking.getStatus());
  }

  @Test
  void cannotCancelTwice() {
    Booking booking = newBooking();
    booking.cancel();
    assertThrows(IllegalStateException.class, booking::cancel);
  }

  @Test
  void cannotCheckInCancelledBooking() {
    Booking booking = newBooking();
    booking.cancel();
    assertThrows(IllegalStateException.class, booking::checkIn);
  }
}
