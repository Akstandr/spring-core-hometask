package dev.learning.account;

import dev.learning.user.User;
import dev.learning.user.UserService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AccountService {
    private final AccountProperties accountProperties;
    private final Map<Long, Account> accountMap;
    private Long idCounter;

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
        this.accountMap = new HashMap<>();
        this.idCounter = 0L;
    }

    public Account createAccount(User user) {
        this.idCounter++;
        Account account = new Account(this.idCounter, user.getId(), accountProperties.getDefaultAccountAmount());
        accountMap.put(account.getId(), account);
        user.getAccountList().add(account);
        return account;
    }

    public List<Account> getUserAccounts(Long userId) {
        return accountMap
                .values()
                .stream()
                .filter(it -> it.getUserId().equals(userId))
                .toList();
    }

    public void transferMoney(Long fromId, Long toId, Integer moneyAmount) {
        if (!accountMap.containsKey(fromId)) {
            throw new IllegalArgumentException("No such account with id=%s".formatted(fromId));
        }
        if (!accountMap.containsKey(toId)) {
            throw new IllegalArgumentException("No such account with id=%s".formatted(toId));
        }


        Account accountFrom = accountMap.get(fromId);
        Account accountTo = accountMap.get(toId);

        if (accountFrom.getMoneyAmount() < moneyAmount) {
            throw new IllegalArgumentException("Cannot transfer money: requested amount=%s is bigger than total amount on account".formatted(moneyAmount));
        }

        accountFrom.setMoneyAmount(accountFrom.getMoneyAmount() - moneyAmount);

        Integer totalAmountToTransfer;

        if (accountFrom.getId().equals(accountTo.getId())) {
            totalAmountToTransfer = moneyAmount;
        } else {
            totalAmountToTransfer = moneyAmount - moneyAmount * accountProperties.getDefaultAccountAmount();
        }

        accountTo.setMoneyAmount(accountTo.getMoneyAmount()+ totalAmountToTransfer);
    }

    public void depositAccount(Long accountId, Integer moneyToDeposit) {
        if (!accountMap.containsKey(accountId)) {
            throw new IllegalArgumentException("No such account with id=%s".formatted(accountId));
        }

        Account accountToDeposit = accountMap.get(accountId);

        if (moneyToDeposit <= 0) {
            throw new IllegalArgumentException("Cannot deposit not positive amount=%s".formatted(moneyToDeposit));
        }

        if (accountToDeposit.getMoneyAmount() < moneyToDeposit) {
            throw new IllegalArgumentException("Cannot deposit money: requested amount=%s is bigger than total amount on account".formatted(moneyToDeposit));
        }

        accountToDeposit.setMoneyAmount(accountToDeposit.getMoneyAmount() + moneyToDeposit);
    }

    public void withdrawAccount(Long accountId, Integer moneyToWithdraw) {
        if (!accountMap.containsKey(accountId)) {
            throw new IllegalArgumentException("No such account with id=%s".formatted(accountId));
        }

        Account accountToDeposit = accountMap.get(accountId);

        if (moneyToWithdraw <= 0) {
            throw new IllegalArgumentException("Cannot deposit not positive amount=%s".formatted(moneyToWithdraw));
        }

        if (accountToDeposit.getMoneyAmount() < moneyToWithdraw) {
            throw new IllegalArgumentException("Cannot withdraw money: requested amount=%s is bigger than total amount on account".formatted(moneyToWithdraw));
        }

        accountToDeposit.setMoneyAmount(accountToDeposit.getMoneyAmount() - moneyToWithdraw);
    }

    public void closeAccount(Long accountId) {
        if (!accountMap.containsKey(accountId)) {
            throw new IllegalArgumentException("No such account with id=%s".formatted(accountId));
        }

        Account accountToClose = accountMap.get(accountId);

        if (getUserAccounts(accountToClose.getUserId()).size() == 1) {
            throw new IllegalArgumentException("Cannot close the only one account");
        }

        Account accountToDeposit = getUserAccounts(accountToClose.getUserId())
                .stream().filter(it -> !Objects.equals(it.getId(), accountId)).findFirst().orElseThrow();
        accountToDeposit.setMoneyAmount(accountToDeposit.getMoneyAmount() + accountToClose.getMoneyAmount());

        accountMap.remove(accountId);
    }
}
