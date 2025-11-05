package com.banking.services;
import com.banking.models.*;
import com.banking.dao.TransactionDAO;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class TransactionService {
    private final TransactionDAO transactionDAO;
    private final AccountService accountService;
    
    public TransactionService(TransactionDAO transactionDAO, AccountService accountService) {
        this.transactionDAO = transactionDAO;
        this.accountService = accountService;
    }
    
    public Transaction createDeposit(String accountId, BigDecimal amount, String description) {
        Transaction transaction = new Transaction(null, accountId, amount, 
                                                 TransactionType.DEPOSIT, description);
        
        if (accountService.deposit(accountId, amount)) {
            transaction.markAsCompleted();
            transactionDAO.save(transaction);
            System.out.println("✓ Deposit transaction completed: " + transaction.getReferenceNumber());
            return transaction;
        }
        
        transaction.markAsFailed("Account not found or inactive");
        transactionDAO.save(transaction);
        return transaction;
    }
    
    public Transaction createWithdrawal(String accountId, BigDecimal amount, String description) {
        Transaction transaction = new Transaction(accountId, null, amount,
                                                 TransactionType.WITHDRAWAL, description);
        
        if (accountService.withdraw(accountId, amount)) {
            transaction.markAsCompleted();
            transactionDAO.save(transaction);
            System.out.println("✓ Withdrawal transaction completed: " + transaction.getReferenceNumber());
            return transaction;
        }
        
        transaction.markAsFailed("Insufficient funds or account inactive");
        transactionDAO.save(transaction);
        return transaction;
    }
    
    public Transaction createTransfer(String fromAccountId, String toAccountId, 
                                     BigDecimal amount, String description) {
        Transaction transaction = new Transaction(fromAccountId, toAccountId, amount,
                                                 TransactionType.TRANSFER, description);
        
        if (accountService.transfer(fromAccountId, toAccountId, amount)) {
            transaction.markAsCompleted();
            transactionDAO.save(transaction);
            System.out.println("✓ Transfer transaction completed: " + transaction.getReferenceNumber());
            return transaction;
        }
        
        transaction.markAsFailed("Transfer failed - check accounts and balance");
        transactionDAO.save(transaction);
        return transaction;
    }
    
    public Transaction getTransaction(String transactionId) {
        return transactionDAO.findById(transactionId);
    }
    
    public List<Transaction> getAccountTransactions(String accountId) {
        return transactionDAO.findByAccountId(accountId);
    }
    
    public List<Transaction> getTransactionsByDateRange(LocalDateTime start, LocalDateTime end) {
        return transactionDAO.findByDateRange(start, end);
    }
    
    public List<Transaction> getPendingTransactions() {
        return transactionDAO.findByStatus(TransactionStatus.PENDING);
    }
    
    public BigDecimal getTotalTransactionAmount(String accountId, TransactionType type) {
        List<Transaction> transactions = transactionDAO.findByAccountId(accountId);
        return transactions.stream()
            .filter(t -> t.getType() == type && t.isCompleted())
            .map(Transaction::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
