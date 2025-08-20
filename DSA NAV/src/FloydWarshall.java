import java.util.*;

/**
 * FLOYD-WARSHALL ALGORITHM (All-Pairs Shortest Path)
 * --------------------------------------------------
 * The Floyd-Warshall algorithm computes the shortest paths between all pairs of
 * nodes in a weighted graph.
 * It uses dynamic programming to iteratively improve the shortest path between
 * every pair by considering each node as an intermediate point.
 *
 * Steps:
 * 1. Initialize the distance matrix: dist[u][v] = edge weight if edge exists, 0
 * if u==v, infinity otherwise.
 * 2. For each node k, update dist[i][j] = min(dist[i][j], dist[i][k] +
 * dist[k][j]) for all pairs (i, j).
 * 3. Maintain a 'next' matrix to reconstruct the actual shortest path.
 * 4. After running, getShortestPath(start, end) reconstructs the path using the
 * 'next' matrix.
 *
 * Usage: Call computeAllPairsShortestPaths() first, then getShortestPath(start,
 * end) as needed.
 */
public class FloydWarshall {
    private Graph graph;
    private Map<Location, Map<Location, Double>> dist;
    private Map<Location, Map<Location, Location>> next;

    public FloydWarshall(Graph graph) {
        this.graph = graph;
        dist = new HashMap<>();
        next = new HashMap<>();
    }

    // Computes shortest paths between all pairs of locations
    public void computeAllPairsShortestPaths() {
        List<Location> locations = new ArrayList<>(graph.getAllLocations());
        // Initialize distance and next matrices
        for (Location u : locations) {
            dist.put(u, new HashMap<>());
            next.put(u, new HashMap<>());
            for (Location v : locations) {
                if (u.equals(v)) {
                    dist.get(u).put(v, 0.0);
                } else {
                    dist.get(u).put(v, Double.POSITIVE_INFINITY);
                }
                next.get(u).put(v, null);
            }
        }
        // Set initial distances based on edges
        for (Location u : locations) {
            for (Edge edge : graph.getEdges(u)) {
                Location v = edge.getTo();
                dist.get(u).put(v, edge.getDistance() * edge.getTrafficWeight());
                next.get(u).put(v, v);
            }
        }
        // Floyd-Warshall main loop
        for (Location k : locations) {
            for (Location i : locations) {
                for (Location j : locations) {
                    double alt = dist.get(i).get(k) + dist.get(k).get(j);
                    if (alt < dist.get(i).get(j)) {
                        dist.get(i).put(j, alt);
                        next.get(i).put(j, next.get(i).get(k));
                    }
                }
            }
        }
    }

    // Returns the shortest path from start to end as a list of Locations
    public List<Location> getShortestPath(Location start, Location end) {
        if (next.get(start).get(end) == null) {
            return Collections.emptyList();
        }
        List<Location> path = new ArrayList<>();
        Location at = start;
        while (!at.equals(end)) {
            path.add(at);
            at = next.get(at).get(end);
        }
        path.add(end);
        return path;
    }

    // Returns the distance of the shortest path from start to end
    public double getShortestDistance(Location start, Location end) {
        return dist.get(start).get(end);
    }
}
