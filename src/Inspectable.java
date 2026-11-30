/**
 * Interface for all facilities that can be inspected by staff.
 */
public interface Inspectable {
    void startInspection(String result);
    void finishInspection();
    boolean isClosed();
    String getInspectionResult();
}
