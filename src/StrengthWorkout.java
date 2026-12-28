public class StrengthWorkout extends WorkoutRoutine {
    public StrengthWorkout(String name, int durationMinutes) {
        super(name, "Strength", durationMinutes);
    }

    @Override
    public String getDescription() {
        return "Strength: " + getName() + " (" + getDurationMinutes() + " min)";
    }
}
