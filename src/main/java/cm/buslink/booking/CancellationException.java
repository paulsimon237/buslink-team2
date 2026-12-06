package cm.buslink.booking;

/** Thrown when a booking cannot be cancelled. The message is safe to show to the agent. */
public class CancellationException extends RuntimeException {

  public CancellationException(String message) {
    super(message);
  }
}
