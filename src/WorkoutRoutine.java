import java.util.Objects;

/**
 * A general workout routine. Specialized workout types inherit from this class.
 */
public class WorkoutRoutine extends FitnessActivity {
    private String type;

    public WorkoutRoutine(String name, String type, int durationMinutes) {
        super(name, durationMinutes);
        setType(type);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Workout type cannot be empty.");
        }
        this.type = type.trim();
    }

    @Override
    public String getActivityType() {
        return type;
    }

    @Override
    public String getDescription() {
        return getName() + " (" + type + ", " + getDurationMinutes() + " min)";
    }

    public boolean isLongerThan(WorkoutRoutine other) {
        Objects.requireNonNull(other, "Other workout cannot be null.");
        return getDurationMinutes() > other.getDurationMinutes();
    }

    @Override
    public String toString() {
        return getDescription();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        WorkoutRoutine other = (WorkoutRoutine) object;
        return getDurationMinutes() == other.getDurationMinutes()
                && getName().equals(other.getName())
                && type.equals(other.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName(), type, getDurationMinutes());
    }
}
