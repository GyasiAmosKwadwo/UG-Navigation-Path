/**
 * EDGE CLASS (Graph Edge/Connection)
 * ---------------------------------
 * Represents a directed connection between two locations in the campus graph.
 * Each edge has a distance and traffic weight that affects travel time
 * calculations.
 */
public class Edge {
    private Location from; // Starting location of this edge
    private Location to; // Destination location of this edge
    private double distance; // Physical distance in meters
    private double trafficWeight; // Base traffic multiplier (1.0 = normal traffic)

    /**
     * Constructor: Create a new edge between two locations
     * 
     * @param from          Starting location
     * @param to            Destination location
     * @param distance      Physical distance in meters
     * @param trafficWeight Base traffic factor (1.0 = normal, >1.0 = congested)
     */
    public Edge(Location from, Location to, double distance, double trafficWeight) {
        this.from = from;
        this.to = to;
        this.distance = distance;
        this.trafficWeight = trafficWeight;
    }

    // Getter methods to access edge properties

    /**
     * @return The starting location of this edge
     */
    public Location getFrom() {
        return from;
    }

    /**
     * @return The destination location of this edge
     */
    public Location getTo() {
        return to;
    }

    /**
     * @return The physical distance of this edge in meters
     */
    public double getDistance() {
        return distance;
    }

    /**
     * @return The base traffic weight for this edge
     */
    public double getTrafficWeight() {
        return trafficWeight;
    }
}
