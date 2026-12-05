package cm.buslink.payment;

import java.util.Locale;
import java.util.UUID;

/**
 * Simulated MTN Mobile Money payment.
 */
public class MTNPaymentStrategy implements PaymentStrategy {
  @Override
  public PaymentMethod getMethod() {
    return PaymentMethod.MTN;
  }

  @Override
  public void validate(PaymentRequest request) {
    validateAmount(request);
    String phone = normalizePhone(request.getPhoneNumber());
    if (!phone.matches("(237)?(67|68|650|651|652|653|654)[0-9]{6,7}")) {
      throw new PaymentException("A valid MTN phone number is required");
    }
  }

  @Override
  public PaymentResult process(PaymentRequest request) {
    validate(request);
    String reference = "MTN-" + UUID.randomUUID().toString()
        .substring(0, 8)
        .toUpperCase(Locale.ROOT);
    return PaymentResult.success(
        reference,
        "MTN Mobile Money payment processed",
        request.getAmount());
  }

  static void validateAmount(PaymentRequest request) {
    if (request.getAmount().signum() <= 0) {
      throw new PaymentException("Payment amount must be greater than zero");
    }
  }

  static String normalizePhone(String phoneNumber) {
    return phoneNumber == null
        ? ""
        : phoneNumber.trim().replace("+", "").replace(" ", "").replace("-", "");
  }
}
