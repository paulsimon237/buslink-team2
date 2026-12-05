package cm.buslink.payment;

import java.util.Locale;
import java.util.UUID;

/**
 * Simulated Orange Money payment.
 */
public class OrangePaymentStrategy implements PaymentStrategy {
  @Override
  public PaymentMethod getMethod() {
    return PaymentMethod.ORANGE;
  }

  @Override
  public void validate(PaymentRequest request) {
    MTNPaymentStrategy.validateAmount(request);
    String phone = MTNPaymentStrategy.normalizePhone(request.getPhoneNumber());
    if (!phone.matches("(237)?69[0-9]{7}")) {
      throw new PaymentException("A valid Orange Money phone number is required");
    }
  }

  @Override
  public PaymentResult process(PaymentRequest request) {
    validate(request);
    String reference = "ORG-" + UUID.randomUUID().toString()
        .substring(0, 8)
        .toUpperCase(Locale.ROOT);
    return PaymentResult.success(
        reference,
        "Orange Money payment processed",
        request.getAmount());
  }
}
