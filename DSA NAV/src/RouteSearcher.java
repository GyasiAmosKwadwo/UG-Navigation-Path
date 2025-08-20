import java.util.*;

/**
 * ROUTE SEARCHER (Landmark-based Route Search using DFS)
 * ------------------------------------------------------
 * This class finds routes from start to end that pass through a specified
 * landmark using depth-first search (DFS).
 * It is used to provide users with route options that include a significant
 * location (landmark).
 *
 * Steps:
 * 1. Start DFS from the start location, tracking the current path and visited
 * nodes.
 * 2. For each neighbor, recursively explore further paths, avoiding cycles.
 * 3. Mark if the landmark has been passed in the current path.
 * 4. When the end location is reached and the landmark was passed, add the path
 * to the results.
 * 5. Limit the number of results for performance.
 * 6. formatRouteWithLandmark highlights the landmark in the output.
 */
public class RouteSearcher {
    /**
     * Finds up to maxResults routes from start to end that pass through the given
     * landmark.
     * Each route will have the landmark highlighted (for display purposes).
     */
    public static List<List<Location>> findRoutesThroughLandmark(
            Location start, Location end, Location landmark, Graph graph, int maxResults) {
        List<List<Location>> results = new ArrayList<>();
        Deque<Location> path = new ArrayDeque<>();
        Set<Location> visited = new HashSet<>();
        dfs(start, end, landmark, graph, path, visited, results, maxResults, false);
        return results;
    }

    private static void dfs(Location current, Location end, Location landmark, Graph graph,
            Deque<Location> path, Set<Location> visited,
            List<List<Location>> results, int maxResults, boolean passedLandmark) {
        if (results.size() >= maxResults)
            return;
        path.addLast(current);
        visited.add(current);

        boolean nowPassedLandmark = passedLandmark || current.equals(landmark);

        if (current.equals(end) && nowPassedLandmark) {
            results.add(new ArrayList<>(path));
        } else {
            for (Edge edge : graph.getEdges(current)) {
                Location next = edge.getTo();
                if (!visited.contains(next)) {
                    dfs(next, end, landmark, graph, path, visited, results, maxResults, nowPassedLandmark);
                }
            }
        }

        path.removeLast();
        visited.remove(current);
    }

    /**
     * Formats a route, highlighting the landmark in brackets.
     */
    public static String formatRouteWithLandmark(List<Location> route, Location landmark) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < route.size(); i++) {
            Location loc = route.get(i);
            if (loc.equals(landmark)) {
                sb.append("[").append(loc.getName()).append("]");
            } else {
                sb.append(loc.getName());
            }
            if (i < route.size() - 1)
                sb.append(" -> ");
        }
        return sb.toString();
    }
}
