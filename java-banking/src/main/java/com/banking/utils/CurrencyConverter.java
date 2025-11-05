package com.banking.utils;
import java.math.BigDecimal;
import java.util.*;

public class CurrencyConverter {
    private static Map<String, BigDecimal> exchangeRates = new HashMap<>();
    
    static {
        exchangeRates.put("USD", new BigDecimal("1.00"));
        exchangeRates.put("EUR", new BigDecimal("0.92"));
        exchangeRates.put("GBP", new BigDecimal("0.79"));
        exchangeRates.put("JPY", new BigDecimal("149.50"));
        exchangeRates.put("CAD", new BigDecimal("1.36"));
    }
    
    public static BigDecimal convert(BigDecimal amount, String from, String to) {
        BigDecimal fromRate = exchangeRates.getOrDefault(from, BigDecimal.ONE);
        BigDecimal toRate = exchangeRates.getOrDefault(to, BigDecimal.ONE);
        return amount.divide(fromRate, 4, BigDecimal.ROUND_HALF_UP).multiply(toRate);
    }
}
