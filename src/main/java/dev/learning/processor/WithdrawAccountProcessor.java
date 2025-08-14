package dev.learning.processor;

import dev.learning.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class WithdrawAccountProcessor implements OperationsProcessor{
    private final Scanner scanner;
    private final AccountService accountService;

    public WithdrawAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter account ID you want to withdraw from: ");
        Long id = Long.parseLong(scanner.nextLine());
        System.out.println("Enter money amount you to withdraw: ");
        Integer moneyAmount = Integer.parseInt(scanner.nextLine());

        accountService.withdrawAccount(id, moneyAmount);
        System.out.printf("Successfully withdraw amount=%s from account with id=%s", moneyAmount, id);
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_WITHDRAW;
    }
}
