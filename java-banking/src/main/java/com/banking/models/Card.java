package com.banking.models;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.*;

public class Card {
    private String cardId;
    private String accountId;
    private String cardNumber;
    private String cvv;
    private LocalDate expiryDate;
    private CardType cardType;
    private CardStatus status;
    private BigDecimal creditLimit;
    private String pin;
    
    public Card(String accountId, CardType cardType) {
        this.cardId = UUID.randomUUID().toString();
        this.accountId = accountId;
        this.cardNumber = generateCardNumber();
        this.cvv = generateCVV();
        this.expiryDate = LocalDate.now().plusYears(4);
        this.cardType = cardType;
        this.status = CardStatus.ACTIVE;
        this.creditLimit = new BigDecimal("5000");
    }
    
    private String generateCardNumber() {
        return String.format("4532%012d", (long)(Math.random() * 1000000000000L));
    }
    
    private String generateCVV() {
        return String.format("%03d", (int)(Math.random() * 1000));
    }
    
    public boolean isValid() {
        return status == CardStatus.ACTIVE && expiryDate.isAfter(LocalDate.now());
    }
    
    public String getCardId() { return cardId; }
    public String getAccountId() { return accountId; }
    public String getCardNumber() { return cardNumber; }
    public String getMaskedCardNumber() { return "****-****-****-" + cardNumber.substring(12); }
    public String getCvv() { return cvv; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public CardType getCardType() { return cardType; }
    public CardStatus getStatus() { return status; }
    public void setStatus(CardStatus status) { this.status = status; }
    public BigDecimal getCreditLimit() { return creditLimit; }
    public void setCreditLimit(BigDecimal creditLimit) { this.creditLimit = creditLimit; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
}
