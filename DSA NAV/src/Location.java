/**
 * LOCATION CLASS (Graph Node/Vertex)
 * ----------------------------------
 * Represents a specific place on the UG campus. Each location has a unique ID,
 * a name, and a flag indicating whether it's a significant landmark.
 */
public class Location {
    private int id; // Unique identifier for this location
    private String name; // Human-readable name of the location
    private boolean isLandmark; // True if this is a significant/notable location

    /**
     * Constructor: Create a new location
     * 
     * @param id         Unique identifier (used for internal reference)
     * @param name       Display name of the location
     * @param isLandmark True if this is a significant landmark
     */
    public Location(int id, String name, boolean isLandmark) {
        this.id = id;
        this.name = name;
        this.isLandmark = isLandmark;
    }

    // Getter methods to access location properties

    /**
     * @return The unique ID of this location
     */
    public int getId() {
        return id;
    }

    /**
     * @return The display name of this location
     */
    public String getName() {
        return name;
    }

    /**
     * @return True if this location is considered a landmark
     */
    public boolean isLandmark() {
        return isLandmark;
    }

    /**
     * String representation of this location for display purposes
     * Adds "(Landmark)" suffix for landmarks
     */
    @Override
    public String toString() {
        return name + (isLandmark ? " (Landmark)" : "");
    }
}
