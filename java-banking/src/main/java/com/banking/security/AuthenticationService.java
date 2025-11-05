package com.banking.security;
import com.banking.models.Customer;
import com.banking.dao.CustomerDAO;
import java.util.*;

public class AuthenticationService {
    private CustomerDAO customerDAO;
    private Map<String, String> sessions = new HashMap<>();
    
    public AuthenticationService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }
    
    public String login(String email, String password) {
        Customer customer = customerDAO.findByEmail(email);
        if (customer == null) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        
        String sessionToken = UUID.randomUUID().toString();
        sessions.put(sessionToken, customer.getCustomerId());
        customer.updateLastLogin();
        
        System.out.println("✓ User logged in: " + email);
        return sessionToken;
    }
    
    public void logout(String sessionToken) {
        sessions.remove(sessionToken);
        System.out.println("✓ User logged out");
    }
    
    public boolean isAuthenticated(String sessionToken) {
        return sessions.containsKey(sessionToken);
    }
    
    public String getCustomerIdFromSession(String sessionToken) {
        return sessions.get(sessionToken);
    }
}
