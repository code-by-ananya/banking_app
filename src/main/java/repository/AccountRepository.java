package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    private final Map<String, Account> accountByNumber = new HashMap<>();

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountByNumber.get(accountNumber));
    }

    public void save(Account account){
        accountByNumber.put(account.getAccountNumber(),account);
    }

    public List<Account> findall() {
        return new ArrayList<>(accountByNumber.values());
    }


}
