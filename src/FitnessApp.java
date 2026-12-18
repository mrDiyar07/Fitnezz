import java.util.ArrayList;
import java.util.List;

public class FitnessApp {
    private String name;
    private List<User> users;

    public FitnessApp(String name) {
        this.name = name;
        this.users = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public void setUsers(List<User> users) {
        this.users = new ArrayList<>(users);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public int getTotalWorkoutMinutes() {
        int total = 0;
        for (User user : users) {
            total += user.getTotalWorkoutMinutes();
        }
        return total;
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
}
