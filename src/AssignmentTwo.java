/**
 * PROG2004 Assignment 2 - Theme Park Management System
 * Main class to demonstrate all 8 parts of the system.
 * 
 * @author Yuchen Yang
 */
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class AssignmentTwo {
    public static void main(String[] args) {
        System.out.println("=== Theme Park Management System Demo ===");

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
        Ride rollerCoaster = new Ride(301, "Dragon Coaster", 20);
        Show magicShow = new Show(401, "Magic Night", 100);
        Toilet mainToilet = new Toilet("Main Entrance");

        Staff inspector = new Staff(102, "Jack Lee", 42, "Safety Inspector");

        // Assign operator to ride
        rollerCoaster.assignOperator(inspector);
        System.out.println(rollerCoaster);
        System.out.println(magicShow);

        // Demo inspection
        inspector.performInspection(rollerCoaster, "All safety devices normal");
        System.out.println("Is ride closed? " + rollerCoaster.isClosed());
        rollerCoaster.finishInspection();

        // Inspect toilet (different type, same method)
        inspector.performInspection(mainToilet, "Clean and fully stocked");
        mainToilet.finishInspection();

        // Part 3: Waiting queue management
        System.out.println("\n--- Part 3: Waiting Line ---");
                
        // Add visitors to ride queue
        rollerCoaster.addVisitorToLine(v1);
        rollerCoaster.addVisitorToLine(v2);
        rollerCoaster.addVisitorToLine(v3);
        rollerCoaster.displayWaitingLine();

        // Serve one visitor
        rollerCoaster.serveNextVisitor();
        rollerCoaster.displayWaitingLine();


        // Part 4: Visit history record and sorting
        System.out.println("\n--- Part 4: Visit History ---");
        
        rollerCoaster.recordVisitor(v1);
        rollerCoaster.recordVisitor(v2);
        rollerCoaster.recordVisitor(v3);
        rollerCoaster.recordVisitor(v1); // repeat visit

        System.out.println("Total visit count: " + rollerCoaster.getTotalVisits());
        System.out.println("Has Alice visited before? " + rollerCoaster.hasVisited(v1));

        System.out.println("\nOriginal order:");
        rollerCoaster.displayHistory();

        System.out.println("\nSorted by age:");
        rollerCoaster.displayHistoryByAge();

        System.out.println("\nSorted by name then ID:");
        rollerCoaster.displayHistoryByNameAndId();


        // Part 5: Run attraction cycles
        System.out.println("\n--- Part 5: Attraction Operation ---");
        
        // Reset: add visitors back to queue
        rollerCoaster.addVisitorToLine(v1);
        rollerCoaster.addVisitorToLine(v2);
        rollerCoaster.addVisitorToLine(v3);

        // Normal run
        rollerCoaster.runCycle();
        rollerCoaster.displayWaitingLine();
        rollerCoaster.displayHistory();

        // Empty queue rejection
        rollerCoaster.runCycle();

        // Inspection closed rejection
        inspector.performInspection(rollerCoaster, "Routine check");
        rollerCoaster.runCycle();
        rollerCoaster.finishInspection();

        // Show runs even with empty queue
        magicShow.assignOperator(inspector);
        magicShow.runCycle();
        System.out.println("Show cycles: " + magicShow.getCycleCount());

        
        // Part 6: Park-wide management
        System.out.println("\n--- Part 6: Park Management ---");
        ParkManager park = new ParkManager();
        park.registerAttraction(rollerCoaster);
        park.registerAttraction(magicShow);

        // Fast lookup by ID
        park.findAttractionById(301);
        park.findAttractionById(999); // test not found case

        // Per-attraction stats
        park.printAttractionReport();

        // Park-wide unique visitor count
        park.getTotalUniqueVisitors();

        // Part 7: Data backup and restore
        System.out.println("\n--- Part 7: Backup & Restore ---");
        
        String backupFile = "park_backup.txt";

        // Save current park state
        park.saveParkData(backupFile);

        // Load into a new park manager to verify
        ParkManager restoredPark = new ParkManager();
        restoredPark.loadParkData(backupFile);
        restoredPark.printAttractionReport();
        restoredPark.getTotalUniqueVisitors();

        // Test error handling: load a non-existent file
        System.out.println("\nTesting missing file:");
        ParkManager emptyPark = new ParkManager();
        emptyPark.loadParkData("nonexistent_file.txt");

        // Part 8: Concurrent operation of attractions
        System.out.println("\n--- Part 8: Concurrent Running ---");
        
        // Thread-safe global counter for total visitors served
        AtomicInteger totalParkVisits = new AtomicInteger(0);

        // Task 1: run the ride in a separate thread
        Runnable rideTask = new Runnable() {
            @Override
            public void run() {
                System.out.println(Thread.currentThread().getName() + " started.");
                for (int i = 0; i < 2; i++) {
                    rollerCoaster.runCycle();
                }
                totalParkVisits.addAndGet(rollerCoaster.getTotalVisits());
                System.out.println(Thread.currentThread().getName() + " finished.");
            }
        };

        // Task 2: run the show in a separate thread
        Runnable showTask = new Runnable() {
            @Override
            public void run() {
                System.out.println(Thread.currentThread().getName() + " started.");
                for (int i = 0; i < 2; i++) {
                    magicShow.runCycle();
                }
                totalParkVisits.addAndGet(magicShow.getTotalVisits());
                System.out.println(Thread.currentThread().getName() + " finished.");
            }
        };

        // Start both threads at the same time
        Thread rideThread = new Thread(rideTask, "Ride-Thread");
        Thread showThread = new Thread(showTask, "Show-Thread");
        rideThread.start();
        showThread.start();

        // Wait for both threads to finish before printing result
        try {
            rideThread.join();
            showThread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }

        System.out.println("\nAll attractions finished running.");
        System.out.println("Total park-wide visit count: " + totalParkVisits.get());

    }
}








