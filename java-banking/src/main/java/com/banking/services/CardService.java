package com.banking.services;
import com.banking.models.*;
import com.banking.dao.*;
import java.util.*;

public class CardService {
    private final CardDAO cardDAO;
    private final AccountDAO accountDAO;
    
    public CardService(CardDAO cardDAO, AccountDAO accountDAO) {
        this.cardDAO = cardDAO;
        this.accountDAO = accountDAO;
    }
    
    public Card issueCard(String accountId, CardType cardType) {
        Account account = accountDAO.findById(accountId);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        
        Card card = new Card(accountId, cardType);
        cardDAO.save(card);
        System.out.println("✓ Card issued: " + card.getMaskedCardNumber());
        return card;
    }
    
    public boolean blockCard(String cardId) {
        Card card = cardDAO.findById(cardId);
        if (card == null) return false;
        
        card.setStatus(CardStatus.BLOCKED);
        System.out.println("✓ Card blocked: " + card.getMaskedCardNumber());
        return true;
    }
    
    public List<Card> getAccountCards(String accountId) {
        return cardDAO.findByAccountId(accountId);
    }
    
    public List<Card> getAllCards() {
        return cardDAO.findAll();
    }
}
