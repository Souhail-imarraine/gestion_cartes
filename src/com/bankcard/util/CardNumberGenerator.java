package com.bankcard.util;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Utility class for generating unique card numbers
 */
public class CardNumberGenerator {
    
    private static final SecureRandom random = new SecureRandom();
  
    private static final Set<String> generatedNumbers = new HashSet<>();
    
    // Prefixes for different card types
    private static final String DEBIT_PREFIX = "4000";      // Visa debit
    private static final String CREDIT_PREFIX = "5000";     // Mastercard credit
    private static final String PREPAID_PREFIX = "6000";    // Prepaid card
    
    /**
     * Generate unique card number for debit card
     * @return Unique 16-digit card number
     */
    public static String generateDebitCardNumber() {
        return generateCardNumber(DEBIT_PREFIX);
    }
    
    /**
     * Generate unique card number for credit card
     * @return Unique 16-digit card number
     */
    public static String generateCreditCardNumber() {
        return generateCardNumber(CREDIT_PREFIX);
    }
    
    /**
     * Generate unique card number for prepaid card
     * @return Unique 16-digit card number
     */
    public static String generatePrepaidCardNumber() {
        return generateCardNumber(PREPAID_PREFIX);
    }
    
    /**
     * Generate card number with given prefix
     * @param prefix Card type prefix
     * @return Unique 16-digit card number
     */
    private static String generateCardNumber(String prefix) {
        String cardNumber;
        do {
            StringBuilder sb = new StringBuilder(prefix);
            
            // Generate remaining 12 digits
            for (int i = 0; i < 12; i++) {
                sb.append(random.nextInt(10));
            }
            
            cardNumber = sb.toString();
        } while (generatedNumbers.contains(cardNumber));
        
        generatedNumbers.add(cardNumber);
        return cardNumber;
    }
    
    /**
     * Generate expiration date (3 years from now)
     * @return Expiration date
     */
    public static LocalDate generateExpirationDate() {
        return LocalDate.now().plusYears(3);
    }
    
    /**
     * Generate CVV code
     * @return 3-digit CVV
     */
    public static String generateCVV() {
        return String.format("%03d", random.nextInt(1000));
    }
    
    /**
     * Validate card number format
     * @param cardNumber Card number to validate
     * @return true if format is valid
     */
    public static boolean isValidCardNumber(String cardNumber) {
        return cardNumber != null && 
               cardNumber.matches("\\d{16}") && 
               luhnCheck(cardNumber);
    }
    
    /**
     * Luhn algorithm for card number validation
     * @param cardNumber Card number to check
     * @return true if passes Luhn check
     */
    private static boolean luhnCheck(String cardNumber) {
        int sum = 0;
        boolean alternate = false;
        
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));
            
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = (digit % 10) + 1;
                }
            }
            
            sum += digit;
            alternate = !alternate;
        }
        
        return (sum % 10) == 0;
    }
    
    /**
     * Mask card number for display (show only last 4 digits)
     * @param cardNumber Full card number
     * @return Masked card number
     */
    public static String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return cardNumber;
        }
        
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}