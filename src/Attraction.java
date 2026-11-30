import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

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
