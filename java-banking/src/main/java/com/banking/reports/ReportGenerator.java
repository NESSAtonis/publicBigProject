package com.banking.reports;
import com.banking.models.*;
import com.banking.services.*;
import java.math.BigDecimal;
import java.util.*;

public class ReportGenerator {
    private void printDivider() {
        System.out.println("═".repeat(80));
    }
    
    public void generateAccountSummary(List<Account> accounts) {
        System.out.println("\n");
        printDivider();
        System.out.println("ACCOUNT SUMMARY REPORT".indent(40));
        printDivider();
        
        System.out.println("\nTotal Accounts: " + accounts.size());
        
        Map<AccountType, Long> typeCount = new HashMap<>();
        BigDecimal totalBalance = BigDecimal.ZERO;
        
        for (Account account : accounts) {
            typeCount.put(account.getAccountType(), 
                         typeCount.getOrDefault(account.getAccountType(), 0L) + 1);
            totalBalance = totalBalance.add(account.getBalance());
        }
        
        System.out.println("\nAccounts by Type:");
        typeCount.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count));
        
        System.out.println("\nTotal Balance Across All Accounts: $" + totalBalance);
        printDivider();
    }
    
    public void generateCustomerReport(List<Customer> customers) {
        System.out.println("\n");
        printDivider();
        System.out.println("CUSTOMER REPORT".indent(40));
        printDivider();
        
        System.out.println("\nTotal Customers: " + customers.size());
        
        long activeCount = customers.stream()
            .filter(c -> c.getStatus() == CustomerStatus.ACTIVE).count();
        long verifiedCount = customers.stream()
            .filter(Customer::isKycVerified).count();
        
        System.out.println("Active Customers: " + activeCount);
        System.out.println("KYC Verified: " + verifiedCount);
        printDivider();
    }
    
    public void generateTransactionReport(List<Transaction> transactions) {
        System.out.println("\n");
        printDivider();
        System.out.println("TRANSACTION REPORT".indent(40));
        printDivider();
        
        System.out.println("\nTotal Transactions: " + transactions.size());
        
        BigDecimal totalAmount = transactions.stream()
            .filter(Transaction::isCompleted)
            .map(Transaction::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        System.out.println("Total Transaction Volume: $" + totalAmount);
        
        Map<TransactionType, Long> typeCount = new HashMap<>();
        for (Transaction t : transactions) {
            typeCount.put(t.getType(), typeCount.getOrDefault(t.getType(), 0L) + 1);
        }
        
        System.out.println("\nTransactions by Type:");
        typeCount.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count));
        
        printDivider();
    }
}
