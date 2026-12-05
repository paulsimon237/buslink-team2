package cm.buslink.payment;

import java.util.Locale;
import java.util.UUID;

/**
 * Cash payment at the counter.
 */
public class CashPaymentStrategy implements PaymentStrategy {
  @Override
  public PaymentMethod getMethod() {
    return PaymentMethod.CASH;
  }

  @Override
  public void validate(PaymentRequest request) {
    MTNPaymentStrategy.validateAmount(request);
  }

  @Override
  public PaymentResult process(PaymentRequest request) {
    validate(request);
    String reference = "CASH-" + UUID.randomUUID().toString()
        .substring(0, 8)
        .toUpperCase(Locale.ROOT);
    return PaymentResult.success(
        reference,
        "Cash payment recorded",
        request.getAmount());
  }
}
