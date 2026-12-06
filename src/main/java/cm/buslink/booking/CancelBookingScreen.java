package cm.buslink.booking;

import cm.buslink.domain.Booking;
import java.io.PrintStream;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

/**
 * Counter menu option "4) Cancel booking": asks for the booking code, shows the booking,
 * asks the agent to confirm, then cancels it.
 */
public class CancelBookingScreen {

  private final CancellationService service;
  private final Scanner in;
  private final PrintStream out;

  /** Creates the screen; App passes its shared Scanner and System.out. */
  public CancelBookingScreen(CancellationService service, Scanner in, PrintStream out) {
    this.service = Objects.requireNonNull(service, "service");
    this.in = Objects.requireNonNull(in, "in");
    this.out = Objects.requireNonNull(out, "out");
  }

  /** Runs the screen once and returns to the menu. */
  public void show() {
    out.print("Booking code: ");
    String code = readLine();

    Booking booking;
    try {
      booking = service.checkCancellable(code);
    } catch (CancellationException e) {
      out.println("Cannot cancel: " + e.getMessage());
      return;
    }

    out.println("Booking   " + booking.getCode());
    out.println("Passenger " + booking.getPassengerName()
        + " (" + booking.getPassengerPhone() + ")");
    out.println("Trip      " + booking.getTripId() + ", seat " + booking.getSeatNumber());
    out.println("Departure " + booking.getDeparture().format(CancellationService.DISPLAY_FORMAT));
    out.println("Paid      " + booking.getPriceFcfa() + " FCFA");
    out.print("Cancel this booking? (y/n): ");

    String answer = readLine().trim().toLowerCase(Locale.ROOT);
    if (!answer.equals("y") && !answer.equals("yes")) {
      out.println("Not cancelled.");
      return;
    }

    try {
      Booking cancelled = service.cancel(booking.getCode());
      out.println("Booking " + cancelled.getCode() + " cancelled. Seat "
          + cancelled.getSeatNumber() + " on " + cancelled.getTripId() + " is free again.");
    } catch (CancellationException e) {
      out.println("Cannot cancel: " + e.getMessage());
    }
  }

  private String readLine() {
    return in.hasNextLine() ? in.nextLine() : "";
  }
}
