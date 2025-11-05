package com.banking.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Account {
    protected String accountId;
    protected String customerId;
    protected String accountNumber;
    protected BigDecimal balance;
    protected AccountType accountType;
    protected AccountStatus status;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
    protected BigDecimal interestRate;
    protected String currency;

    public Account() {
        this.accountId = UUID.randomUUID().toString();
        this.accountNumber = generateAccountNumber();
        this.balance = BigDecimal.ZERO;
        this.status = AccountStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.currency = "USD";
    }

    public Account(String customerId, AccountType accountType) {
        this();
        this.customerId = customerId;
        this.accountType = accountType;
    }

    private String generateAccountNumber() {
        return String.format("%012d", (long)(Math.random() * 1000000000000L));
    }

    public abstract boolean canWithdraw(BigDecimal amount);
    public abstract BigDecimal getAvailableBalance();
    public abstract void applyInterest();

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance = this.balance.add(amount);
        this.updatedAt = LocalDateTime.now();
    }

    public void withdraw(BigDecimal amount) {
        if (!canWithdraw(amount)) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal");
        }
        this.balance = this.balance.subtract(amount);
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { 
        this.balance = balance;
        this.updatedAt = LocalDateTime.now();
    }
    
    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
    
    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { 
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    @Override
    public String toString() {
        return String.format("Account[%s, Number: %s, Type: %s, Balance: %s %s, Status: %s]",
            accountId.substring(0, 8), accountNumber, accountType, currency, balance, status);
    }
}
