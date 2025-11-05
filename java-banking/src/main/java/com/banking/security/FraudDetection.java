package com.banking.security;
import com.banking.models.Transaction;
import java.math.BigDecimal;

public class FraudDetection {
    private static final BigDecimal SUSPICIOUS_AMOUNT = new BigDecimal("10000");
    
    public boolean isSuspicious(Transaction transaction) {
        if (transaction.getAmount().compareTo(SUSPICIOUS_AMOUNT) > 0) {
            return true;
        }
        return false;
    }
    
    public void flagTransaction(Transaction transaction) {
        System.out.println("⚠ SUSPICIOUS TRANSACTION FLAGGED: " + transaction.getReferenceNumber());
    }
}
