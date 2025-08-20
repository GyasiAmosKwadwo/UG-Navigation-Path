import java.util.List;

/**
 * ROUTE RESULT FORMATTER
 * ----------------------
 * This utility class formats the output of different pathfinding algorithms
 * into readable strings for display in the GUI. Each algorithm has its own
 * formatting method that presents the results in a consistent, user-friendly
 * format.
 */
public class UGRouteResultFormatter {

    /**
     * Format the results of the Critical Path Method (longest path algorithm)
     * 
     * @param path        List of locations in the critical path
     * @param time        Total travel time for the path in minutes
     * @param displayTime String representation of the travel time
     * @return Formatted string showing the critical path and its duration
     */
    public static String formatCriticalPathResult(List<Location> path, double time, String displayTime) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Critical Path Method]\n");
        sb.append("Critical (longest) path (time: ").append(displayTime).append("):\n");

        // Build the path string with arrows between locations
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getName());
            if (i < path.size() - 1)
                sb.append(" -> ");
        }
        sb.append("\n");
        sb.append(String.format("Total travel time (walking, 5.6 km/h): %.1f minutes\n", time));
        sb.append("\n");
        return sb.toString();
    }

    /**
     * Format the results of Dijkstra's shortest path algorithm
     * 
     * @param path        List of locations in the shortest path
     * @param distTime    Array containing [distance, walking_time, driving_time]
     * @param displayTime String representation of the travel time
     * @return Formatted string showing the shortest path and travel times
     */
    public static String formatDijkstraResult(List<Location> path, double[] distTime, String displayTime) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Dijkstra's Algorithm]\n");
        sb.append("Shortest path (time: ").append(displayTime).append("):\n");

        // Build the path string with arrows between locations
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getName());
            if (i < path.size() - 1)
                sb.append(" -> ");
        }
        sb.append("\n");

        // Display distance and travel times for different modes
        sb.append(String.format("Total distance: %.2f meters\n", distTime[0]));
        sb.append(String.format("Estimated travel time (walking, 5.6 km/h): %.1f minutes\n", distTime[1]));
        sb.append(String.format("Estimated travel time (by car, 30 km/h): %.1f minutes\n", distTime[2]));
        sb.append("\n");
        return sb.toString();
    }

    /**
     * Format the results of the Floyd-Warshall all-pairs shortest path algorithm
     * 
     * @param path        List of locations in the shortest path
     * @param distTime    Array containing [distance, walking_time, driving_time]
     * @param displayTime String representation of the travel time
     * @return Formatted string showing the shortest path and travel times
     */
    public static String formatFloydWarshallResult(List<Location> path, double[] distTime, String displayTime) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Floyd-Warshall Algorithm]\n");
        sb.append("Shortest path (time: ").append(displayTime).append("):\n");

        // Build the path string with arrows between locations
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getName());
            if (i < path.size() - 1)
                sb.append(" -> ");
        }
        sb.append("\n");

        // Display distance and travel times for different modes
        sb.append(String.format("Total distance: %.2f meters\n", distTime[0]));
        sb.append(String.format("Estimated travel time (walking, 5.6 km/h): %.1f minutes\n", distTime[1]));
        sb.append(String.format("Estimated travel time (by car, 30 km/h): %.1f minutes\n", distTime[2]));
        sb.append("\n");
        return sb.toString();
    }
}
