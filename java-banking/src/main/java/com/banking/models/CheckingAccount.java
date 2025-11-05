package com.banking.models;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private BigDecimal overdraftLimit;
    private BigDecimal monthlyFee;
    private int freeTransactionsPerMonth;
    private int transactionCount;

    public CheckingAccount(String customerId) {
        super(customerId, AccountType.CHECKING);
        this.overdraftLimit = new BigDecimal("500.00");
        this.monthlyFee = new BigDecimal("5.00");
        this.freeTransactionsPerMonth = 20;
        this.transactionCount = 0;
        this.interestRate = new BigDecimal(AccountType.CHECKING.getDefaultInterestRate());
    }

    @Override
    public boolean canWithdraw(BigDecimal amount) {
        BigDecimal availableWithOverdraft = balance.add(overdraftLimit);
        return amount.compareTo(availableWithOverdraft) <= 0 && status.isOperational();
    }

    @Override
    public BigDecimal getAvailableBalance() {
        return balance.add(overdraftLimit);
    }

    @Override
    public void applyInterest() {
        if (balance.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal interest = balance.multiply(interestRate.divide(new BigDecimal("100")))
                                        .divide(new BigDecimal("12"), 2, BigDecimal.ROUND_HALF_UP);
            deposit(interest);
        }
    }

    public void applyMonthlyFee() {
        if (balance.compareTo(new BigDecimal("1000")) < 0) {
            this.balance = this.balance.subtract(monthlyFee);
        }
    }

    public void incrementTransactionCount() {
        this.transactionCount++;
    }

    public void resetMonthlyTransactionCount() {
        this.transactionCount = 0;
    }

    public BigDecimal getTransactionFee() {
        if (transactionCount > freeTransactionsPerMonth) {
            return new BigDecimal("1.50");
        }
        return BigDecimal.ZERO;
    }

    // Getters and Setters
    public BigDecimal getOverdraftLimit() { return overdraftLimit; }
    public void setOverdraftLimit(BigDecimal overdraftLimit) { this.overdraftLimit = overdraftLimit; }
    
    public BigDecimal getMonthlyFee() { return monthlyFee; }
    public void setMonthlyFee(BigDecimal monthlyFee) { this.monthlyFee = monthlyFee; }
    
    public int getFreeTransactionsPerMonth() { return freeTransactionsPerMonth; }
    public void setFreeTransactionsPerMonth(int freeTransactionsPerMonth) { 
        this.freeTransactionsPerMonth = freeTransactionsPerMonth; 
    }
    
    public int getTransactionCount() { return transactionCount; }
}
