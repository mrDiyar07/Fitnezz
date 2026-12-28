public class FlexibilityWorkout extends WorkoutRoutine {
    public FlexibilityWorkout(String name, int durationMinutes) {
        super(name, "Flexibility", durationMinutes);
    }

    @Override
    public String getDescription() {
        return "Flexibility: " + getName() + " (" + getDurationMinutes() + " min)";
    }
}
