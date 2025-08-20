## Algorithms Used in This Project

Below is a summary of the main algorithms implemented, with explanations, steps, class locations, and their usage in the project:

### 1. Dijkstra's Algorithm

**Class:** `RouteFinder`
**Explanation:** Finds the shortest path from a start node to an end node in a weighted graph using a priority queue.
**Steps:**

1. Initialize all distances to infinity, except the start node (distance 0).
2. Use a priority queue to repeatedly select the node with the smallest known distance.
3. For each neighbor, calculate the effective edge weight (including traffic).
4. If a shorter path to a neighbor is found, update its distance and previous node.
5. Repeat until the end node is reached or the queue is empty.
6. Reconstruct the path by walking backwards from end to start using the previous map.
   **Used for:** Calculating the shortest route between two locations, considering traffic factors.

### 2. Floyd-Warshall Algorithm

**Class:** `FloydWarshall`
**Explanation:** Computes the shortest paths between all pairs of nodes in a weighted graph using dynamic programming.
**Steps:**

1. Initialize the distance matrix: dist[u][v] = edge weight if edge exists, 0 if u==v, infinity otherwise.
2. For each node k, update dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]) for all pairs (i, j).
3. Maintain a 'next' matrix to reconstruct the actual shortest path.
4. After running, getShortestPath(start, end) reconstructs the path using the 'next' matrix.
   **Used for:** Calculating all-pairs shortest paths and comparing with Dijkstra's results.

### 3. Critical Path Method (Longest Path in DAG)

**Class:** `CriticalPathMethod`
**Explanation:** Finds the longest (critical) path between two nodes in a directed acyclic graph (DAG) using DFS.
**Steps:**

1. Use depth-first search (DFS) to explore all possible paths from start to end.
2. For each path, calculate the total travel time (including traffic factors).
3. Track the path with the maximum time found so far.
4. Ignore cycles by marking visited nodes.
5. After DFS, bestPath contains the critical path and maxTime its duration.
   **Used for:** Finding the most time-consuming (critical) route between two locations.

### 4. Route Generation (All Simple Paths using DFS)

**Class:** `RouteGenerator`
**Explanation:** Generates multiple possible routes (simple paths) between two locations using depth-first search (DFS).
**Steps:**

1. Start DFS from the start location, keeping track of the current path and visited nodes.
2. For each neighbor, recursively explore further paths, avoiding cycles.
3. When the end location is reached, add the current path to the list of all paths.
4. Limit the number of paths and maximum depth for performance.
5. After DFS, allPaths contains up to maxPaths simple routes from start to end.
   **Used for:** Providing users with alternative route options, not just the shortest or longest.

### 5. Merge Sort (for Route Sorting)

**Class:** `RouteSorter`
**Explanation:** Sorts lists of routes by total distance or arrival time using the Merge Sort algorithm.
**Steps:**

1. Recursively split the list of routes into halves until each sublist has one element.
2. Merge the sorted sublists by comparing total distance (or arrival time) for each route.
3. The merge step ensures the resulting list is sorted by the chosen criterion.
4. Two variants: mergeSortByDistance and mergeSortByArrivalTime, each using a custom merge function.
   **Used for:** Efficiently sorting route options by distance or arrival time for user display.

### 6. Landmark-based Route Search (DFS)

**Class:** `RouteSearcher`
**Explanation:** Finds routes from start to end that pass through a specified landmark using depth-first search (DFS).
**Steps:**

1. Start DFS from the start location, tracking the current path and visited nodes.
2. For each neighbor, recursively explore further paths, avoiding cycles.
3. Mark if the landmark has been passed in the current path.
4. When the end location is reached and the landmark was passed, add the path to the results.
5. Limit the number of results for performance.
6. formatRouteWithLandmark highlights the landmark in the output.
   **Used for:** Allowing users to select and view routes that pass through a significant landmark.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.
