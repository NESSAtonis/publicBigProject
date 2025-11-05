package com.banking.models;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class Loan {
    private String loanId;
    private String customerId;
    private BigDecimal principalAmount;
    private BigDecimal outstandingBalance;
    private BigDecimal interestRate;
    private int termMonths;
    private LocalDate startDate;
    private LocalDate endDate;
    private LoanType loanType;
    private LoanStatus status;
    private BigDecimal monthlyPayment;
    
    public Loan(String customerId, BigDecimal amount, BigDecimal rate, int months, LoanType type) {
        this.loanId = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.principalAmount = amount;
        this.outstandingBalance = amount;
        this.interestRate = rate;
        this.termMonths = months;
        this.loanType = type;
        this.status = LoanStatus.PENDING;
        this.startDate = LocalDate.now();
        this.endDate = startDate.plusMonths(months);
        this.monthlyPayment = calculateMonthlyPayment();
    }
    
    private BigDecimal calculateMonthlyPayment() {
        double r = interestRate.doubleValue() / 100 / 12;
        double n = termMonths;
        double p = principalAmount.doubleValue();
        double payment = p * (r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
        return new BigDecimal(payment).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
    
    public void makePayment(BigDecimal amount) {
        this.outstandingBalance = this.outstandingBalance.subtract(amount);
        if (this.outstandingBalance.compareTo(BigDecimal.ZERO) <= 0) {
            this.status = LoanStatus.PAID_OFF;
        }
    }
    
    public String getLoanId() { return loanId; }
    public String getCustomerId() { return customerId; }
    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public BigDecimal getOutstandingBalance() { return outstandingBalance; }
    public BigDecimal getInterestRate() { return interestRate; }
    public int getTermMonths() { return termMonths; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public LoanType getLoanType() { return loanType; }
    public LoanStatus getStatus() { return status; }
    public void setStatus(LoanStatus status) { this.status = status; }
    public BigDecimal getMonthlyPayment() { return monthlyPayment; }
}
