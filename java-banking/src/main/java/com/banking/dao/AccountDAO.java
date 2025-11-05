package com.banking.dao;
import com.banking.models.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class AccountDAO {
    private Map<String, Account> accounts = new ConcurrentHashMap<>();
    
    public void save(Account account) {
        accounts.put(account.getAccountId(), account);
    }
    
    public Account findById(String id) {
        return accounts.get(id);
    }
    
    public Account findByAccountNumber(String accountNumber) {
        return accounts.values().stream()
            .filter(a -> a.getAccountNumber().equals(accountNumber))
            .findFirst().orElse(null);
    }
    
    public List<Account> findByCustomerId(String customerId) {
        return accounts.values().stream()
            .filter(a -> a.getCustomerId().equals(customerId))
            .collect(Collectors.toList());
    }
    
    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }
    
    public List<Account> findByStatus(AccountStatus status) {
        return accounts.values().stream()
            .filter(a -> a.getStatus() == status)
            .collect(Collectors.toList());
    }
    
    public boolean delete(String id) {
        return accounts.remove(id) != null;
    }
}
