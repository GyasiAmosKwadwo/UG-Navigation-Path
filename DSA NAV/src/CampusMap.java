
/**
 * CAMPUS MAP INITIALIZER
 * ---------------------
 * This class contains the static data and initialization logic for the UG
 * campus map.
 * It creates all locations, sets up connections between them, and configures
 * traffic
 * factors based on real campus conditions.
 */
public class CampusMap {
    /**
     * Initialize the complete UG campus graph with all locations, edges, and
     * traffic factors
     * This method populates the graph with:
     * - 22 campus locations (all marked as landmarks)
     * - Bidirectional connections between locations with real distances
     * - Location-based traffic factors (busy areas have higher factors)
     * - Time-based traffic factors (rush hours have higher factors)
     * 
     * @param graph The graph object to populate with campus data
     */
    public static void initializeLocations(Graph graph) {
        // ===============================
        // CREATE ALL CAMPUS LOCATIONS
        // ===============================
        // Format: new Location(id, name, isLandmark)
        // All locations are marked as landmarks since they're significant campus places
        Location engineeringSchool = new Location(0, "Engineering School", true);
        Location csDept = new Location(1, "CS Department", true);
        Location lawFaculty = new Location(2, "Law Faculty", true);
        Location jqb = new Location(3, "JQB", true);
        Location mainGate = new Location(4, "Main Gate", true);
        Location performingArts = new Location(5, "School of Performing Arts", true);
        Location mathDept = new Location(6, "Math Department", true);
        Location balmeLibrary = new Location(7, "Balme Library", true);
        Location ugcs = new Location(8, "UGCS", true);
        Location businessSchool = new Location(9, "Business School", true);
        Location voltaHall = new Location(10, "Volta Hall", true);
        Location commonwealth = new Location(11, "Commonwealth", true);
        Location greatHall = new Location(12, "Great Hall", true);
        Location akuafoHall = new Location(13, "Akuafo Hall", true);
        Location legonHall = new Location(14, "Legon Hall", true);
        Location bushCanteen = new Location(15, "Bush Canteen", true);
        Location sarbahPark = new Location(16, "Sarbah Park", true);
        Location fireStation = new Location(17, "Fire Station", true);
        Location bankingSquare = new Location(18, "Banking Square", true);
        Location nightMarket = new Location(19, "Night Market", true);
        Location basicSchool = new Location(20, "Basic School", true);
        Location diasporaHalls = new Location(21, "Diaspora Halls", true);

        // ===============================
        // ADD ALL LOCATIONS TO GRAPH
        // ===============================
        // Register each location with the graph structure
        graph.addLocation(engineeringSchool);
        graph.addLocation(csDept);
        graph.addLocation(lawFaculty);
        graph.addLocation(jqb);
        graph.addLocation(mainGate);
        graph.addLocation(performingArts);
        graph.addLocation(mathDept);
        graph.addLocation(balmeLibrary);
        graph.addLocation(ugcs);
        graph.addLocation(businessSchool);
        graph.addLocation(voltaHall);
        graph.addLocation(commonwealth);
        graph.addLocation(greatHall);
        graph.addLocation(akuafoHall);
        graph.addLocation(legonHall);
        graph.addLocation(bushCanteen);
        graph.addLocation(sarbahPark);
        graph.addLocation(fireStation);
        graph.addLocation(bankingSquare);
        graph.addLocation(nightMarket);
        graph.addLocation(basicSchool);
        graph.addLocation(diasporaHalls);

        // ===============================
        // SET LOCATION TRAFFIC FACTORS
        // ===============================
        // Higher values = more congested/slower travel to that location
        // Based on typical campus traffic patterns and popularity
        // Based on typical campus traffic patterns and popularity
        graph.setLocationTrafficFactor("Main Gate", 1.5); // Very busy entrance
        graph.setLocationTrafficFactor("Balme Library", 1.3); // Popular study spot
        graph.setLocationTrafficFactor("Bush Canteen", 1.4); // Busy dining area
        graph.setLocationTrafficFactor("Night Market", 1.6); // Very crowded market
        graph.setLocationTrafficFactor("Banking Square", 1.2); // Moderate business traffic
        graph.setLocationTrafficFactor("Engineering School", 1.1); // Slightly busy academic area
        graph.setLocationTrafficFactor("CS Department", 1.0); // Normal traffic
        graph.setLocationTrafficFactor("Math Department", 1.0); // Normal traffic

        // ===============================
        // SET TIME TRAFFIC FACTORS
        // ===============================
        // Higher values = more congested travel during that hour
        // Based on typical class schedules and campus activity patterns
        // Based on typical class schedules and campus activity patterns
        graph.setTimeTrafficFactor(8, 1.8); // Morning rush (8 AM classes)
        graph.setTimeTrafficFactor(9, 1.6); // Still busy (9 AM classes)
        graph.setTimeTrafficFactor(10, 1.4); // Moderate activity
        graph.setTimeTrafficFactor(11, 1.3); // Pre-lunch activity
        graph.setTimeTrafficFactor(12, 1.7); // Lunch rush hour
        graph.setTimeTrafficFactor(13, 1.5); // Post-lunch activity
        graph.setTimeTrafficFactor(14, 1.2); // Afternoon lull
        graph.setTimeTrafficFactor(15, 1.3); // Moderate afternoon
        graph.setTimeTrafficFactor(16, 1.6); // End of day pickup
        graph.setTimeTrafficFactor(17, 1.9); // Peak evening rush
        graph.setTimeTrafficFactor(18, 1.7); // Evening activity

        // ===============================
        // ADD CONNECTIONS (EDGES) BETWEEN LOCATIONS
        // ===============================
        // All connections are bidirectional with real measured distances
        // Format: addEdge(from, to, distance_in_meters, base_traffic_weight)
        // Base traffic weight = 1.0 for normal paths
        graph.addEdge(engineeringSchool, csDept, 270.12, 1.0);
        graph.addEdge(csDept, engineeringSchool, 270.12, 1.0);
        graph.addEdge(engineeringSchool, lawFaculty, 420.88, 1.0);
        graph.addEdge(lawFaculty, engineeringSchool, 420.88, 1.0);
        graph.addEdge(engineeringSchool, jqb, 502.43, 1.0);
        graph.addEdge(jqb, engineeringSchool, 502.43, 1.0);
        graph.addEdge(csDept, lawFaculty, 346.45, 1.0);
        graph.addEdge(lawFaculty, csDept, 346.45, 1.0);
        graph.addEdge(lawFaculty, jqb, 289.39, 1.0);
        graph.addEdge(jqb, lawFaculty, 289.39, 1.0);
        graph.addEdge(csDept, mathDept, 208.65, 1.0);
        graph.addEdge(mathDept, csDept, 208.65, 1.0);
        graph.addEdge(mathDept, ugcs, 653.88, 1.0);
        graph.addEdge(ugcs, mathDept, 653.88, 1.0);
        graph.addEdge(ugcs, businessSchool, 407.81, 1.0);
        graph.addEdge(businessSchool, ugcs, 407.81, 1.0);
        graph.addEdge(businessSchool, voltaHall, 346.82, 1.0);
        graph.addEdge(voltaHall, businessSchool, 346.82, 1.0);
        graph.addEdge(voltaHall, commonwealth, 536.69, 1.0);
        graph.addEdge(commonwealth, voltaHall, 536.69, 1.0);
        graph.addEdge(commonwealth, greatHall, 586.81, 1.0);
        graph.addEdge(greatHall, commonwealth, 586.81, 1.0);
        graph.addEdge(mainGate, performingArts, 50.00, 1.0);
        graph.addEdge(performingArts, mainGate, 50.00, 1.0);
        graph.addEdge(performingArts, balmeLibrary, 992.04, 1.0);
        graph.addEdge(balmeLibrary, performingArts, 992.04, 1.0);
        graph.addEdge(ugcs, balmeLibrary, 269.71, 1.0);
        graph.addEdge(balmeLibrary, ugcs, 269.71, 1.0);
        graph.addEdge(balmeLibrary, akuafoHall, 316.59, 1.0);
        graph.addEdge(akuafoHall, balmeLibrary, 316.59, 1.0);
        graph.addEdge(balmeLibrary, commonwealth, 520.00, 1.0);
        graph.addEdge(commonwealth, balmeLibrary, 520.00, 1.0);
        graph.addEdge(performingArts, akuafoHall, 701.74, 1.0);
        graph.addEdge(akuafoHall, performingArts, 701.74, 1.0);
        graph.addEdge(balmeLibrary, legonHall, 586.81, 1.0);
        graph.addEdge(legonHall, balmeLibrary, 586.81, 1.0);
        graph.addEdge(legonHall, akuafoHall, 100.00, 1.0);
        graph.addEdge(akuafoHall, legonHall, 100.00, 1.0);
        graph.addEdge(legonHall, basicSchool, 1015.00, 1.0);
        graph.addEdge(basicSchool, legonHall, 1015.00, 1.0);
        graph.addEdge(legonHall, sarbahPark, 500.00, 1.0);
        graph.addEdge(sarbahPark, legonHall, 500.00, 1.0);
        graph.addEdge(akuafoHall, sarbahPark, 200.00, 1.0);
        graph.addEdge(sarbahPark, akuafoHall, 200.00, 1.0);
        graph.addEdge(basicSchool, nightMarket, 591.36, 1.0);
        graph.addEdge(nightMarket, basicSchool, 591.36, 1.0);
        graph.addEdge(nightMarket, diasporaHalls, 645.28, 1.0);
        graph.addEdge(diasporaHalls, nightMarket, 645.28, 1.0);
        graph.addEdge(nightMarket, bankingSquare, 957.14, 1.0);
        graph.addEdge(bankingSquare, nightMarket, 957.14, 1.0);
        graph.addEdge(bushCanteen, fireStation, 122.85, 1.0);
        graph.addEdge(fireStation, bushCanteen, 122.85, 1.0);
        graph.addEdge(fireStation, bankingSquare, 957.14, 1.0);
        graph.addEdge(bankingSquare, fireStation, 957.14, 1.0);
        graph.addEdge(mainGate, engineeringSchool, 800.00, 1.0);
        graph.addEdge(engineeringSchool, mainGate, 800.00, 1.0);
        graph.addEdge(mainGate, jqb, 750.00, 1.0);
        graph.addEdge(jqb, mainGate, 750.00, 1.0);
        graph.addEdge(jqb, mathDept, 400.00, 1.0);
        graph.addEdge(mathDept, jqb, 400.00, 1.0);
        graph.addEdge(greatHall, akuafoHall, 300.00, 1.0);
        graph.addEdge(akuafoHall, greatHall, 300.00, 1.0);
        graph.addEdge(greatHall, legonHall, 400.00, 1.0);
        graph.addEdge(legonHall, greatHall, 400.00, 1.0);
        graph.addEdge(sarbahPark, bushCanteen, 350.00, 1.0);
        graph.addEdge(bushCanteen, sarbahPark, 350.00, 1.0);
        graph.addEdge(diasporaHalls, basicSchool, 800.00, 1.0);
        graph.addEdge(basicSchool, diasporaHalls, 800.00, 1.0);
        graph.addEdge(bankingSquare, bushCanteen, 600.00, 1.0);
        graph.addEdge(bushCanteen, bankingSquare, 600.00, 1.0);
    }
}
