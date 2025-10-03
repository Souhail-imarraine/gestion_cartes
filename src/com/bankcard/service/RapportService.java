package com.bankcard.service;

import com.bankcard.entity.Carte;
import com.bankcard.entity.OperationCarte;
import com.bankcard.entity.TypeOperation;
import java.util.List;
import java.util.Map;

/**
 * Report service interface for generating statistics and reports
 */
public interface RapportService {
    
    /**
     * Get top 5 most used cards
     * @return List of top 5 cards with usage statistics
     */
    List<Map<String, Object>> getTop5MostUsedCards();
    
    /**
     * Get monthly operation statistics by type
     * @param year Year
     * @param month Month
     * @return Map with operation type statistics
     */
    Map<TypeOperation, Long> getMonthlyOperationStatistics(int year, int month);
    
    /**
     * Get blocked and suspicious cards
     * @return List of blocked and suspicious cards
     */
    List<Carte> getBlockedAndSuspiciousCards();
    
    /**
     * Generate daily transaction report
     * @return List of daily transaction summaries
     */
    List<Map<String, Object>> getDailyTransactionReport();
    
    /**
     * Generate client activity report
     * @param clientId Client ID
     * @return Client activity summary
     */
    Map<String, Object> getClientActivityReport(Long clientId);
    
    /**
     * Get fraud detection statistics
     * @return Fraud detection statistics
     */
    Map<String, Object> getFraudDetectionStatistics();
    
    /**
     * Generate card lifecycle report
     * @return Card lifecycle statistics
     */
    Map<String, Object> getCardLifecycleReport();
    
    /**
     * Get transaction volume by location
     * @return Map of locations with transaction volumes
     */
    Map<String, Object> getTransactionVolumeByLocation();
    
    /**
     * Generate risk assessment report
     * @return Risk assessment summary
     */
    Map<String, Object> getRiskAssessmentReport();
}