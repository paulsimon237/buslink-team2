package cm.buslink.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PassengerTest {

  @Test
  void acceptsLocalCameroonMobileNumberAndTrimsInputs() {
    Passenger passenger = new Passenger("  Ngum  ", " 677000111 ");

    assertEquals("Ngum", passenger.getName());
    assertEquals("677000111", passenger.getPhoneNumber());
  }

  @Test
  void acceptsCameroonMobileNumberWithCountryCode() {
    Passenger passenger = new Passenger("Ngum", "+237677000111");

    assertEquals("+237677000111", passenger.getPhoneNumber());
  }

  @Test
  void rejectsBlankName() {
    assertThrows(IllegalArgumentException.class, () -> new Passenger("  ", "677000111"));
  }

  @Test
  void rejectsNullNameOrPhoneNumber() {
    assertThrows(IllegalArgumentException.class, () -> new Passenger(null, "677000111"));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", null));
  }

  @Test
  void rejectsPhoneNumberThatIsNotCameroonMobileNumber() {
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "   "));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "67700011"));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "577000111"));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "237677000111"));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "+237 677000111"));
    assertThrows(IllegalArgumentException.class, () -> new Passenger("Ngum", "677-000-111"));
  }
}
