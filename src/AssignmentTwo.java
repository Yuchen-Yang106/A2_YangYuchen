/**
 * PROG2004 Assignment 2 - Theme Park Management System
 * Main class to demonstrate all 8 parts of the system.
 * 
 * @author Yuchen Yang
 */
public class AssignmentTwo {
    public static void main(String[] args) {
        System.out.println("=== Theme Park Management System Demo ===");

        // Part 1: Model park staff and visitors
        System.out.println("\n--- Part 1: Park People ---");
        // Part 1: Model park staff and visitors
        System.out.println("\n--- Part 1: Park People ---");
        Staff operator1 = new Staff(101, "Tom Wilson", 35, "Ride Operator");
        Visitor v1 = new Visitor(201, "Alice Brown", 24, "0400111222");
        Visitor v2 = new Visitor(202, "Bob Davis", 17, "0400333444");
        Visitor v3 = new Visitor(203, "Charlie Miller", 28, "0400555666");

        System.out.println(operator1);
        System.out.println(v1);
        System.out.println(v2);

        // Show age-based sorting
        System.out.println("\nVisitors sorted by age:");
        Visitor[] visitors = {v3, v1, v2};
        java.util.Arrays.sort(visitors);
        for (Visitor v : visitors) {
            System.out.println(v);
        }

        // Part 2: Model attractions and inspectable facilities
        System.out.println("\n--- Part 2: Attractions & Inspection ---");

        // Part 3: Waiting queue management
        System.out.println("\n--- Part 3: Waiting Line ---");

        // Part 4: Visit history record and sorting
        System.out.println("\n--- Part 4: Visit History ---");

        // Part 5: Run attraction cycles
        System.out.println("\n--- Part 5: Attraction Operation ---");

        // Part 6: Park-wide management
        System.out.println("\n--- Part 6: Park Management ---");

        // Part 7: Data backup and restore
        System.out.println("\n--- Part 7: Backup & Restore ---");

        // Part 8: Concurrent operation of attractions
        System.out.println("\n--- Part 8: Concurrent Running ---");
    }
}








