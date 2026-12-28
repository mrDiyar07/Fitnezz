/**
 * Abstract base class for activities tracked by Fitnezz.
 * It exposes the common contract while hiding implementation details.
 */
public abstract class FitnessActivity {
    private String name;
    private int durationMinutes;

    protected FitnessActivity(String name, int durationMinutes) {
        setName(name);
        setDurationMinutes(durationMinutes);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Activity name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive.");
        }
        this.durationMinutes = durationMinutes;
    }

    public abstract String getActivityType();

    public abstract String getDescription();
}
