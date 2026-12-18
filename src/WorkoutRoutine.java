public class WorkoutRoutine {
    private String name;
    private String type;
    private int durationMinutes;

    public WorkoutRoutine(String name, String type, int durationMinutes) {
        this.name = name;
        this.type = type;
        setDurationMinutes(durationMinutes);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public boolean isLongerThan(WorkoutRoutine other) {
        return durationMinutes > other.durationMinutes;
    }

    @Override
    public String toString() {
        return name + " (" + type + ", " + durationMinutes + " min)";
    }
}
