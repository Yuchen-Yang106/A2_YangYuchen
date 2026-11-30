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

    // Assign or remove the staff operator
    public void assignOperator(Staff staff) {
        this.operator = staff;
        System.out.println(staff.getName() + " assigned to operate " + name);
    }

    public void removeOperator() {
        System.out.println("Operator removed from " + name);
        this.operator = null;
    }

    // Abstract rule: subclasses define when they can run
    public abstract boolean canRun();

    // Getters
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
        return "[" + getClass().getSimpleName() + "] ID: " + attractionId + " | Name: " + name + " | Capacity: " + capacityPerCycle;
    }
}
