package com.banking.services;
import com.banking.models.*;
import com.banking.dao.CustomerDAO;
import java.time.LocalDate;
import java.util.*;

public class CustomerService {
    private final CustomerDAO customerDAO;
    
    public CustomerService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }
    
    public Customer registerCustomer(String firstName, String lastName, String email,
                                    String phone, LocalDate dob) {
        // Check if email already exists
        Customer existing = customerDAO.findByEmail(email);
        if (existing != null) {
            throw new IllegalArgumentException("Email already registered");
        }
        
        Customer customer = new Customer(firstName, lastName, email, phone, dob);
        customerDAO.save(customer);
        System.out.println("✓ Registered customer: " + customer.getFullName());
        return customer;
    }
    
    public Customer getCustomer(String customerId) {
        return customerDAO.findById(customerId);
    }
    
    public Customer getCustomerByEmail(String email) {
        return customerDAO.findByEmail(email);
    }
    
    public List<Customer> getAllCustomers() {
        return customerDAO.findAll();
    }
    
    public List<Customer> getActiveCustomers() {
        return customerDAO.findByStatus(CustomerStatus.ACTIVE);
    }
    
    public boolean updateCustomer(String customerId, String email, String phone, String address) {
        Customer customer = customerDAO.findById(customerId);
        if (customer == null) return false;
        
        if (email != null) customer.setEmail(email);
        if (phone != null) customer.setPhoneNumber(phone);
        if (address != null) customer.setAddress(address);
        
        System.out.println("✓ Updated customer: " + customer.getFullName());
        return true;
    }
    
    public boolean completeKYC(String customerId, String ssn, CreditScore creditScore) {
        Customer customer = customerDAO.findById(customerId);
        if (customer == null) return false;
        
        customer.setSsn(ssn);
        customer.setCreditScore(creditScore);
        customer.completeKYC();
        
        System.out.println("✓ KYC completed for: " + customer.getFullName());
        return true;
    }
    
    public boolean suspendCustomer(String customerId, String reason) {
        Customer customer = customerDAO.findById(customerId);
        if (customer == null) return false;
        
        customer.setStatus(CustomerStatus.SUSPENDED);
        System.out.println("✓ Suspended customer: " + customer.getFullName() + " - Reason: " + reason);
        return true;
    }
    
    public boolean activateCustomer(String customerId) {
        Customer customer = customerDAO.findById(customerId);
        if (customer == null) return false;
        
        customer.setStatus(CustomerStatus.ACTIVE);
        System.out.println("✓ Activated customer: " + customer.getFullName());
        return true;
    }
}
