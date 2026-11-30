/**
 * Ride attraction. Only runs when there are visitors in queue and not under inspection.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean underInspection;
    private String inspectionResult;

    public Ride(int attractionId, String name, int capacityPerCycle) {
        super(attractionId, name, capacityPerCycle);
        this.underInspection = false;
    }

    // Ride rule: has operator, queue not empty, not under inspection
    @Override
    public boolean canRun() {
        return getOperator() != null && !waitingLine.isEmpty() && !underInspection;
    }

    // Inspectable interface implementation
    @Override
    public void startInspection(String result) {
        underInspection = true;
        inspectionResult = result;
        System.out.println(getName() + " is closed for safety inspection. Result note: " + result);
    }

    @Override
    public void finishInspection() {
        underInspection = false;
        System.out.println(getName() + " inspection completed, reopened to public.");
    }

    @Override
    public boolean isClosed() {
        return underInspection;
    }

    @Override
    public String getInspectionResult() {
        return inspectionResult;
    }
}
