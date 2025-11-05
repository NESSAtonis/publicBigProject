package com.banking.services;
import com.banking.models.*;
import com.banking.dao.AccountDAO;
import java.math.BigDecimal;
import java.util.*;

public class AccountService {
    private final AccountDAO accountDAO;
    
    public AccountService(AccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }
    
    public CheckingAccount createCheckingAccount(String customerId) {
        CheckingAccount account = new CheckingAccount(customerId);
        accountDAO.save(account);
        System.out.println("✓ Created checking account: " + account.getAccountNumber());
        return account;
    }
    
    public SavingsAccount createSavingsAccount(String customerId) {
        SavingsAccount account = new SavingsAccount(customerId);
        accountDAO.save(account);
        System.out.println("✓ Created savings account: " + account.getAccountNumber());
        return account;
    }
    
    public BusinessAccount createBusinessAccount(String customerId, String businessName) {
        BusinessAccount account = new BusinessAccount(customerId, businessName);
        accountDAO.save(account);
        System.out.println("✓ Created business account: " + account.getAccountNumber());
        return account;
    }
    
    public Account getAccount(String accountId) {
        return accountDAO.findById(accountId);
    }
    
    public Account getAccountByNumber(String accountNumber) {
        return accountDAO.findByAccountNumber(accountNumber);
    }
    
    public List<Account> getCustomerAccounts(String customerId) {
        return accountDAO.findByCustomerId(customerId);
    }
    
    public List<Account> getAllAccounts() {
        return accountDAO.findAll();
    }
    
    public boolean deposit(String accountId, BigDecimal amount) {
        Account account = accountDAO.findById(accountId);
        if (account == null) return false;
        account.deposit(amount);
        System.out.println("✓ Deposited " + amount + " to account " + account.getAccountNumber());
        return true;
    }
    
    public boolean withdraw(String accountId, BigDecimal amount) {
        Account account = accountDAO.findById(accountId);
        if (account == null || !account.canWithdraw(amount)) return false;
        account.withdraw(amount);
        System.out.println("✓ Withdrew " + amount + " from account " + account.getAccountNumber());
        return true;
    }
    
    public boolean transfer(String fromAccountId, String toAccountId, BigDecimal amount) {
        Account fromAccount = accountDAO.findById(fromAccountId);
        Account toAccount = accountDAO.findById(toAccountId);
        
        if (fromAccount == null || toAccount == null) return false;
        if (!fromAccount.canWithdraw(amount)) return false;
        
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
        System.out.println("✓ Transferred " + amount + " from " + fromAccount.getAccountNumber() + 
                         " to " + toAccount.getAccountNumber());
        return true;
    }
    
    public boolean closeAccount(String accountId) {
        Account account = accountDAO.findById(accountId);
        if (account == null) return false;
        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            System.out.println("✗ Cannot close account with non-zero balance");
            return false;
        }
        account.setStatus(AccountStatus.CLOSED);
        System.out.println("✓ Closed account: " + account.getAccountNumber());
        return true;
    }
    
    public void applyMonthlyInterest() {
        List<Account> accounts = accountDAO.findAll();
        for (Account account : accounts) {
            if (account.getStatus().isOperational()) {
                account.applyInterest();
            }
        }
        System.out.println("✓ Applied monthly interest to all accounts");
    }
}
