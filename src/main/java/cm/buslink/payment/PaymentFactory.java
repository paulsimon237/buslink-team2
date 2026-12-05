package cm.buslink.payment;

/**
 * Creates the strategy for a supported payment method.
 */
public final class PaymentFactory {
  private PaymentFactory() {
  }

  public static PaymentStrategy create(PaymentMethod method) {
    if (method == null) {
      throw new PaymentException("Payment method is required");
    }

    return switch (method) {
      case MTN -> new MTNPaymentStrategy();
      case ORANGE -> new OrangePaymentStrategy();
      case CASH -> new CashPaymentStrategy();
    };
  }

  public static PaymentStrategy create(String method) {
    if (method == null || method.trim().isEmpty()) {
      throw new PaymentException("Payment method is required");
    }

    try {
      return create(PaymentMethod.valueOf(method.trim().toUpperCase()));
    } catch (IllegalArgumentException exception) {
      throw new PaymentException(
          "Unsupported payment method: " + method.trim());
    }
  }
}
