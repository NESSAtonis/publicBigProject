package com.banking.notifications;
import com.banking.models.*;

public class NotificationService {
    private EmailService emailService = new EmailService();
    private SMSService smsService = new SMSService();
    
    public void notifyTransactionComplete(Customer customer, Transaction transaction) {
        String message = "Transaction " + transaction.getReferenceNumber() + 
                        " completed. Amount: $" + transaction.getAmount();
        emailService.send(customer.getEmail(), "Transaction Notification", message);
        smsService.send(customer.getPhoneNumber(), message);
    }
    
    public void notifyAccountCreated(Customer customer, Account account) {
        String message = "Your new " + account.getAccountType() + 
                        " account has been created. Account Number: " + account.getAccountNumber();
        emailService.send(customer.getEmail(), "New Account", message);
    }
    
    public void notifyLowBalance(Customer customer, Account account) {
        String message = "Your account " + account.getAccountNumber() + 
                        " has a low balance: $" + account.getBalance();
        emailService.send(customer.getEmail(), "Low Balance Alert", message);
        smsService.send(customer.getPhoneNumber(), message);
    }
}
