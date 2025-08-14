package dev.learning.processor;

import dev.learning.account.Account;
import dev.learning.account.AccountService;
import dev.learning.user.User;
import dev.learning.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class CreateAccountProcessor implements OperationsProcessor{
    private final UserService userService;
    private final Scanner scanner;
    private final AccountService accountService;

    public CreateAccountProcessor(UserService userService, Scanner scanner, AccountService accountService) {
        this.userService = userService;
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter user ID for which you want to create account: ");
        Long id = Long.parseLong(scanner.nextLine());
        User user = userService.getUserById(id);
        Account account = accountService.createAccount(user);
        System.out.println("Account created: " + account);
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_CREATE;
    }
}
