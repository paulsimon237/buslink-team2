package cm.buslink.payment;

/**
 * Raised when a payment request cannot be processed or validated.
 */
public class PaymentException extends RuntimeException {
  public PaymentException(String message) {
    super(message);
  }
}
