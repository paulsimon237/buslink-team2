package cm.buslink.booking;

import cm.buslink.domain.Booking;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Keeps bookings in memory; they are lost when the application exits. */
public class InMemoryBookingRepository implements BookingRepository {

  private final Map<String, Booking> bookings = new ConcurrentHashMap<>();

  @Override
  public void save(Booking booking) {
    bookings.put(normalize(booking.getCode()), booking);
  }

  @Override
  public Optional<Booking> findByCode(String code) {
    if (code == null) {
      return Optional.empty();
    }
    return Optional.ofNullable(bookings.get(normalize(code)));
  }

  private static String normalize(String code) {
    return code.trim().toUpperCase(Locale.ROOT);
  }
}
