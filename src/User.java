import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private int age;
    private List<WorkoutRoutine> workouts;

    public User(String name, int age) {
        this.name = name;
        setAge(age);
        this.workouts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<WorkoutRoutine> getWorkouts() {
        return new ArrayList<>(workouts);
    }

    public void setWorkouts(List<WorkoutRoutine> workouts) {
        this.workouts = new ArrayList<>(workouts);
    }

    public void addWorkout(WorkoutRoutine workout) {
        workouts.add(workout);
    }

    public int getTotalWorkoutMinutes() {
        int total = 0;
        for (WorkoutRoutine workout : workouts) {
            total += workout.getDurationMinutes();
        }
        return total;
    }

    public boolean hasMoreWorkoutMinutesThan(User other) {
        return getTotalWorkoutMinutes() > other.getTotalWorkoutMinutes();
    }

    @Override
    public String toString() {
        return name + " (age " + age + ", workouts: " + workouts.size()
                + ", total: " + getTotalWorkoutMinutes() + " min)";
    }
}
