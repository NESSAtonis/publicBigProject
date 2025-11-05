package com.banking.services;
import com.banking.models.*;
import com.banking.dao.*;
import java.math.BigDecimal;
import java.util.*;

public class LoanService {
    private final LoanDAO loanDAO;
    private final CustomerDAO customerDAO;
    
    public LoanService(LoanDAO loanDAO, CustomerDAO customerDAO) {
        this.loanDAO = loanDAO;
        this.customerDAO = customerDAO;
    }
    
    public Loan applyForLoan(String customerId, BigDecimal amount, BigDecimal rate, 
                            int months, LoanType type) {
        Customer customer = customerDAO.findById(customerId);
        if (customer == null || !customer.isKycVerified()) {
            throw new IllegalArgumentException("Customer not found or not KYC verified");
        }
        
        Loan loan = new Loan(customerId, amount, rate, months, type);
        loanDAO.save(loan);
        System.out.println("✓ Loan application created: " + loan.getLoanId());
        return loan;
    }
    
    public boolean approveLoan(String loanId) {
        Loan loan = loanDAO.findById(loanId);
        if (loan == null) return false;
        
        loan.setStatus(LoanStatus.APPROVED);
        System.out.println("✓ Loan approved: " + loanId);
        return true;
    }
    
    public boolean makePayment(String loanId, BigDecimal amount) {
        Loan loan = loanDAO.findById(loanId);
        if (loan == null) return false;
        
        loan.makePayment(amount);
        System.out.println("✓ Loan payment processed: " + amount);
        return true;
    }
    
    public List<Loan> getCustomerLoans(String customerId) {
        return loanDAO.findByCustomerId(customerId);
    }
    
    public List<Loan> getAllLoans() {
        return loanDAO.findAll();
    }
}
