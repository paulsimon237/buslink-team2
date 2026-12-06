package cm.buslink.booking;

import cm.buslink.domain.Booking;
import cm.buslink.domain.BookingStatus;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cancels bookings. A booking can be cancelled only while it is CONFIRMED and at least
 * 24 hours before the bus departs (the 24-hour rule).
 */
public class CancellationService {

  /** Minimum time between cancellation and departure. */
  public static final Duration CANCELLATION_DEADLINE = Duration.ofHours(24);

  /** How dates are shown to the agent, e.g. 06/12/2026 08:00. */
  public static final DateTimeFormatter DISPLAY_FORMAT =
      DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

  private static final Logger LOG = LoggerFactory.getLogger(CancellationService.class);

  private final BookingRepository repository;
  private final Clock clock;

  public CancellationService(BookingRepository repository) {
    this(repository, Clock.systemDefaultZone());
  }

  /** Clock is injectable so tests can fix "now". */
  public CancellationService(BookingRepository repository, Clock clock) {
    this.repository = Objects.requireNonNull(repository, "repository");
    this.clock = Objects.requireNonNull(clock, "clock");
  }

  /**
   * Cancels the booking with the given code.
   *
   * @return the cancelled booking
   * @throws CancellationException if the code is unknown or the booking cannot be cancelled
   */
  public Booking cancel(String code) {
    Booking booking = checkCancellable(code);
    booking.cancel();
    repository.save(booking);
    LOG.info("Booking {} cancelled", booking.getCode());
    return booking;
  }

  /**
   * Finds the booking and checks every cancellation rule without changing anything, so the
   * agent can show the booking and ask the passenger to confirm first.
   *
   * @return the booking, which can be cancelled
   * @throws CancellationException if the code is unknown or the booking cannot be cancelled
   */
  public Booking checkCancellable(String code) {
    if (code == null || code.isBlank()) {
      throw new CancellationException("Please enter a booking code.");
    }
    Booking booking = repository.findByCode(code)
        .orElseThrow(() -> new CancellationException("No booking found with code " + code.trim()));

    if (booking.getStatus() == BookingStatus.CANCELLED) {
      throw new CancellationException("Booking " + booking.getCode() + " is already cancelled.");
    }
    if (booking.getStatus() == BookingStatus.CHECKED_IN) {
      throw new CancellationException(
          "Booking " + booking.getCode() + " is checked in and cannot be cancelled.");
    }

    LocalDateTime now = LocalDateTime.now(clock);
    LocalDateTime deadline = booking.getDeparture().minus(CANCELLATION_DEADLINE);
    if (now.isAfter(deadline)) {
      throw new CancellationException("Too late to cancel " + booking.getCode()
          + ": cancellations close 24 hours before departure ("
          + deadline.format(DISPLAY_FORMAT) + ").");
    }
    return booking;
  }
}
