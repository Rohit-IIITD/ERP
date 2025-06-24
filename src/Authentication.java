import java.util.*;

public class Authentication {
    private Map<String, User> users;

    public Authentication() {
        this.users = new HashMap<>();
    }

    public void addUser(User user) {
        users.put(user.getEmail(), user);
    }

    public User login(String email, String password) {
        User user = users.get(email);
        if (user != null && user.authenticate(email, password)) {
            return user;
        }
        return null;
    }

    public User adminLogin(String email, String password) {
        User user = users.get(email);
        if (user instanceof Administrator && user.authenticate(email, password)) {
            return user;
        }
        return null;
    }
}
