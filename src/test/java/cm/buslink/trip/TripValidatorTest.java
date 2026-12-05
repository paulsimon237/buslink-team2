
package cm.buslink.trip;

import cm.buslink.route.Route;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class TripValidatorTest {

    private Route validRoute() {
        return new Route(
                "R001", "Bamenda", "Douala", 300.0
        );
    }

    private Trip validTrip() {
        return new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );
    }

    @Test
    void shouldAcceptValidTrip() {
        assertTrue(TripValidator.isValid(validTrip()));
    }

    @Test
    void shouldRejectNullTrip() {
        assertFalse(TripValidator.isValid(null));
    }

    @Test
    void shouldRejectEmptyTripId() {
        Trip trip = new Trip(
                "",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectMissingRoute() {
        Trip trip = new Trip(
                "T001",
                null,
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectPastTravelDate() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().minusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectMissingTravelDate() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                null,
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectMissingDepartureTime() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                null,
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectZeroFare() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                BigDecimal.ZERO,
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectNegativeFare() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("-100"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectZeroTotalSeats() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                0,
                0
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectNegativeAvailableSeats() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                -1
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectAvailableSeatsGreaterThanTotalSeats() {
        Trip trip = new Trip(
                "T001",
                validRoute(),
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                80
        );

        assertFalse(TripValidator.isValid(trip));
    }

    @Test
    void shouldRejectInvalidRoute() {
        Route invalidRoute = new Route(
                "R002", "Bamenda", "Bamenda", 300.0
        );

        Trip trip = new Trip(
                "T001",
                invalidRoute,
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("15000"),
                70,
                45
        );

        assertFalse(TripValidator.isValid(trip));
    }
}