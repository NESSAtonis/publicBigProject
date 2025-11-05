package com.banking.notifications;

public class SMSService {
    public void send(String phoneNumber, String message) {
        System.out.println("📱 SMS sent to " + phoneNumber + ": " + message);
    }
}
