package dev.learning.processor;

import dev.learning.account.Account;
import dev.learning.account.AccountService;
import dev.learning.user.User;
import dev.learning.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class CreateUserProcessor implements OperationsProcessor{
    private final UserService userService;
    private final Scanner scanner;

    public CreateUserProcessor(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter login for create user: ");
        String login = scanner.nextLine();
        User newUser = userService.createUser(login);
        System.out.println("User created: " + newUser);
        System.out.println();
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.USER_CREATE;
    }
}
