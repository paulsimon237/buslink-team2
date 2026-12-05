package cm.buslink.route;

public class Route {

    private String routeId;
    private String origin;
    private String destination;
    private double distanceKm;

    public Route(String routeId, String origin,
                 String destination, double distanceKm) {
        this.routeId = routeId;
        this.origin = origin;
        this.destination = destination;
        this.distanceKm = distanceKm;
    }

    public String getRouteId() {
        return routeId;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistanceKm() {
        return distanceKm;
    }
}
