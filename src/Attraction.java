import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Abstract base class for all park attractions.
 * Cannot be instantiated directly.
 */
public abstract class Attraction {
    private int attractionId;
    private String name;
    private int capacityPerCycle;
    private Staff operator;
    private int cycleCount;

    protected Queue<Visitor> waitingLine;
    protected List<Visitor> visitHistory;

    public Attraction(int attractionId, String name, int capacityPerCycle) {
        this.attractionId = attractionId;
        this.name = name;
        this.capacityPerCycle = capacityPerCycle;
        this.waitingLine = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
        this.cycleCount = 0;
    }

    // Assign a staff member to operate this attraction
    public void assignOperator(Staff staff) {
        this.operator = staff;
        System.out.println(staff.getName() + " assigned to operate " + name);
    }

    // Remove the current operator
    public void removeOperator() {
        System.out.println("Operator removed from " + name);
        this.operator = null;
    }

    // Abstract rule: subclasses define when the attraction can run
    public abstract boolean canRun();

    // ===== Part 3: Waiting Line Methods =====
    // Add a visitor to the end of the waiting line
    public void addVisitorToLine(Visitor visitor) {
        waitingLine.offer(visitor);
        System.out.println(visitor.getName() + " joined the waiting line of " + getName());
    }

    // Take the first visitor from the front of the line
    public Visitor serveNextVisitor() {
        Visitor next = waitingLine.poll();
        if (next != null) {
            System.out.println("Serving next visitor: " + next.getName());
        } else {
            System.out.println("Waiting line is empty, no visitor to serve.");
        }
        return next;
    }

    // Print all visitors currently in line, in order
    public void displayWaitingLine() {
        System.out.println("--- Waiting line for " + getName() + " (" + waitingLine.size() + " visitors) ---");
        for (Visitor v : waitingLine) {
            System.out.println(v);
        }
    }

    // ===== Part 4: Visit History Methods =====
    // Add a visitor to the visit history record
    public void recordVisitor(Visitor visitor) {
        visitHistory.add(visitor);
        System.out.println(visitor.getName() + " added to visit history of " + getName());
    }

    // Check if a visitor has visited before
    public boolean hasVisited(Visitor visitor) {
        return visitHistory.contains(visitor);
    }

    // Get total number of visits (counts repeat visits)
    public int getTotalVisits() {
        return visitHistory.size();
    }

    // Print history in original order
    public void displayHistory() {
        System.out.println("--- Visit history of " + getName() + " (" + visitHistory.size() + " entries) ---");
        for (Visitor v : visitHistory) {
            System.out.println(v);
        }
    }

    // Sort 1: by visitor age (uses Visitor's built-in Comparable)
    public void displayHistoryByAge() {
        System.out.println("--- History sorted by age ---");
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        Collections.sort(sorted);
        for (Visitor v : sorted) {
            System.out.println(v);
        }
    }

    // Sort 2: by visitor name, then by visitor ID (custom Comparator)
    public void displayHistoryByNameAndId() {
        System.out.println("--- History sorted by name, then ID ---");
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        Collections.sort(sorted, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor v1, Visitor v2) {
                int nameCompare = v1.getName().compareTo(v2.getName());
                if (nameCompare != 0) {
                    return nameCompare;
                }
                return Integer.compare(v1.getVisitorId(), v2.getVisitorId());
            }
        });
        for (Visitor v : sorted) {
            System.out.println(v);
        }
    }

    // ===== Part 5: Run one attraction cycle =====
    public boolean runCycle() {
        System.out.println("\nAttempting to run cycle at " + getName());

        if (!canRun()) {
            // Print specific failure reason
            if (getOperator() == null) {
                System.out.println("Failed: no operator assigned.");
            } else if (this instanceof Ride && ((Ride) this).isClosed()) {
                System.out.println("Failed: attraction is closed for inspection.");
            } else if (waitingLine.isEmpty() && this instanceof Ride) {
                System.out.println("Failed: waiting line is empty.");
            }
            return false;
        }

        // Serve visitors up to capacity
        int servedCount = 0;
        System.out.println("Cycle started.");
        while (servedCount < capacityPerCycle && !waitingLine.isEmpty()) {
            Visitor visitor = waitingLine.poll();
            visitHistory.add(visitor);
            servedCount++;
            System.out.println("Served: " + visitor.getName());
        }

        incrementCycle();
        System.out.println("Cycle completed. Served " + servedCount + " visitors. Total cycles: " + getCycleCount());
        return true;
    }

    // Getter methods
    public int getAttractionId() {
        return attractionId;
    }

    public String getName() {
        return name;
    }

    public int getCapacityPerCycle() {
        return capacityPerCycle;
    }

    public Staff getOperator() {
        return operator;
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public Queue<Visitor> getWaitingLine() {
        return waitingLine;
    }

    public List<Visitor> getVisitHistory() {
        return visitHistory;
    }

    protected void incrementCycle() {
        cycleCount++;
    }

    @Override
    public String toString() {
        return "[" + getClass().getSimpleName() + "] ID: " + attractionId + " | Name: " + name + " | Capacity per cycle: " + capacityPerCycle;
    }
}

