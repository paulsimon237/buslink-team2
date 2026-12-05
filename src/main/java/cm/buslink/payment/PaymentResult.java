package cm.buslink.payment;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Outcome of a payment attempt.
 */
public final class PaymentResult {
  private final boolean successful;
  private final String reference;
  private final String message;
  private final BigDecimal amount;

  private PaymentResult(
      boolean successful,
      String reference,
      String message,
      BigDecimal amount) {
    this.successful = successful;
    this.reference = reference;
    this.message = Objects.requireNonNull(message, "message");
    this.amount = Objects.requireNonNull(amount, "amount");
  }

  public static PaymentResult success(
      String reference,
      String message,
      BigDecimal amount) {
    return new PaymentResult(true, reference, message, amount);
  }

  public static PaymentResult failure(String message, BigDecimal amount) {
    return new PaymentResult(false, null, message, amount);
  }

  public boolean isSuccessful() {
    return successful;
  }

  public String getReference() {
    return reference;
  }

  public String getMessage() {
    return message;
  }

  public BigDecimal getAmount() {
    return amount;
  }
}
