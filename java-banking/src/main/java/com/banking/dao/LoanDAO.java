package com.banking.dao;
import com.banking.models.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class LoanDAO {
    private Map<String, Loan> loans = new ConcurrentHashMap<>();
    
    public void save(Loan loan) {
        loans.put(loan.getLoanId(), loan);
    }
    
    public Loan findById(String id) {
        return loans.get(id);
    }
    
    public List<Loan> findByCustomerId(String customerId) {
        return loans.values().stream()
            .filter(l -> l.getCustomerId().equals(customerId))
            .collect(Collectors.toList());
    }
    
    public List<Loan> findByStatus(LoanStatus status) {
        return loans.values().stream()
            .filter(l -> l.getStatus() == status)
            .collect(Collectors.toList());
    }
    
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }
}
