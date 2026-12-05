package cm.buslink.route;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RouteValidatorTest {

    @Test
    void shouldAcceptValidRoute() {
        Route route = new Route(
                "R001", "Bamenda", "Douala", 300.0
        );

        assertTrue(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectNullRoute() {
        assertFalse(RouteValidator.isValid(null));
    }

    @Test
    void shouldRejectEmptyRouteId() {
        Route route = new Route(
                "", "Bamenda", "Douala", 300.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectEmptyOrigin() {
        Route route = new Route(
                "R001", "", "Douala", 300.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectEmptyDestination() {
        Route route = new Route(
                "R001", "Bamenda", "", 300.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectSameOriginAndDestination() {
        Route route = new Route(
                "R001", "Bamenda", "bamenda", 300.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectZeroDistance() {
        Route route = new Route(
                "R001", "Bamenda", "Douala", 0.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldRejectNegativeDistance() {
        Route route = new Route(
                "R001", "Bamenda", "Douala", -100.0
        );

        assertFalse(RouteValidator.isValid(route));
    }

    @Test
    void shouldReturnValidationErrors() {
        Route route = new Route(
                "", "", "Douala", -100.0
        );

        List<String> errors = RouteValidator.validate(route);

        assertEquals(3, errors.size());
    }
}
