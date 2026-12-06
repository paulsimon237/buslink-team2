package cm.buslink.domain;

import java.time.LocalDateTime;
import java.util.Objects;

/** A seat sold to one passenger on one trip, identified by its booking code (e.g. BL-7Q2K). */
public class Booking {

  private final String code;
  private final String tripId;
  private final LocalDateTime departure;
  private final int seatNumber;
  private final String passengerName;
  private final String passengerPhone;
  private final long priceFcfa;
  private BookingStatus status;

  /** Creates a confirmed booking. */
  public Booking(String code, String tripId, LocalDateTime departure, int seatNumber,
      String passengerName, String passengerPhone, long priceFcfa) {
    this.code = Objects.requireNonNull(code, "code");
    this.tripId = Objects.requireNonNull(tripId, "tripId");
    this.departure = Objects.requireNonNull(departure, "departure");
    this.seatNumber = seatNumber;
    this.passengerName = passengerName;
    this.passengerPhone = passengerPhone;
    this.priceFcfa = priceFcfa;
    this.status = BookingStatus.CONFIRMED;
  }

  /** Marks the booking as cancelled. The 24-hour rule is checked by CancellationService. */
  public void cancel() {
    if (status != BookingStatus.CONFIRMED) {
      throw new IllegalStateException(
          "Booking " + code + " is " + status + " and cannot be cancelled");
    }
    status = BookingStatus.CANCELLED;
  }

  /** Marks the passenger as boarded. */
  public void checkIn() {
    if (status != BookingStatus.CONFIRMED) {
      throw new IllegalStateException(
          "Booking " + code + " is " + status + " and cannot be checked in");
    }
    status = BookingStatus.CHECKED_IN;
  }

  public String getCode() {
    return code;
  }

  public String getTripId() {
    return tripId;
  }

  public LocalDateTime getDeparture() {
    return departure;
  }

  public int getSeatNumber() {
    return seatNumber;
  }

  public String getPassengerName() {
    return passengerName;
  }

  public String getPassengerPhone() {
    return passengerPhone;
  }

  public long getPriceFcfa() {
    return priceFcfa;
  }

  public BookingStatus getStatus() {
    return status;
  }
}
