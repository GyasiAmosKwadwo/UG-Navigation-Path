import java.util.*;

/**
 * ROUTE GENERATOR (All Simple Paths using DFS)
 * --------------------------------------------
 * This class generates multiple possible routes (simple paths) between two
 * locations using depth-first search (DFS).
 * It is useful for providing users with alternative route options, not just the
 * shortest or longest.
 *
 * Steps:
 * 1. Start DFS from the start location, keeping track of the current path and
 * visited nodes.
 * 2. For each neighbor, recursively explore further paths, avoiding cycles.
 * 3. When the end location is reached, add the current path to the list of all
 * paths.
 * 4. Limit the number of paths and maximum depth for performance.
 * 5. After DFS, allPaths contains up to maxPaths simple routes from start to
 * end.
 */
public class RouteGenerator {
    private Graph graph;
    private List<List<Location>> allPaths;
    private Set<Location> visited;
    private int maxPaths;
    private int maxDepth;

    public RouteGenerator(Graph graph) {
        this.graph = graph;
        this.maxPaths = 10; // Limit for performance
        this.maxDepth = 10; // Prevent infinite loops
    }

    public List<List<Location>> generatePaths(Location start, Location end) {
        allPaths = new ArrayList<>();
        visited = new HashSet<>();
        List<Location> currentPath = new ArrayList<>();
        dfs(start, end, currentPath, 0);
        return allPaths;
    }

    private void dfs(Location current, Location end, List<Location> path, int depth) {
        if (allPaths.size() >= maxPaths || depth > maxDepth)
            return;
        visited.add(current);
        path.add(current);
        if (current.equals(end)) {
            allPaths.add(new ArrayList<>(path));
        } else {
            for (Edge edge : graph.getEdges(current)) {
                Location neighbor = edge.getTo();
                if (!visited.contains(neighbor)) {
                    dfs(neighbor, end, path, depth + 1);
                }
            }
        }
        path.remove(path.size() - 1);
        visited.remove(current);
    }
}
