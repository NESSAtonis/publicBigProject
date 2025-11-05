package com.banking.notifications;

public class EmailService {
    public void send(String to, String subject, String body) {
        System.out.println("📧 Email sent to " + to + ": " + subject);
    }
}
