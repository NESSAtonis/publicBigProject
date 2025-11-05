package com.banking.dao;
import com.banking.models.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TransactionDAO {
    private Map<String, Transaction> transactions = new ConcurrentHashMap<>();
    
    public void save(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
    }
    
    public Transaction findById(String id) {
        return transactions.get(id);
    }
    
    public List<Transaction> findByAccountId(String accountId) {
        return transactions.values().stream()
            .filter(t -> accountId.equals(t.getFromAccountId()) || 
                        accountId.equals(t.getToAccountId()))
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .collect(Collectors.toList());
    }
    
    public List<Transaction> findByStatus(TransactionStatus status) {
        return transactions.values().stream()
            .filter(t -> t.getStatus() == status)
            .collect(Collectors.toList());
    }
    
    public List<Transaction> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return transactions.values().stream()
            .filter(t -> t.getTimestamp().isAfter(start) && t.getTimestamp().isBefore(end))
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .collect(Collectors.toList());
    }
    
    public List<Transaction> findAll() {
        return new ArrayList<>(transactions.values());
    }
}
