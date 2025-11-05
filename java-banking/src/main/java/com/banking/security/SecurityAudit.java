package com.banking.security;
import java.time.LocalDateTime;
import java.util.*;

public class SecurityAudit {
    private List<AuditEntry> auditLog = new ArrayList<>();
    
    public void logAction(String userId, String action, String details) {
        AuditEntry entry = new AuditEntry(userId, action, details);
        auditLog.add(entry);
    }
    
    public List<AuditEntry> getAuditLog() {
        return new ArrayList<>(auditLog);
    }
    
    public static class AuditEntry {
        private String userId;
        private String action;
        private String details;
        private LocalDateTime timestamp;
        
        public AuditEntry(String userId, String action, String details) {
            this.userId = userId;
            this.action = action;
            this.details = details;
            this.timestamp = LocalDateTime.now();
        }
        
        public String getUserId() { return userId; }
        public String getAction() { return action; }
        public String getDetails() { return details; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
}
