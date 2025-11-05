package com.banking.dao;
import com.banking.models.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CustomerDAO {
    private Map<String, Customer> customers = new ConcurrentHashMap<>();
    
    public void save(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }
    
    public Customer findById(String id) {
        return customers.get(id);
    }
    
    public Customer findByEmail(String email) {
        return customers.values().stream()
            .filter(c -> c.getEmail().equalsIgnoreCase(email))
            .findFirst().orElse(null);
    }
    
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }
    
    public List<Customer> findByStatus(CustomerStatus status) {
        return customers.values().stream()
            .filter(c -> c.getStatus() == status)
            .collect(Collectors.toList());
    }
    
    public boolean delete(String id) {
        return customers.remove(id) != null;
    }
}
