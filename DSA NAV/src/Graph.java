import java.util.*;

/**
 * GRAPH DATA STRUCTURE
 * -------------------
 * This class represents the campus as a graph where locations are nodes
 * (vertices)
 * and paths between them are edges. It uses an adjacency list representation
 * for
 * efficient storage and traversal of the graph structure.
 */
public class Graph {
    // Maps location names to Location objects for quick lookup
    private Map<String, Location> locations;

    // Adjacency list: maps each location to its list of outgoing edges
    private Map<Location, List<Edge>> adjList;

    // Traffic factors that affect travel time based on location popularity
    private Map<String, Double> locationTrafficFactors;

    // Traffic factors that affect travel time based on time of day
    private Map<Integer, Double> timeTrafficFactors;

    /**
     * Constructor: Initialize all data structures
     */
    public Graph() {
        locations = new HashMap<>();
        adjList = new HashMap<>();
        locationTrafficFactors = new HashMap<>();
        timeTrafficFactors = new HashMap<>();
    }

    /**
     * Add a new location (node) to the graph
     * Also initializes an empty adjacency list for this location
     */
    public void addLocation(Location location) {
        locations.put(location.getName(), location);
        adjList.putIfAbsent(location, new ArrayList<>());
    }

    /**
     * Add a directed edge from one location to another
     * 
     * @param from          Starting location
     * @param to            Destination location
     * @param distance      Physical distance in meters
     * @param trafficWeight Base traffic multiplier (1.0 = normal)
     */
    public void addEdge(Location from, Location to, double distance, double trafficWeight) {
        Edge edge = new Edge(from, to, distance, trafficWeight);
        adjList.get(from).add(edge);
    }

    /**
     * Get a location object by its name
     * 
     * @param name The name of the location to find
     * @return Location object or null if not found
     */
    public Location getLocation(String name) {
        return locations.get(name);
    }

    /**
     * Get all outgoing edges from a given location
     * 
     * @param location The starting location
     * @return List of edges from this location (empty list if none)
     */
    public List<Edge> getEdges(Location location) {
        return adjList.getOrDefault(location, new ArrayList<>());
    }

    /**
     * Get all locations in the graph
     * 
     * @return Collection of all location objects
     */
    public Collection<Location> getAllLocations() {
        return locations.values();
    }

    // ===============================
    // TRAFFIC FACTOR METHODS
    // ===============================

    /**
     * Set traffic factor for a specific location
     * Higher values mean more congested/slower travel
     * 
     * @param locationName Name of the location
     * @param factor       Traffic multiplier (1.0 = normal, >1.0 = congested)
     */
    public void setLocationTrafficFactor(String locationName, double factor) {
        locationTrafficFactors.put(locationName, factor);
    }

    /**
     * Get traffic factor for a location (defaults to 1.0 if not set)
     * 
     * @param locationName Name of the location
     * @return Traffic multiplier for this location
     */
    public double getLocationTrafficFactor(String locationName) {
        return locationTrafficFactors.getOrDefault(locationName, 1.0);
    }

    /**
     * Set traffic factor for a specific hour of the day
     * Higher values mean more congested travel during that time
     * 
     * @param hour   Hour of day (0-23)
     * @param factor Traffic multiplier (1.0 = normal, >1.0 = rush hour)
     */
    public void setTimeTrafficFactor(int hour, double factor) {
        timeTrafficFactors.put(hour, factor);
    }

    /**
     * Get traffic factor for a specific hour (defaults to 1.0 if not set)
     * 
     * @param hour Hour of day (0-23)
     * @return Traffic multiplier for this time
     */
    public double getTimeTrafficFactor(int hour) {
        return timeTrafficFactors.getOrDefault(hour, 1.0);
    }
}
