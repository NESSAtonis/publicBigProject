package com.banking.dao;
import com.banking.models.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CardDAO {
    private Map<String, Card> cards = new ConcurrentHashMap<>();
    
    public void save(Card card) {
        cards.put(card.getCardId(), card);
    }
    
    public Card findById(String id) {
        return cards.get(id);
    }
    
    public Card findByCardNumber(String cardNumber) {
        return cards.values().stream()
            .filter(c -> c.getCardNumber().equals(cardNumber))
            .findFirst().orElse(null);
    }
    
    public List<Card> findByAccountId(String accountId) {
        return cards.values().stream()
            .filter(c -> c.getAccountId().equals(accountId))
            .collect(Collectors.toList());
    }
    
    public List<Card> findAll() {
        return new ArrayList<>(cards.values());
    }
}
