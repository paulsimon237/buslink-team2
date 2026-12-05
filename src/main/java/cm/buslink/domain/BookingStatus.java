package cm.buslink.domain;

/** Lifecycle states of a booking. */
public enum BookingStatus {
  /** Ticket paid and seat reserved. */
  CONFIRMED,
  /** Passenger has boarded; the booking can no longer be cancelled. */
  CHECKED_IN,
  /** Booking cancelled; the seat is free again. */
  CANCELLED
}
