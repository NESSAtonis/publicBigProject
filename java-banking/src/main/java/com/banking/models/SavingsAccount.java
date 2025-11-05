package com.banking.models;

import java.math.BigDecimal;

public class SavingsAccount extends Account {
    private int maxWithdrawalsPerMonth;
    private int withdrawalCount;
    private BigDecimal minimumBalance;
    private BigDecimal penaltyFee;

    public SavingsAccount(String customerId) {
        super(customerId, AccountType.SAVINGS);
        this.maxWithdrawalsPerMonth = 6;
        this.withdrawalCount = 0;
        this.minimumBalance = new BigDecimal("100.00");
        this.penaltyFee = new BigDecimal("10.00");
        this.interestRate = new BigDecimal(AccountType.SAVINGS.getDefaultInterestRate());
    }

    @Override
    public boolean canWithdraw(BigDecimal amount) {
        if (!status.isOperational()) {
            return false;
        }
        if (withdrawalCount >= maxWithdrawalsPerMonth) {
            return false;
        }
        return balance.subtract(amount).compareTo(minimumBalance) >= 0;
    }

    @Override
    public BigDecimal getAvailableBalance() {
        return balance.subtract(minimumBalance);
    }

    @Override
    public void applyInterest() {
        BigDecimal interest = balance.multiply(interestRate.divide(new BigDecimal("100")))
                                    .divide(new BigDecimal("12"), 2, BigDecimal.ROUND_HALF_UP);
        deposit(interest);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        super.withdraw(amount);
        withdrawalCount++;
        
        // Apply penalty if balance falls below minimum
        if (balance.compareTo(minimumBalance) < 0) {
            this.balance = this.balance.subtract(penaltyFee);
        }
    }

    public void resetMonthlyWithdrawalCount() {
        this.withdrawalCount = 0;
    }

    public boolean hasReachedWithdrawalLimit() {
        return withdrawalCount >= maxWithdrawalsPerMonth;
    }

    // Getters and Setters
    public int getMaxWithdrawalsPerMonth() { return maxWithdrawalsPerMonth; }
    public void setMaxWithdrawalsPerMonth(int maxWithdrawalsPerMonth) { 
        this.maxWithdrawalsPerMonth = maxWithdrawalsPerMonth; 
    }
    
    public int getWithdrawalCount() { return withdrawalCount; }
    
    public BigDecimal getMinimumBalance() { return minimumBalance; }
    public void setMinimumBalance(BigDecimal minimumBalance) { this.minimumBalance = minimumBalance; }
    
    public BigDecimal getPenaltyFee() { return penaltyFee; }
    public void setPenaltyFee(BigDecimal penaltyFee) { this.penaltyFee = penaltyFee; }
}
