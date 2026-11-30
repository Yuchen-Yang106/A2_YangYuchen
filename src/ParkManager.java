import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Central manager for all park attractions.
 * Supports fast lookup by ID and park-wide visitor statistics.
 */
public class ParkManager {
    private Map<Integer, Attraction> attractions;

    public ParkManager() {
        attractions = new HashMap<>();
    }

    // Register a new attraction into the park system
    public void registerAttraction(Attraction attraction) {
        attractions.put(attraction.getAttractionId(), attraction);
        System.out.println("Registered attraction: " + attraction.getName() + " (ID: " + attraction.getAttractionId() + ")");
    }

    // Find attraction by its unique ID (fast lookup with Map)
    public Attraction findAttractionById(int id) {
        Attraction target = attractions.get(id);
        if (target != null) {
            System.out.println("Found attraction: " + target.getName());
        } else {
            System.out.println("Attraction with ID " + id + " not found.");
        }
        return target;
    }

    // Print visit count for each attraction
    public void printAttractionReport() {
        System.out.println("\n=== Park Attraction Visit Report ===");
        for (Attraction a : attractions.values()) {
            System.out.println(a.getName() + ": " + a.getTotalVisits() + " visits, " + a.getCycleCount() + " cycles");
        }
    }

    // Count total unique visitors across the whole park
    public int getTotalUniqueVisitors() {
        Set<Visitor> uniqueVisitors = new HashSet<>();
        for (Attraction a : attractions.values()) {
            uniqueVisitors.addAll(a.getVisitHistory());
        }
        System.out.println("Total unique visitors in park: " + uniqueVisitors.size());
        return uniqueVisitors.size();
    }
}
