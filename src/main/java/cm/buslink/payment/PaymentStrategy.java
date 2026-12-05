package cm.buslink.payment;

/**
 * Strategy for processing and validating a payment method.
 */
public interface PaymentStrategy {
  PaymentMethod getMethod();

  void validate(PaymentRequest request);

  PaymentResult process(PaymentRequest request);
}
