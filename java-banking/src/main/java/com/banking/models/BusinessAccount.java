package com.banking.models;
import java.math.BigDecimal;

public class BusinessAccount extends Account {
    private String businessName;
    private String taxId;
    private BigDecimal transactionLimit;
    
    public BusinessAccount(String customerId, String businessName) {
        super(customerId, AccountType.BUSINESS);
        this.businessName = businessName;
        this.transactionLimit = new BigDecimal("50000");
        this.interestRate = new BigDecimal(AccountType.BUSINESS.getDefaultInterestRate());
    }
    
    @Override
    public boolean canWithdraw(BigDecimal amount) {
        return amount.compareTo(balance) <= 0 && 
               amount.compareTo(transactionLimit) <= 0 && 
               status.isOperational();
    }
    
    @Override
    public BigDecimal getAvailableBalance() {
        return balance;
    }
    
    @Override
    public void applyInterest() {
        BigDecimal interest = balance.multiply(interestRate.divide(new BigDecimal("100")))
                                    .divide(new BigDecimal("12"), 2, BigDecimal.ROUND_HALF_UP);
        deposit(interest);
    }
    
    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    public String getTaxId() { return taxId; }
    public void setTaxId(String taxId) { this.taxId = taxId; }
    public BigDecimal getTransactionLimit() { return transactionLimit; }
    public void setTransactionLimit(BigDecimal transactionLimit) { this.transactionLimit = transactionLimit; }
}
