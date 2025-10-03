package com.bankcard.service;

import com.bankcard.entity.AlerteFraude;
import com.bankcard.entity.NiveauAlerte;
import com.bankcard.entity.OperationCarte;
import java.util.List;

/**
 * Fraud detection service interface
 */
public interface FraudeService {
    
    /**
     * Analyze operation for fraud patterns
     * @param operation Operation to analyze
     * @return List of generated fraud alerts
     */
    List<AlerteFraude> analyzeOperation(OperationCarte operation);
    
    /**
     * Check for suspicious amount patterns
     * @param operation Operation to check
     * @return Fraud alert if suspicious, null otherwise
     */
    AlerteFraude checkSuspiciousAmount(OperationCarte operation);
    
    /**
     * Check for rapid location changes
     * @param operation Operation to check
     * @return Fraud alert if suspicious, null otherwise
     */
    AlerteFraude checkRapidLocationChange(OperationCarte operation);
    
    /**
     * Check for limit exceeded
     * @param operation Operation to check
     * @return Fraud alert if limit exceeded, null otherwise
     */
    AlerteFraude checkLimitExceeded(OperationCarte operation);
    
    /**
     * Check for unusual time patterns
     * @param operation Operation to check
     * @return Fraud alert if suspicious, null otherwise
     */
    AlerteFraude checkUnusualTimePattern(OperationCarte operation);
    
    /**
     * Create fraud alert
     * @param description Alert description
     * @param niveau Alert level
     * @param carteId Card ID
     * @return Created alert
     */
    AlerteFraude createFraudAlert(String description, NiveauAlerte niveau, Long carteId);
    
    /**
     * Get all fraud alerts for a card
     * @param carteId Card ID
     * @return List of fraud alerts
     */
    List<AlerteFraude> getCardFraudAlerts(Long carteId);
    
    /**
     * Get critical fraud alerts
     * @return List of critical alerts
     */
    List<AlerteFraude> getCriticalAlerts();
    
    /**
     * Process automatic card blocking
     * @param carteId Card ID
     * @param reason Blocking reason
     * @return true if card was blocked
     */
    boolean processAutomaticBlocking(Long carteId, String reason);
    
    /**
     * Calculate fraud risk score
     * @param carteId Card ID
     * @return Risk score (0-100)
     */
    int calculateFraudRiskScore(Long carteId);
}