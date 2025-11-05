package com.banking.exceptions;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException() {
        super("Insufficient funds in account");
    }
    
    public InsufficientFundsException(String message) {
        super(message);
    }
}
