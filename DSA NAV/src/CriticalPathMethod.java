import java.util.*;

/**
 * CRITICAL PATH METHOD (Longest Path in DAG)
 * -----------------------------------------
 * The Critical Path Method finds the longest path (critical path) between two
 * nodes in a directed acyclic graph (DAG).
 * In this context, it is used to determine the most time-consuming route
 * between two locations.
 * For general graphs, cycles are ignored to avoid infinite loops.
 *
 * Steps:
 * 1. Use depth-first search (DFS) to explore all possible paths from start to
 * end.
 * 2. For each path, calculate the total travel time (including traffic
 * factors).
 * 3. Track the path with the maximum time found so far (bestPath, maxTime).
 * 4. Ignore cycles by marking visited nodes.
 * 5. After DFS, bestPath contains the critical path and maxTime its duration.
 */
public class CriticalPathMethod {
    private Graph graph;
    private Set<Location> visited;
    private List<Location> bestPath;
    private double maxTime;

    public CriticalPathMethod(Graph graph) {
        this.graph = graph;
    }

    // Finds the critical (longest) path from start to end, considering traffic
    // factors
    public List<Location> findCriticalPath(Location start, Location end, int hour) {
        visited = new HashSet<>();
        bestPath = new ArrayList<>();
        maxTime = -1;
        List<Location> currentPath = new ArrayList<>();
        dfs(start, end, hour, 0.0, currentPath);
        return bestPath;
    }

    // Returns the time (in minutes) of the critical path
    public double getCriticalPathTime() {
        return maxTime;
    }

    // Depth-first search to find the longest path
    private void dfs(Location current, Location end, int hour, double currentTime, List<Location> path) {
        visited.add(current);
        path.add(current);
        if (current.equals(end)) {
            if (currentTime > maxTime) {
                maxTime = currentTime;
                bestPath = new ArrayList<>(path);
            }
        } else {
            for (Edge edge : graph.getEdges(current)) {
                Location neighbor = edge.getTo();
                if (!visited.contains(neighbor)) {
                    double locationFactor = hour >= 0 ? graph.getLocationTrafficFactor(neighbor.getName()) : 1.0;
                    double timeFactor = hour >= 0 ? graph.getTimeTrafficFactor(hour) : 1.0;
                    double totalTraffic = edge.getTrafficWeight() * locationFactor * timeFactor;
                    double dist = edge.getDistance() * totalTraffic;
                    double walkingSpeed = 5.6 * 1000 / 60; // meters per minute
                    double time = dist / walkingSpeed;
                    dfs(neighbor, end, hour, currentTime + time, path);
                }
            }
        }
        path.remove(path.size() - 1);
        visited.remove(current);
    }
}
