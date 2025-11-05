package com.banking.models;

public enum AccountType {
    CHECKING("Checking Account", 0.01),
    SAVINGS("Savings Account", 2.5),
    BUSINESS("Business Account", 0.5),
    INVESTMENT("Investment Account", 5.0),
    CREDIT("Credit Account", 18.5);

    private final String displayName;
    private final double defaultInterestRate;

    AccountType(String displayName, double defaultInterestRate) {
        this.displayName = displayName;
        this.defaultInterestRate = defaultInterestRate;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getDefaultInterestRate() {
        return defaultInterestRate;
    }
}
