package cm.buslink.domain;

import java.util.regex.Pattern;

public final class Passenger {

  private static final Pattern CAMEROON_MOBILE_NUMBER =
      Pattern.compile("(?:\\+237)?6\\d{8}");

  private final String name;
  private final String phoneNumber;

  public Passenger(String name, String phoneNumber) {
    if (name == null) {
      throw new IllegalArgumentException("Passenger name must not be null");
    }
    if (phoneNumber == null) {
      throw new IllegalArgumentException("Passenger phone number must not be null");
    }

    this.name = name.strip();
    this.phoneNumber = phoneNumber.strip();

    if (this.name.isBlank()) {
      throw new IllegalArgumentException("Passenger name must not be blank");
    }
    if (!CAMEROON_MOBILE_NUMBER.matcher(this.phoneNumber).matches()) {
      throw new IllegalArgumentException(
          "Phone number must be a Cameroon mobile number with 9 digits, "
              + "optionally prefixed by +237");
    }
  }

  public String getName() {
    return name;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }
}
