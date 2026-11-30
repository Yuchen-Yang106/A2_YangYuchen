/**
 * Show attraction. Runs on schedule even with no audience.
 */
public class Show extends Attraction {

    public Show(int attractionId, String name, int capacityPerCycle) {
        super(attractionId, name, capacityPerCycle);
    }

    // Show rule: only needs an operator to run
    @Override
    public boolean canRun() {
        return getOperator() != null;
    }
}

