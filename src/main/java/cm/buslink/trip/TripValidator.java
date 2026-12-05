
package cm.buslink.trip;

import cm.buslink.route.RouteValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TripValidator {

    public static List<String> validate(Trip trip) {

        List<String> errors = new ArrayList<>();

        if (trip == null) {
            errors.add("Trip cannot be null.");
            return errors;
        }

        if (trip.getTripId() == null ||
                trip.getTripId().isBlank()) {
            errors.add("Trip ID is required.");
        }

        if (trip.getRoute() == null) {
            errors.add("Route is required.");
        } else if (!RouteValidator.isValid(trip.getRoute())) {
            errors.add("Trip must have a valid route.");
        }

        if (trip.getTravelDate() == null) {
            errors.add("Travel date is required.");
        } else if (trip.getTravelDate().isBefore(LocalDate.now())) {
            errors.add("Travel date cannot be in the past.");
        }

        if (trip.getDepartureTime() == null) {
            errors.add("Departure time is required.");
        }

        if (trip.getFare() == null ||
                trip.getFare().signum() <= 0) {
            errors.add("Fare must be greater than zero.");
        }

        if (trip.getTotalSeats() <= 0) {
            errors.add("Total seats must be greater than zero.");
        }

        if (trip.getAvailableSeats() < 0) {
            errors.add("Available seats cannot be negative.");
        }

        if (trip.getAvailableSeats() > trip.getTotalSeats()) {
            errors.add("Available seats cannot exceed total seats.");
        }

        return errors;
    }

    public static boolean isValid(Trip trip) {
        return validate(trip).isEmpty();
    }
}
