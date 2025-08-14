package dev.learning.user;

import dev.learning.account.Account;
import dev.learning.account.AccountService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final AccountService accountService;
    private final Map<Long, User> usersMap;
    private Long idCounter;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
        this.usersMap = new HashMap<>();
        this.idCounter = 0L;
    }

    public Map<Long, User> getUsersMap() {
        return usersMap;
    }

    public User createUser(String login) {
        this.idCounter++;
        List<Account> accountList = new ArrayList<>();
        User user = new User(idCounter, login, accountList);
        var firstAccount = accountService.createAccount(user);
        user.getAccountList().add(firstAccount);

        usersMap.put(user.getId(), user);

        return user;
    }

    public User getUserById(Long id) {
        if (!usersMap.containsKey(id)) {
            throw new IllegalArgumentException("No such user with id=%s".formatted(id));
        }
        return usersMap.get(id);
    }

    public List<User> getAllUsers() {
        return usersMap.values().stream().toList();
    }
}
