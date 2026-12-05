package cm.buslink.payment;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Details required to process a payment.
 */
public final class PaymentRequest {
  private final PaymentMethod method;
  private final BigDecimal amount;
  private final String phoneNumber;

  public PaymentRequest(PaymentMethod method, BigDecimal amount, String phoneNumber) {
    this.method = Objects.requireNonNull(method, "method");
    this.amount = Objects.requireNonNull(amount, "amount");
    this.phoneNumber = phoneNumber == null ? "" : phoneNumber.trim();
  }

  public PaymentRequest(PaymentMethod method, double amount, String phoneNumber) {
    this(method, BigDecimal.valueOf(amount), phoneNumber);
  }

  public PaymentMethod getMethod() {
    return method;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }
}
