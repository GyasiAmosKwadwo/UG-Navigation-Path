import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UGRouteAppGUI extends JFrame {
    private JComboBox<String> startCombo;
    private JComboBox<String> endCombo;
    private JComboBox<String> hourCombo;
    private JComboBox<String> landmarkCombo;
    private JButton findRouteButton;
    private JTextArea resultArea;
    private Graph graph;
    private RouteFinder routeFinder;

    public UGRouteAppGUI() {
        setTitle("UG Campus Route Finder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(540, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Set a modern font for all components
        Font font = new Font("Segoe UI", Font.PLAIN, 15);
        UIManager.put("Label.font", font);
        UIManager.put("ComboBox.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextArea.font", font);

        graph = new Graph();
        CampusMap.initializeLocations(graph);
        routeFinder = new RouteFinder(graph);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Route Search"));
        inputPanel.setBackground(new Color(245, 248, 255));

        startCombo = new JComboBox<>();
        endCombo = new JComboBox<>();

        for (Location loc : graph.getAllLocations()) {
            startCombo.addItem(loc.getName());
            endCombo.addItem(loc.getName());
        }

        landmarkCombo = new JComboBox<>();
        landmarkCombo.addItem("None"); // Empty default option now says "None"
        for (Location loc : graph.getAllLocations()) {
            landmarkCombo.addItem(loc.getName());
        }

        hourCombo = new JComboBox<>();
        hourCombo.addItem("Current Time");
        for (int h = 8; h <= 18; h++) {
            hourCombo.addItem(String.format("%02d:00", h));
        }
        findRouteButton = new JButton("Find Route");
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setMargin(new Insets(8, 8, 8, 8));
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Route Details"));

        inputPanel.add(new JLabel("Start Location:"));
        inputPanel.add(startCombo);
        inputPanel.add(new JLabel("End Location:"));
        inputPanel.add(endCombo);
        inputPanel.add(new JLabel("Time of Travel:"));
        inputPanel.add(hourCombo);
        inputPanel.add(new JLabel("Landmark (optional):"));
        inputPanel.add(landmarkCombo);
        inputPanel.add(new JLabel());
        inputPanel.add(findRouteButton);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(230, 235, 245));
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        findRouteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                findRoute();
            }
        });
    }

    private void findRoute() {
        String startName = (String) startCombo.getSelectedItem();
        String endName = (String) endCombo.getSelectedItem();
        int hour;
        String hourSelected = (String) hourCombo.getSelectedItem();
        String displayTime;
        if (hourSelected.equals("Current Time")) {
            java.time.LocalTime now = java.time.LocalTime.now();
            hour = now.getHour();
            displayTime = now.toString().substring(0, 5); // HH:mm
        } else {
            hour = Integer.parseInt(hourSelected.substring(0, 2));
            displayTime = hourSelected;
        }
        Location start = graph.getLocation(startName);
        Location end = graph.getLocation(endName);
        String landmarkName = (String) landmarkCombo.getSelectedItem();
        Location landmark = (landmarkName != null && !landmarkName.equals("None")) ? graph.getLocation(landmarkName)
                : null;
        if (start == null || end == null) {
            resultArea.setText("Invalid locations selected.");
            return;
        }

        // Landmark-based search (if selected landmark is not start or end)
        StringBuilder sortedOutput = new StringBuilder();
        if (landmark != null && !landmarkName.equals(startName) && !landmarkName.equals(endName)) {
            List<List<Location>> landmarkRoutes = RouteSearcher.findRoutesThroughLandmark(start, end, landmark, graph,
                    10); // get more, sort, then pick top 3
            RouteSorter.mergeSortByDistance(landmarkRoutes, routeFinder, hour);
            sortedOutput.append("Top 3 routes passing through [" + landmark.getName() + "] (Sorted by Distance):\n");
            for (int i = 0; i < Math.min(3, landmarkRoutes.size()); i++) {
                String formatted = RouteSearcher.formatRouteWithLandmark(landmarkRoutes.get(i), landmark);
                double[] distTime = routeFinder.getDistanceAndTime(landmarkRoutes.get(i), hour);
                sortedOutput.append(String.format("Option %d: %s | Distance: %.2f m | Arrival Time: %.1f min\n", i + 1,
                        formatted, distTime[0], distTime[1]));
            }
            sortedOutput.append("\n");
        }
        // Generate multiple route options (all routes)
        RouteGenerator generator = new RouteGenerator(graph);
        List<List<Location>> allRoutes = generator.generatePaths(start, end);
        // Sort by distance
        RouteSorter.mergeSortByDistance(allRoutes, routeFinder, hour);
        sortedOutput.append("Sorted Route Options by Distance (Top 3):\n");
        sortedOutput.append("(Sorted using Merge Sort)\n\n");
        for (int i = 0; i < Math.min(3, allRoutes.size()); i++) {
            List<Location> route = allRoutes.get(i);
            double[] distTime = routeFinder.getDistanceAndTime(route, hour);
            sortedOutput.append(String.format("Option %d: ", i + 1));
            for (int j = 0; j < route.size(); j++) {
                sortedOutput.append(route.get(j).getName());
                if (j < route.size() - 1)
                    sortedOutput.append(" -> ");
            }
            sortedOutput
                    .append(String.format(" | Distance: %.2f m | Arrival Time: %.1f min\n", distTime[0], distTime[1]));
        }
        // Sort by arrival time
        RouteSorter.mergeSortByArrivalTime(allRoutes, routeFinder, hour);
        sortedOutput.append("\nSorted Route Options by Arrival Time (Top 3):\n");
        sortedOutput.append("(Sorted using Merge Sort)\n\n");
        for (int i = 0; i < Math.min(3, allRoutes.size()); i++) {
            List<Location> route = allRoutes.get(i);
            double[] distTime = routeFinder.getDistanceAndTime(route, hour);
            sortedOutput.append(String.format("Option %d: ", i + 1));
            for (int j = 0; j < route.size(); j++) {
                sortedOutput.append(route.get(j).getName());
                if (j < route.size() - 1)
                    sortedOutput.append(" -> ");
            }
            sortedOutput
                    .append(String.format(" | Distance: %.2f m | Arrival Time: %.1f min\n", distTime[0], distTime[1]));
        }
        // Dijkstra's Algorithm with timing
        long dijkstraStart = System.nanoTime();
        List<Location> dijkstraPath = routeFinder.findShortestPath(start, end, hour);
        long dijkstraEnd = System.nanoTime();
        double dijkstraTimeMs = (dijkstraEnd - dijkstraStart) / 1_000_000.0;

        StringBuilder output = new StringBuilder();
        if (dijkstraPath.isEmpty()) {
            output.append("No path found between the selected locations.\n");
        } else {
            double[] distTime = routeFinder.getDistanceAndTime(dijkstraPath, hour);
            output.append(UGRouteResultFormatter.formatDijkstraResult(dijkstraPath, distTime, displayTime));
        }

        // Floyd-Warshall Algorithm with timing
        long fwStart = System.nanoTime();
        FloydWarshall floyd = new FloydWarshall(graph);
        floyd.computeAllPairsShortestPaths();
        List<Location> fwPath = floyd.getShortestPath(start, end);
        long fwEnd = System.nanoTime();
        double fwTimeMs = (fwEnd - fwStart) / 1_000_000.0;

        if (fwPath.isEmpty()) {
            output.append("No path found between the selected locations using Floyd-Warshall.\n");
        } else {
            double[] fwDistTime = routeFinder.getDistanceAndTime(fwPath, hour);
            output.append(UGRouteResultFormatter.formatFloydWarshallResult(fwPath, fwDistTime, displayTime));
        }

        // Critical Path Method
        CriticalPathMethod cpm = new CriticalPathMethod(graph);
        List<Location> cpmPath = cpm.findCriticalPath(start, end, hour);
        if (cpmPath.isEmpty()) {
            output.append("No critical path found between the selected locations.\n");
        } else {
            double cpmTime = cpm.getCriticalPathTime();
            output.append(UGRouteResultFormatter.formatCriticalPathResult(cpmPath, cpmTime, displayTime));
        }

        // Performance Analysis Section
        output.append("\nALGORITHM PERFORMANCE ANALYSIS\n");
        output.append(String.format("Dijkstra's Algorithm: %.3f ms\n", dijkstraTimeMs));
        output.append(String.format("Floyd-Warshall Algorithm: %.3f ms\n", fwTimeMs));

        resultArea.setText(sortedOutput.toString() + "\n" + output.toString());
    }
}
