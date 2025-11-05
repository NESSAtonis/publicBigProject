package com.banking.controllers;
import com.banking.models.*;
import com.banking.services.*;
import com.banking.reports.*;
import com.banking.notifications.*;
import java.math.BigDecimal;

public class BankingController {
    private AccountService accountService;
    private CustomerService customerService;
    private TransactionService transactionService;
    private LoanService loanService;
    private CardService cardService;
    private ReportGenerator reportGenerator;
    private NotificationService notificationService;
    
    public BankingController(AccountService accountService, CustomerService customerService,
                            TransactionService transactionService, LoanService loanService,
                            CardService cardService, ReportGenerator reportGenerator,
                            NotificationService notificationService) {
        this.accountService = accountService;
        this.customerService = customerService;
        this.transactionService = transactionService;
        this.loanService = loanService;
        this.cardService = cardService;
        this.reportGenerator = reportGenerator;
        this.notificationService = notificationService;
    }
    
    public void displayAllAccounts() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        ALL ACCOUNTS                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        accountService.getAllAccounts().forEach(System.out::println);
    }
    
    public void displayAllCustomers() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                       ALL CUSTOMERS                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        customerService.getAllCustomers().forEach(System.out::println);
    }
    
    public void displayRecentTransactions() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                   RECENT TRANSACTIONS                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        transactionService.getPendingTransactions().stream()
            .limit(10)
            .forEach(System.out::println);
    }
    
    public void generateAllReports() {
        reportGenerator.generateAccountSummary(accountService.getAllAccounts());
        reportGenerator.generateCustomerReport(customerService.getAllCustomers());
        reportGenerator.generateTransactionReport(transactionService.getPendingTransactions());
    }
}
