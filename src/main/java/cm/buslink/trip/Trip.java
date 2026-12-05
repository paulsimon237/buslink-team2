
package cm.buslink.trip;

import cm.buslink.route.Route;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Trip {

    private String tripId;
    private Route route;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private BigDecimal fare;
    private int totalSeats;
    private int availableSeats;

    public Trip(String tripId, Route route,
                LocalDate travelDate, LocalTime departureTime,
                BigDecimal fare, int totalSeats,
                int availableSeats) {

        this.tripId = tripId;
        this.route = route;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.fare = fare;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public String getTripId() {
        return tripId;
    }

    public Route getRoute() {
        return route;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public BigDecimal getFare() {
        return fare;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
