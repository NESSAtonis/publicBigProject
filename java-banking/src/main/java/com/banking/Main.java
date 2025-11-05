package com.banking;

import com.banking.models.*;
import com.banking.dao.*;
import com.banking.services.*;
import com.banking.controllers.*;
import com.banking.reports.*;
import com.banking.notifications.*;
import com.banking.security.*;
import com.banking.config.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║         " + BankingConfig.getBankInfo() + " - BANKING SYSTEM              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝");
        
        // Initialize DAOs
        AccountDAO accountDAO = new AccountDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        LoanDAO loanDAO = new LoanDAO();
        CardDAO cardDAO = new CardDAO();
        
        // Initialize Services
        AccountService accountService = new AccountService(accountDAO);
        CustomerService customerService = new CustomerService(customerDAO);
        TransactionService transactionService = new TransactionService(transactionDAO, accountService);
        LoanService loanService = new LoanService(loanDAO, customerDAO);
        CardService cardService = new CardService(cardDAO, accountDAO);
        
        // Initialize Supporting Services
        ReportGenerator reportGenerator = new ReportGenerator();
        StatementGenerator statementGenerator = new StatementGenerator();
        NotificationService notificationService = new NotificationService();
        AuthenticationService authService = new AuthenticationService(customerDAO);
        SecurityAudit securityAudit = new SecurityAudit();
        FraudDetection fraudDetection = new FraudDetection();
        
        // Initialize Controller
        BankingController controller = new BankingController(
            accountService, customerService, transactionService,
            loanService, cardService, reportGenerator, notificationService
        );
        
        // Demo: Populate sample data
        System.out.println("\n🔄 Initializing banking system with sample data...\n");
        populateSampleData(customerService, accountService, transactionService, 
                          loanService, cardService, notificationService);
        
        // Demo: Display system overview
        System.out.println("\n═══════════════════════════════════════════════════════════════════");
        System.out.println("                    SYSTEM DEMONSTRATION");
        System.out.println("═══════════════════════════════════════════════════════════════════\n");
        
        controller.displayAllCustomers();
        controller.displayAllAccounts();
        controller.displayRecentTransactions();
        
        // Generate comprehensive reports
        controller.generateAllReports();
        
        // Display statistics
        displaySystemStatistics(accountService, customerService, transactionService);
        
        System.out.println("\n═══════════════════════════════════════════════════════════════════");
        System.out.println("                    DEMO COMPLETED");
        System.out.println("═══════════════════════════════════════════════════════════════════");
    }
    
    private static void populateSampleData(CustomerService customerService, 
                                          AccountService accountService,
                                          TransactionService transactionService,
                                          LoanService loanService,
                                          CardService cardService,
                                          NotificationService notificationService) {
        // Register customers
        Customer john = customerService.registerCustomer("John", "Doe", 
            "john.doe@email.com", "+1234567890", LocalDate.of(1985, 5, 15));
        customerService.completeKYC(john.getCustomerId(), "123-45-6789", 
            new CreditScore(750));
        
        Customer sarah = customerService.registerCustomer("Sarah", "Smith",
            "sarah.smith@email.com", "+1234567891", LocalDate.of(1990, 8, 22));
        customerService.completeKYC(sarah.getCustomerId(), "987-65-4321",
            new CreditScore(680));
        
        Customer mike = customerService.registerCustomer("Michael", "Johnson",
            "mike.j@email.com", "+1234567892", LocalDate.of(1978, 3, 10));
        customerService.completeKYC(mike.getCustomerId(), "456-78-9012",
            new CreditScore(820));
        
        // Create accounts
        CheckingAccount johnChecking = accountService.createCheckingAccount(john.getCustomerId());
        john.addAccount(johnChecking.getAccountId());
        notificationService.notifyAccountCreated(john, johnChecking);
        
        SavingsAccount johnSavings = accountService.createSavingsAccount(john.getCustomerId());
        john.addAccount(johnSavings.getAccountId());
        
        CheckingAccount sarahChecking = accountService.createCheckingAccount(sarah.getCustomerId());
        sarah.addAccount(sarahChecking.getAccountId());
        
        BusinessAccount mikeBusiness = accountService.createBusinessAccount(
            mike.getCustomerId(), "Johnson Enterprises LLC");
        mike.addAccount(mikeBusiness.getAccountId());
        
        // Create transactions
        transactionService.createDeposit(johnChecking.getAccountId(), 
            new BigDecimal("5000.00"), "Initial deposit");
        transactionService.createDeposit(johnSavings.getAccountId(),
            new BigDecimal("10000.00"), "Savings deposit");
        transactionService.createDeposit(sarahChecking.getAccountId(),
            new BigDecimal("3000.00"), "Salary deposit");
        transactionService.createDeposit(mikeBusiness.getAccountId(),
            new BigDecimal("50000.00"), "Business capital");
        
        // Make transfers
        transactionService.createTransfer(johnChecking.getAccountId(),
            sarahChecking.getAccountId(), new BigDecimal("500.00"), "Gift");
        
        // Issue cards
        cardService.issueCard(johnChecking.getAccountId(), CardType.DEBIT);
        cardService.issueCard(sarahChecking.getAccountId(), CardType.CREDIT);
        
        // Create loans
        loanService.applyForLoan(sarah.getCustomerId(), new BigDecimal("15000"),
            new BigDecimal("5.5"), 60, LoanType.AUTO);
        
        System.out.println("✅ Sample data loaded successfully!\n");
    }
    
    private static void displaySystemStatistics(AccountService accountService,
                                               CustomerService customerService,
                                               TransactionService transactionService) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    SYSTEM STATISTICS                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        System.out.println("\nTotal Customers: " + customerService.getAllCustomers().size());
        System.out.println("Active Customers: " + customerService.getActiveCustomers().size());
        System.out.println("Total Accounts: " + accountService.getAllAccounts().size());
        
        BigDecimal totalBalance = accountService.getAllAccounts().stream()
            .map(Account::getBalance)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total System Balance: $" + totalBalance);
        
        System.out.println("\n═══════════════════════════════════════════════════════════════════");
    }
}
