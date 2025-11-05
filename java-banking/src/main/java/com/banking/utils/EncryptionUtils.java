package com.banking.utils;
import java.util.Base64;

public class EncryptionUtils {
    public static String encrypt(String data) {
        return Base64.getEncoder().encodeToString(data.getBytes());
    }
    
    public static String decrypt(String encryptedData) {
        return new String(Base64.getDecoder().decode(encryptedData));
    }
    
    public static String hashPin(String pin) {
        return String.format("%08d", pin.hashCode() & 0xFFFFFFFF);
    }
}
