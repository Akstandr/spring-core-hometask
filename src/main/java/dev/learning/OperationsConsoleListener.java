package dev.learning;

import dev.learning.account.AccountService;
import dev.learning.processor.OperationType;
import dev.learning.processor.OperationsProcessor;
import dev.learning.user.UserService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Component
public class OperationsConsoleListener {
    private final Scanner scanner;
    private final UserService userService;
    private final AccountService accountService;
    private final Map<OperationType, OperationsProcessor> operationsMap;

    public OperationsConsoleListener(
            Scanner scanner,
            UserService userService,
            AccountService accountService,
            List<OperationsProcessor> operationsList
    ) {
        this.scanner = scanner;
        this.userService = userService;
        this.accountService = accountService;
        this.operationsMap = new HashMap<>();

        for (OperationsProcessor operationsProcessor : operationsList) {
            this.operationsMap.put(operationsProcessor.getOperationType(), operationsProcessor);
        }
    }

    public void listenConsole() {
        while (true) {
            System.out.println("Enter one of offered command:");
            for (OperationType operationType: operationsMap.keySet()) {
                System.out.println(operationType);
            }

            executeOperation(listenNextCommand());
        }

    }

    public OperationType listenNextCommand() {
        return OperationType.valueOf(scanner.nextLine());
    }

    public void executeOperation(OperationType command) {
        operationsMap.get(command).executeOperation();
    }

}
