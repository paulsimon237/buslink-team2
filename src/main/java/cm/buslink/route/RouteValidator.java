package cm.buslink.route;

import java.util.ArrayList;
import java.util.List;

public class RouteValidator {

    public static List<String> validate(Route route) {

        List<String> errors = new ArrayList<>();

        if (route == null) {
            errors.add("Route cannot be null.");
            return errors;
        }

        if (route.getRouteId() == null ||
                route.getRouteId().isBlank()) {
            errors.add("Route ID is required.");
        }

        if (route.getOrigin() == null ||
                route.getOrigin().isBlank()) {
            errors.add("Origin is required.");
        }

        if (route.getDestination() == null ||
                route.getDestination().isBlank()) {
            errors.add("Destination is required.");
        }

        if (route.getOrigin() != null &&
                route.getDestination() != null &&
                route.getOrigin().trim().equalsIgnoreCase(
                    route.getDestination().trim())) {
            errors.add("Origin and destination cannot be the same.");
        }

        if (!Double.isFinite(route.getDistanceKm()) ||
                route.getDistanceKm() <= 0) {
            errors.add("Distance must be greater than zero.");
        }

        return errors;
    }

    public static boolean isValid(Route route) {
        return validate(route).isEmpty();
    }
}