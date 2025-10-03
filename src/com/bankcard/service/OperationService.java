package com.bankcard.service;

import com.bankcard.entity.OperationCarte;
import com.bankcard.entity.TypeOperation;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Operation service interface
 */
public interface OperationService {
    
    /**
     * Process a card operation
     * @param carteId Card ID
     * @param montant Operation amount
     * @param type Operation type
     * @param lieu Operation location
     * @return Processed operation
     */
    OperationCarte processOperation(Long carteId, BigDecimal montant, TypeOperation type, String lieu);
    
    /**
     * Find operation by ID
     * @param id Operation ID
     * @return Optional containing operation if found
     */
    Optional<OperationCarte> findOperationById(Long id);
    
    /**
     * Get card operation history
     * @param carteId Card ID
     * @return List of operations for the card
     */
    List<OperationCarte> getCardOperationHistory(Long carteId);
    
    /**
     * Get client operation history
     * @param clientId Client ID
     * @return List of operations for all client's cards
     */
    List<OperationCarte> getClientOperationHistory(Long clientId);
    
    /**
     * Get operations by type
     * @param type Operation type
     * @return List of operations of the specified type
     */
    List<OperationCarte> getOperationsByType(TypeOperation type);
    
    /**
     * Get operations within date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of operations within the date range
     */
    List<OperationCarte> getOperationsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Get recent operations for a card
     * @param carteId Card ID
     * @param hours Number of hours to look back
     * @return List of recent operations
     */
    List<OperationCarte> getRecentOperations(Long carteId, int hours);
    
    /**
     * Calculate total amount for operations
     * @param operations List of operations
     * @return Total amount
     */
    BigDecimal calculateTotalAmount(List<OperationCarte> operations);
    
    /**
     * Get top cards by usage
     * @param limit Number of top cards to return
     * @return List of card IDs ordered by usage
     */
    List<Long> getTopCardsByUsage(int limit);
}