import java.util.*;

public class UGRouteApp {
    private Graph graph;
    private RouteFinder routeFinder;
    private Scanner scanner;

    public UGRouteApp() {
        graph = new Graph();
        CampusMap.initializeLocations(graph);
        routeFinder = new RouteFinder(graph);
        scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("Welcome to the UG Campus Route Finder!");
        System.out.println("Available locations:");
        for (Location loc : graph.getAllLocations()) {
            System.out.println(loc.getId() + ": " + loc.getName());
        }

        System.out.print("Enter the ID of your starting location: ");
        int startId = scanner.nextInt();
        System.out.print("Enter the ID of your destination: ");
        int endId = scanner.nextInt();

        Location start = null, end = null;
        for (Location loc : graph.getAllLocations()) {
            if (loc.getId() == startId)
                start = loc;
            if (loc.getId() == endId)
                end = loc;
        }

        if (start == null || end == null) {
            System.out.println("Invalid location ID(s).");
            return;
        }

        System.out.print("Enter the hour of travel (8-18, 24-hour format), or press Enter to use current hour: ");
        scanner.nextLine(); // consume leftover newline
        String hourInput = scanner.nextLine().trim();
        int hour;
        if (hourInput.isEmpty()) {
            hour = java.time.LocalTime.now().getHour();
            System.out.println("Using current hour: " + hour);
        } else {
            try {
                hour = Integer.parseInt(hourInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid hour. Using current hour.");
                hour = java.time.LocalTime.now().getHour();
            }
        }

        List<Location> path = routeFinder.findShortestPath(start, end, hour);
        if (path.isEmpty()) {
            System.out.println("No path found between the selected locations.");
        } else {
            System.out.println("Shortest path (considering traffic at hour " + hour + "):");
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i).getName());
                if (i < path.size() - 1)
                    System.out.print(" -> ");
            }
            System.out.println();
            double[] distTime = routeFinder.getDistanceAndTime(path, hour);
            System.out.printf("Total distance: %.2f meters\n", distTime[0]);
            System.out.printf("Estimated travel time (walking, 5.6 km/h): %.1f minutes\n", distTime[1]);
            System.out.printf("Estimated travel time (by car, 30 km/h): %.1f minutes\n", distTime[2]);
        }
    }
}
