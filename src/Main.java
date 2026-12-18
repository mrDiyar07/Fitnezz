public class Main {
    public static void main(String[] args) {
        // Create three WorkoutRoutine objects.
        WorkoutRoutine running = new WorkoutRoutine("Morning Run", "Cardio", 30);
        WorkoutRoutine strength = new WorkoutRoutine("Strength Training", "Strength", 45);
        WorkoutRoutine stretching = new WorkoutRoutine("Stretching", "Flexibility", 20);

        // Create two User objects and assign workouts.
        User user1 = new User("Alex", 20);
        User user2 = new User("Sam", 21);
        user1.addWorkout(running);
        user1.addWorkout(strength);
        user2.addWorkout(stretching);

        // Create a FitnessApp object and register both users.
        FitnessApp app = new FitnessApp("Personal Fitness Tracker");
        app.addUser(user1);
        app.addUser(user2);

        System.out.println("=== WORKOUTS ===");
        System.out.println(running);
        System.out.println(strength);
        System.out.println(stretching);

        // Demonstrate a setter and getter.
        running.setDurationMinutes(35);
        System.out.println("\nUpdated " + running.getName() + ": "
                + running.getDurationMinutes() + " min");

        System.out.println("\n=== FITNESS APP ===");
        System.out.println(app);
        app.printUsers();

        // Compare multiple objects using their attributes.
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
    }
}
