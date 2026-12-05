package cm.buslink.booking;

import cm.buslink.domain.Booking;
import java.util.Optional;

/** Stores bookings and finds them by booking code. */
public interface BookingRepository {

  void save(Booking booking);

  Optional<Booking> findByCode(String code);
}
