package com.banking.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer {
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String ssn; // Social Security Number (encrypted)
    private CustomerType customerType;
    private CustomerStatus status;
    private LocalDateTime registeredAt;
    private LocalDateTime lastLoginAt;
    private List<String> accountIds;
    private CreditScore creditScore;
    private boolean kycVerified;
    private String preferredLanguage;

    public Customer() {
        this.customerId = UUID.randomUUID().toString();
        this.accountIds = new ArrayList<>();
        this.registeredAt = LocalDateTime.now();
        this.status = CustomerStatus.PENDING_VERIFICATION;
        this.customerType = CustomerType.INDIVIDUAL;
        this.kycVerified = false;
        this.preferredLanguage = "EN";
    }

    public Customer(String firstName, String lastName, String email, 
                   String phoneNumber, LocalDate dateOfBirth) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getAge() {
        return LocalDate.now().getYear() - dateOfBirth.getYear();
    }

    public void addAccount(String accountId) {
        if (!accountIds.contains(accountId)) {
            accountIds.add(accountId);
        }
    }

    public void removeAccount(String accountId) {
        accountIds.remove(accountId);
    }

    public void updateLastLogin() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public void completeKYC() {
        this.kycVerified = true;
        if (this.status == CustomerStatus.PENDING_VERIFICATION) {
            this.status = CustomerStatus.ACTIVE;
        }
    }

    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }
    
    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }
    
    public CustomerStatus getStatus() { return status; }
    public void setStatus(CustomerStatus status) { this.status = status; }
    
    public LocalDateTime getRegisteredAt() { return registeredAt; }
    
    public LocalDateTime getLastLoginAt() { return lastLoginAt; }
    
    public List<String> getAccountIds() { return new ArrayList<>(accountIds); }
    
    public CreditScore getCreditScore() { return creditScore; }
    public void setCreditScore(CreditScore creditScore) { this.creditScore = creditScore; }
    
    public boolean isKycVerified() { return kycVerified; }
    
    public String getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(String preferredLanguage) { this.preferredLanguage = preferredLanguage; }

    @Override
    public String toString() {
        return String.format("Customer[%s, Name: %s, Email: %s, Status: %s, Accounts: %d]",
            customerId.substring(0, 8), getFullName(), email, status, accountIds.size());
    }
}
