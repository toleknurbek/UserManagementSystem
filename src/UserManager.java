import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(String email) {
        users.removeIf(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public void updateUser(String email, String newName, String newRole) {
        User user = findByEmail(email);
        if (user != null) {
            user.setName(newName);
            user.setRole(newRole);
        }
    }

    private User findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    public void printUsers() {
        users.forEach(System.out::println);
    }
}