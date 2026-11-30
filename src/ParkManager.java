import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.io.*;

/**
 * Central manager for all park attractions.
 * Supports fast lookup by ID, statistics, and data backup/restore.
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

    // ===== Part 7: Data Backup and Restore =====
    // Save all park data to a text file
    public void saveParkData(String filePath) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(filePath));

            for (Attraction attraction : attractions.values()) {
                // Write attraction header: id, type, name, capacity, operatorId, operatorName
                String type = attraction.getClass().getSimpleName();
                int opId = 0;
                String opName = "none";
                if (attraction.getOperator() != null) {
                    opId = attraction.getOperator().getStaffId();
                    opName = attraction.getOperator().getName();
                }

                writer.write(attraction.getAttractionId() + "," + type + "," + attraction.getName() + ","
                        + attraction.getCapacityPerCycle() + "," + opId + "," + opName);
                writer.newLine();

                // Write waiting line visitors
                writer.write("WAITING");
                writer.newLine();
                for (Visitor v : attraction.getWaitingLine()) {
                    writer.write(v.getVisitorId() + "," + v.getName() + "," + v.getAge() + "," + v.getPhone());
                    writer.newLine();
                }

                // Write visit history visitors
                writer.write("HISTORY");
                writer.newLine();
                for (Visitor v : attraction.getVisitHistory()) {
                    writer.write(v.getVisitorId() + "," + v.getName() + "," + v.getAge() + "," + v.getPhone());
                    writer.newLine();
                }
            }
            System.out.println("Park data saved successfully to " + filePath);

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing save file.");
            }
        }
    }

    // Load park data from a text file and rebuild the system
    public void loadParkData(String filePath) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;
            Attraction currentAttraction = null;
            String currentSection = "";

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 6) {
                    // Attraction header line
                    int id = Integer.parseInt(parts[0]);
                    String type = parts[1];
                    String name = parts[2];
                    int capacity = Integer.parseInt(parts[3]);
                    int opId = Integer.parseInt(parts[4]);
                    String opName = parts[5];

                    if (type.equals("Ride")) {
                        currentAttraction = new Ride(id, name, capacity);
                    } else if (type.equals("Show")) {
                        currentAttraction = new Show(id, name, capacity);
                    }

                    if (!opName.equals("none")) {
                        currentAttraction.assignOperator(new Staff(opId, opName, 0, ""));
                    }

                    registerAttraction(currentAttraction);
                    currentSection = "";

                } else if (line.equals("WAITING")) {
                    currentSection = "WAITING";
                } else if (line.equals("HISTORY")) {
                    currentSection = "HISTORY";
                } else if (parts.length == 4 && currentAttraction != null) {
                    // Visitor data line
                    try {
                        int vid = Integer.parseInt(parts[0]);
                        Visitor visitor = new Visitor(vid, parts[1], Integer.parseInt(parts[2]), parts[3]);
                        if (currentSection.equals("WAITING")) {
                            currentAttraction.getWaitingLine().offer(visitor);
                        } else if (currentSection.equals("HISTORY")) {
                            currentAttraction.getVisitHistory().add(visitor);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Skipped corrupted data line.");
                    }
                }
            }
            System.out.println("Park data loaded successfully from " + filePath);

        } catch (FileNotFoundException e) {
            System.out.println("Backup file not found: " + filePath + ". Starting with empty park.");
        } catch (IOException e) {
            System.out.println("Error reading backup file: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing load file.");
            }
        }
    }

    public Map<Integer, Attraction> getAttractions() {
        return attractions;
    }
}
