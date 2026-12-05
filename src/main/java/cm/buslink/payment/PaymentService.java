package cm.buslink.payment;

import java.math.BigDecimal;

/**
 * Validates and processes payment requests.
 */
public class PaymentService {
  public PaymentResult process(PaymentRequest request) {
    if (request == null) {
      throw new PaymentException("Payment request is required");
    }
    if (request.getMethod() == null) {
      throw new PaymentException("Payment method is required");
    }
    if (request.getAmount() == null) {
      throw new PaymentException("Payment amount is required");
    }

    PaymentStrategy strategy = PaymentFactory.create(request.getMethod());
    return strategy.process(request);
  }

  public PaymentResult process(
      PaymentMethod method,
      BigDecimal amount,
      String phoneNumber) {
    return process(new PaymentRequest(method, amount, phoneNumber));
  }

  public PaymentResult process(
      String method,
      double amount,
      String phoneNumber) {
    PaymentStrategy strategy = PaymentFactory.create(method);
    return process(new PaymentRequest(
        strategy.getMethod(),
        BigDecimal.valueOf(amount),
        phoneNumber));
  }

  public void validate(PaymentRequest request) {
    if (request == null) {
      throw new PaymentException("Payment request is required");
    }
    PaymentFactory.create(request.getMethod()).validate(request);
  }
}
