package dev.learning;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {
    // Статический список всех пользователей (база данных)
    public static Set<User> users = new HashSet<>();

    public void createUser(User user) {
        if (users.contains(user)) {
            throw new RuntimeException("Such user already exists");
        } else {
            users.add(user);
        }
    }

    public List<User> showAllUsers() {
        return users.stream().toList();
    }
}
