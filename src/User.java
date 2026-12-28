import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class User {
    private String name;
    private int age;
    private List<WorkoutRoutine> workouts;

    public User(String name, int age) {
        setName(name);
        setAge(age);
        this.workouts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }
        this.age = age;
    }

    /** Returns a defensive copy so callers cannot modify the internal collection. */
    public List<WorkoutRoutine> getWorkouts() {
        return new ArrayList<>(workouts);
    }

    public void setWorkouts(List<WorkoutRoutine> workouts) {
        Objects.requireNonNull(workouts, "Workout list cannot be null.");
        this.workouts = new ArrayList<>(workouts);
    }

    public void addWorkout(WorkoutRoutine workout) {
        workouts.add(Objects.requireNonNull(workout, "Workout cannot be null."));
    }

    public int getTotalWorkoutMinutes() {
        int total = 0;
        for (WorkoutRoutine workout : workouts) {
            total += workout.getDurationMinutes();
        }
        return total;
    }

    public boolean hasMoreWorkoutMinutesThan(User other) {
        Objects.requireNonNull(other, "Other user cannot be null.");
        return getTotalWorkoutMinutes() > other.getTotalWorkoutMinutes();
    }

    /** Searches this user's workouts by a case-insensitive name fragment. */
    public List<WorkoutRoutine> searchWorkouts(String nameFragment) {
        String query = requireQuery(nameFragment);
        return workouts.stream()
                .filter(workout -> workout.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    /** Filters this user's workouts by their type, ignoring letter case. */
    public List<WorkoutRoutine> filterWorkoutsByType(String type) {
        String query = requireQuery(type);
        return workouts.stream()
                .filter(workout -> workout.getType().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }

    /** Returns a new list sorted from the shortest workout to the longest. */
    public List<WorkoutRoutine> getWorkoutsSortedByDuration() {
        return workouts.stream()
                .sorted(Comparator.comparingInt(WorkoutRoutine::getDurationMinutes))
                .collect(Collectors.toList());
    }

    private String requireQuery(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Search/filter value cannot be empty.");
        }
        return value.trim().toLowerCase();
    }

    @Override
    public String toString() {
        return name + " (age " + age + ", workouts: " + workouts.size()
                + ", total: " + getTotalWorkoutMinutes() + " min)";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        User other = (User) object;
        return age == other.age && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, age);
    }
}
