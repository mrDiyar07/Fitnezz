public class CardioWorkout extends WorkoutRoutine {
    public CardioWorkout(String name, int durationMinutes) {
        super(name, "Cardio", durationMinutes);
    }

    @Override
    public String getDescription() {
        return "Cardio: " + getName() + " (" + getDurationMinutes() + " min)";
    }
}
