package cm.buslink.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import cm.buslink.domain.Booking;
import cm.buslink.domain.BookingStatus;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Scanner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CancelBookingScreenTest {

  private static final ZoneId ZONE = ZoneId.of("Africa/Douala");
  private static final LocalDateTime NOW = LocalDateTime.of(2026, 12, 4, 10, 0);

  private InMemoryBookingRepository repository;
  private CancellationService service;
  private Booking booking;

  @BeforeEach
  void setUp() {
    repository = new InMemoryBookingRepository();
    service = new CancellationService(repository,
        Clock.fixed(NOW.atZone(ZONE).toInstant(), ZONE));
    booking = new Booking("BL-7Q2K", "YDE-DLA-0800", NOW.plusDays(2), 12,
        "Ngum", "677000111", 5000);
    repository.save(booking);
  }

  private String run(String input) {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8);
    new CancelBookingScreen(service, new Scanner(input), out).show();
    return bytes.toString(StandardCharsets.UTF_8);
  }

  @Test
  void showsBookingAndCancelsWhenConfirmed() {
    String output = run("BL-7Q2K\ny\n");

    assertTrue(output.contains("Ngum (677000111)"));
    assertTrue(output.contains("06/12/2026 10:00"));
    assertTrue(output.contains("Booking BL-7Q2K cancelled. Seat 12 on YDE-DLA-0800 is free"));
    assertEquals(BookingStatus.CANCELLED, booking.getStatus());
  }

  @Test
  void keepsBookingWhenAgentAnswersNo() {
    String output = run("BL-7Q2K\nn\n");

    assertTrue(output.contains("Not cancelled."));
    assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
  }

  @Test
  void keepsBookingWhenInputEnds() {
    run("BL-7Q2K\n");

    assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
  }

  @Test
  void showsReasonForUnknownCode() {
    String output = run("BL-0000\n");

    assertTrue(output.contains("Cannot cancel: No booking found with code BL-0000"));
  }

  @Test
  void showsReasonWhenTooLate() {
    Booking soon = new Booking("BL-SOON", "YDE-DLA-0800", NOW.plusHours(5), 3,
        "Fon", "699000222", 5000);
    repository.save(soon);

    String output = run("BL-SOON\n");

    assertTrue(output.contains("Cannot cancel: Too late to cancel BL-SOON"));
    assertEquals(BookingStatus.CONFIRMED, soon.getStatus());
  }
}
