package com.bankcard.dao;

import com.bankcard.entity.OperationCarte;
import com.bankcard.entity.TypeOperation;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Operation Data Access Object interface
 */
public interface OperationDAO {
    
    /**
     * Save an operation
     * @param operation Operation to save
     * @return Saved operation with generated ID
     */
    OperationCarte save(OperationCarte operation);
    
    /**
     * Find operation by ID
     * @param id Operation ID
     * @return Optional containing operation if found
     */
    Optional<OperationCarte> findById(Long id);
    
    /**
     * Find all operations
     * @return List of all operations
     */
    List<OperationCarte> findAll();
    
    /**
     * Find operations by card ID
     * @param carteId Card ID
     * @return List of operations for the specified card
     */
    List<OperationCarte> findByCarteId(Long carteId);
    
    /**
     * Find operations by type
     * @param type Operation type
     * @return List of operations of the specified type
     */
    List<OperationCarte> findByType(TypeOperation type);
    
    /**
     * Find operations by date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of operations within the date range
     */
    List<OperationCarte> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Find operations by card ID and date range
     * @param carteId Card ID
     * @param startDate Start date
     * @param endDate End date
     * @return List of operations for the card within the date range
     */
    List<OperationCarte> findByCarteIdAndDateRange(Long carteId, LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Find recent operations by card ID
     * @param carteId Card ID
     * @param hours Number of hours to look back
     * @return List of recent operations
     */
    List<OperationCarte> findRecentByCarteId(Long carteId, int hours);
    
    /**
     * Delete an operation by ID
     * @param id Operation ID
     * @return true if deleted successfully
     */
    boolean deleteById(Long id);
}