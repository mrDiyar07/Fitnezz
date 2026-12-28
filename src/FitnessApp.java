import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class FitnessApp {
    private String name;
    private List<User> users;

    public FitnessApp(String name) {
        setName(name);
        this.users = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Application name cannot be empty.");
        }
        this.name = name.trim();
    }

    /** Returns a defensive copy of the registered users. */
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public void setUsers(List<User> users) {
        Objects.requireNonNull(users, "User list cannot be null.");
        this.users = new ArrayList<>(users);
    }

    public void addUser(User user) {
        users.add(Objects.requireNonNull(user, "User cannot be null."));
    }

    public int getTotalWorkoutMinutes() {
        int total = 0;
        for (User user : users) {
            total += user.getTotalWorkoutMinutes();
        }
        return total;
    }

    /** Searches registered users by a case-insensitive name fragment. */
    public List<User> searchUsers(String nameFragment) {
        String query = requireQuery(nameFragment);
        return users.stream()
                .filter(user -> user.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    /** Filters all workouts in the app by workout type. */
    public List<WorkoutRoutine> filterWorkoutsByType(String type) {
        String query = requireQuery(type);
        return getAllWorkouts().stream()
                .filter(workout -> workout.getType().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }

    /** Finds workouts whose names contain the supplied text. */
    public List<WorkoutRoutine> searchWorkouts(String nameFragment) {
        String query = requireQuery(nameFragment);
        return getAllWorkouts().stream()
                .filter(workout -> workout.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    /** Filters workouts with a duration greater than or equal to the given minutes. */
    public List<WorkoutRoutine> filterWorkoutsByMinimumDuration(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Minimum duration cannot be negative.");
        }
        return getAllWorkouts().stream()
                .filter(workout -> workout.getDurationMinutes() >= minutes)
                .collect(Collectors.toList());
    }

    /** Returns all workouts in ascending order of duration. */
    public List<WorkoutRoutine> getAllWorkoutsSortedByDuration() {
        return getAllWorkouts().stream()
                .sorted(Comparator.comparingInt(WorkoutRoutine::getDurationMinutes))
                .collect(Collectors.toList());
    }

    /** Returns users sorted alphabetically by name. */
    public List<User> getUsersSortedByName() {
        return users.stream()
                .sorted(Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    private List<WorkoutRoutine> getAllWorkouts() {
        List<WorkoutRoutine> allWorkouts = new ArrayList<>();
        for (User user : users) {
            allWorkouts.addAll(user.getWorkouts());
        }
        return allWorkouts;
    }

    private String requireQuery(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Search/filter value cannot be empty.");
        }
        return value.trim().toLowerCase();
    }

    public void printUsers() {
        for (User user : users) {
            System.out.println(user);
            for (WorkoutRoutine workout : user.getWorkouts()) {
                System.out.println("  - " + workout);
            }
        }
    }

    @Override
    public String toString() {
        return name + " | Users: " + users.size()
                + " | Total workout time: " + getTotalWorkoutMinutes() + " min";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        FitnessApp other = (FitnessApp) object;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }
}
