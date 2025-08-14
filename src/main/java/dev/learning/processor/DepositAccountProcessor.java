package dev.learning.processor;

import dev.learning.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class DepositAccountProcessor implements OperationsProcessor{
    private final Scanner scanner;
    private final AccountService accountService;

    public DepositAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void executeOperation() {
        System.out.println("Enter account ID you want to deposit: ");
        Long accountId = Long.parseLong(scanner.nextLine());
        System.out.println("Enter money amount: ");
        Integer moneyToDeposit = Integer.parseInt(scanner.nextLine());

        accountService.depositAccount(accountId, moneyToDeposit);
        System.out.println("Account was successfully deposited");
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_DEPOSIT;
    }
}
