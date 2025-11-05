package com.banking.config;
import java.math.BigDecimal;

public class BankingConfig {
    public static final String BANK_NAME = "Global Trust Bank";
    public static final String BANK_CODE = "GTB";
    public static final BigDecimal MINIMUM_DEPOSIT = new BigDecimal("10.00");
    public static final BigDecimal ATM_DAILY_LIMIT = new BigDecimal("500.00");
    public static final int MAX_LOGIN_ATTEMPTS = 3;
    public static final boolean ENABLE_FRAUD_DETECTION = true;
    
    public static String getBankInfo() {
        return BANK_NAME + " (" + BANK_CODE + ")";
    }
}
