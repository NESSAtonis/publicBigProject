package com.banking.exceptions;

public class AccountFrozenException extends RuntimeException {
    public AccountFrozenException() {
        super("Account is frozen");
    }
    
    public AccountFrozenException(String message) {
        super(message);
    }
}
