/**
 * Toilet facility. Not an attraction, but can be inspected by staff.
 */
public class Toilet implements Inspectable {
    private String location;
    private boolean underInspection;
    private String inspectionResult;

    public Toilet(String location) {
        this.location = location;
        this.underInspection = false;
    }

    @Override
    public void startInspection(String result) {
        underInspection = true;
        inspectionResult = result;
        System.out.println("Toilet at " + location + " closed for cleaning inspection. Note: " + result);
    }

    @Override
    public void finishInspection() {
        underInspection = false;
        System.out.println("Toilet at " + location + " inspection finished, reopened.");
    }

    @Override
    public boolean isClosed() {
        return underInspection;
    }

    @Override
    public String getInspectionResult() {
        return inspectionResult;
    }

    public String getLocation() {
        return location;
    }
}
