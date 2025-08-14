package dev.learning.processor;

import dev.learning.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class CloseAccountProcessor implements OperationsProcessor{
    private final Scanner scanner;
    private final AccountService accountService;

    public CloseAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter account ID you want to close: ");
        Long id = Long.parseLong(scanner.nextLine());
        accountService.closeAccount(id);
        System.out.println("Account was successfully closed");
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_CLOSE;
    }
}
