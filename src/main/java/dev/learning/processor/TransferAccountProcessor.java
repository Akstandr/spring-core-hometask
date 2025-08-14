package dev.learning.processor;

import dev.learning.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class TransferAccountProcessor implements OperationsProcessor{
    private final Scanner scanner;
    private final AccountService accountService;

    public TransferAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter sender ID: ");
        Long senderId = Long.parseLong(scanner.nextLine());
        System.out.println("Enter recipient ID: ");
        Long recipientId = Long.parseLong(scanner.nextLine());
        System.out.println("Enter money amount you want to transfer: ");
        Integer moneyAmount = Integer.parseInt(scanner.nextLine());

        accountService.transferMoney(senderId, recipientId, moneyAmount);
        System.out.printf("Successfully transferred %s RUB from accountId=%s to accountId=%s%n", moneyAmount, senderId, recipientId);
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_TRANSFER;
    }
}
