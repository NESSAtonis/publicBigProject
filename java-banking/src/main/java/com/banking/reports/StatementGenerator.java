package com.banking.reports;
import com.banking.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class StatementGenerator {
    public void generateAccountStatement(Account account, List<Transaction> transactions) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ACCOUNT STATEMENT                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("\nAccount Number: " + account.getAccountNumber());
        System.out.println("Account Type: " + account.getAccountType());
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println("Statement Date: " + LocalDateTime.now());
        System.out.println("\nRecent Transactions:");
        System.out.println("-".repeat(80));
        
        transactions.stream()
            .limit(10)
            .forEach(t -> System.out.println(String.format("%-20s %-15s $%-10s %s",
                t.getTimestamp().toLocalDate(), t.getType(), t.getAmount(), t.getStatus())));
        
        System.out.println("═".repeat(80));
    }
}
