package cm.buslink.payment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PaymentServiceTest {
  private PaymentService service;

  @BeforeEach
  void setUp() {
    service = new PaymentService();
  }

  @Test
  void processesCashPayment() {
    PaymentRequest request = new PaymentRequest(
        PaymentMethod.CASH,
        new BigDecimal("5000"),
        "");

    PaymentResult result = service.process(request);

    assertTrue(result.isSuccessful());
    assertTrue(result.getReference().startsWith("CASH-"));
  }

  @Test
  void processesMtnPayment() {
    PaymentRequest request = new PaymentRequest(
        PaymentMethod.MTN,
        new BigDecimal("5000"),
        "677000111");

    PaymentResult result = service.process(request);

    assertTrue(result.isSuccessful());
    assertTrue(result.getReference().startsWith("MTN-"));
  }

  @Test
  void processesOrangePayment() {
    PaymentRequest request = new PaymentRequest(
        PaymentMethod.ORANGE,
        new BigDecimal("5000"),
        "237690000111");

    PaymentResult result = service.process(request);

    assertTrue(result.isSuccessful());
    assertTrue(result.getReference().startsWith("ORG-"));
  }

  @Test
  void rejectsZeroAmount() {
    PaymentRequest request = new PaymentRequest(
        PaymentMethod.CASH,
        BigDecimal.ZERO,
        "");

    PaymentException exception = assertThrows(
        PaymentException.class,
        () -> service.process(request));

    assertEquals("Payment amount must be greater than zero", exception.getMessage());
  }

  @Test
  void rejectsInvalidMobileMoneyNumber() {
    PaymentRequest request = new PaymentRequest(
        PaymentMethod.MTN,
        new BigDecimal("5000"),
        "123");

    assertThrows(PaymentException.class, () -> service.process(request));
  }

  @Test
  void factoryCreatesRequestedStrategy() {
    assertEquals(
        CashPaymentStrategy.class,
        PaymentFactory.create("cash").getClass());
  }
}
