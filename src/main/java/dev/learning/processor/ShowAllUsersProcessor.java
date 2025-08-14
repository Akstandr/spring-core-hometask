package dev.learning.processor;

import dev.learning.user.User;
import dev.learning.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class ShowAllUsersProcessor implements OperationsProcessor{
    private final UserService userService;

    public ShowAllUsersProcessor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void executeOperation() {
        for (User user: userService.getAllUsers()) {
            System.out.println(user);
        }
        System.out.println();
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.SHOW_ALL_USERS;
    }
}
