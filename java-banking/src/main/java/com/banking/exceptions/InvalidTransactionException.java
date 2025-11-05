package com.banking.exceptions;

public class InvalidTransactionException extends RuntimeException {
    public InvalidTransactionException() {
        super("Invalid transaction");
    }
    
    public InvalidTransactionException(String message) {
        super(message);
    }
}
