import java.util.*;

public class RouteFinder {
    private Graph graph;

    public RouteFinder(Graph graph) {
        this.graph = graph;
    }

    // Returns the shortest path as a list of Locations (original, without traffic
    // factors)
    public List<Location> findShortestPath(Location start, Location end) {
        return findShortestPath(start, end, -1);
    }

    /**
     * DIJKSTRA'S ALGORITHM (Shortest Path)
     * ------------------------------------
     * Dijkstra's algorithm finds the shortest path from a start node to an end node
     * in a weighted graph.
     * It uses a priority queue to always expand the node with the currently known
     * shortest distance.
     * For each neighbor, it checks if a shorter path is found via the current node
     * and updates accordingly.
     * In this implementation, edge weights are adjusted for traffic factors
     * (location and time).
     *
     * Steps:
     * 1. Initialize all distances to infinity, except the start node (distance 0).
     * 2. Use a priority queue to repeatedly select the node with the smallest known
     * distance.
     * 3. For each neighbor, calculate the effective edge weight (including
     * traffic).
     * 4. If a shorter path to a neighbor is found, update its distance and previous
     * node.
     * 5. Repeat until the end node is reached or the queue is empty.
     * 6. Reconstruct the path by walking backwards from end to start using the
     * previous map.
     *
     * @param start The starting location
     * @param end   The destination location
     * @param hour  The hour of travel (for traffic factors), or -1 to ignore
     *              traffic
     * @return List of locations representing the shortest path from start to end
     */
    public List<Location> findShortestPath(Location start, Location end, int hour) {
        // Map to store the shortest known distance from start to each location
        Map<Location, Double> distances = new HashMap<>();
        // Map to store the previous location on the shortest path
        Map<Location, Location> previous = new HashMap<>();
        // Priority queue to select the next location with the smallest distance
        PriorityQueue<Location> queue = new PriorityQueue<>(Comparator.comparingDouble(distances::get));

        // Initialize all distances to infinity and previous to null
        for (Location loc : graph.getAllLocations()) {
            distances.put(loc, Double.POSITIVE_INFINITY);
            previous.put(loc, null);
        }
        // Distance to start is 0
        distances.put(start, 0.0);
        queue.add(start);

        // Main loop: process locations in order of shortest known distance
        while (!queue.isEmpty()) {
            Location current = queue.poll();
            // If we've reached the destination, stop
            if (current.equals(end))
                break;
            // For each neighbor of the current location
            for (Edge edge : graph.getEdges(current)) {
                Location neighbor = edge.getTo();
                // Calculate the effective weight of this edge, including traffic factors
                double locationFactor = hour >= 0 ? graph.getLocationTrafficFactor(neighbor.getName()) : 1.0;
                double timeFactor = hour >= 0 ? graph.getTimeTrafficFactor(hour) : 1.0;
                double totalTraffic = edge.getTrafficWeight() * locationFactor * timeFactor;
                double newDist = distances.get(current) + edge.getDistance() * totalTraffic;
                // If this path to neighbor is shorter, update shortest distance and path
                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    previous.put(neighbor, current);
                    queue.remove(neighbor); // Remove and re-add to update priority
                    queue.add(neighbor);
                }
            }
        }

        // Reconstruct the shortest path by walking backwards from end to start
        List<Location> path = new ArrayList<>();
        for (Location at = end; at != null; at = previous.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        // If the path only contains the end node and not the start, no path was found
        if (path.size() == 1 && !path.get(0).equals(start))
            return Collections.emptyList();
        return path;
    }

    // Returns total distance (meters) and estimated time (minutes) for a path,
    // considering traffic factors
    public double[] getDistanceAndTime(List<Location> path, int hour) {
        if (path == null || path.size() < 2)
            return new double[] { 0, 0, 0 };
        double totalDistance = 0.0;
        double totalTimeWalking = 0.0;
        double totalTimeCar = 0.0;
        double walkingSpeed = 5.6 * 1000 / 60; // 5.6 km/h in meters per minute
        double carSpeed = 30.0 * 1000 / 60; // 30 km/h in meters per minute
        for (int i = 0; i < path.size() - 1; i++) {
            Location from = path.get(i);
            Location to = path.get(i + 1);
            Edge edge = null;
            for (Edge e : graph.getEdges(from)) {
                if (e.getTo().equals(to)) {
                    edge = e;
                    break;
                }
            }
            if (edge != null) {
                double locationFactor = hour >= 0 ? graph.getLocationTrafficFactor(to.getName()) : 1.0;
                double timeFactor = hour >= 0 ? graph.getTimeTrafficFactor(hour) : 1.0;
                double totalTraffic = edge.getTrafficWeight() * locationFactor * timeFactor;
                double dist = edge.getDistance() * totalTraffic;
                totalDistance += dist;
                totalTimeWalking += dist / walkingSpeed;
                totalTimeCar += dist / carSpeed;
            }
        }
        return new double[] { totalDistance, totalTimeWalking, totalTimeCar };
    }
}
