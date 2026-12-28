import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Specialized workout objects demonstrate inheritance and polymorphism.
        WorkoutRoutine running = new CardioWorkout("Morning Run", 30);
        WorkoutRoutine strength = new StrengthWorkout("Strength Training", 45);
        WorkoutRoutine stretching = new FlexibilityWorkout("Stretching", 20);

        User user1 = new User("Alex", 20);
        User user2 = new User("Sam", 21);
        user1.addWorkout(running);
        user1.addWorkout(strength);
        user2.addWorkout(stretching);

        FitnessApp app = new FitnessApp("Personal Fitness Tracker");
        app.addUser(user1);
        app.addUser(user2);

        System.out.println("=== WORKOUTS (POLYMORPHISM) ===");
        // The same method call produces a description specific to each subclass.
        for (WorkoutRoutine workout : user1.getWorkouts()) {
            System.out.println(workout.getDescription());
        }
        System.out.println(stretching.getDescription());

        System.out.println("\n=== GETTERS AND SETTERS ===");
        running.setDurationMinutes(35);
        System.out.println("Updated " + running.getName() + ": "
                + running.getDurationMinutes() + " min");

        System.out.println("\n=== FITNESS APP ===");
        System.out.println(app);
        app.printUsers();

        System.out.println("\n=== SEARCH ===");
        System.out.println("Users matching 'al': " + app.searchUsers("al"));
        System.out.println("Workouts matching 'run': " + app.searchWorkouts("run"));

        System.out.println("\n=== FILTER ===");
        System.out.println("Cardio workouts: " + app.filterWorkoutsByType("Cardio"));
        System.out.println("Workouts of at least 30 minutes: "
                + app.filterWorkoutsByMinimumDuration(30));

        System.out.println("\n=== SORT ===");
        System.out.println("Users by name: " + app.getUsersSortedByName());
        System.out.println("Workouts by duration: " + app.getAllWorkoutsSortedByDuration());

        System.out.println("\n=== OBJECT COMPARISON ===");
        if (strength.isLongerThan(running)) {
            System.out.println(strength.getName() + " is longer than " + running.getName() + ".");
        } else if (running.isLongerThan(strength)) {
            System.out.println(running.getName() + " is longer than " + strength.getName() + ".");
        } else {
            System.out.println("Both workouts have the same duration.");
        }

        if (user1.hasMoreWorkoutMinutesThan(user2)) {
            System.out.println(user1.getName() + " has more workout minutes than " + user2.getName() + ".");
        } else if (user2.hasMoreWorkoutMinutesThan(user1)) {
            System.out.println(user2.getName() + " has more workout minutes than " + user1.getName() + ".");
        } else {
            System.out.println("Both users have the same total workout time.");
        }

        System.out.println("\n=== EQUALS AND HASH CODE ===");
        WorkoutRoutine sameRun = new CardioWorkout("Morning Run", 35);
        System.out.println("running.equals(sameRun): " + running.equals(sameRun));
        Set<WorkoutRoutine> uniqueWorkouts = new HashSet<>();
        uniqueWorkouts.add(running);
        uniqueWorkouts.add(sameRun);
        System.out.println("Unique equal workouts in HashSet: " + uniqueWorkouts.size());
    }
}
