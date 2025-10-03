package com.bankcard.dao;

import com.bankcard.entity.AlerteFraude;
import com.bankcard.entity.NiveauAlerte;
import java.util.List;
import java.util.Optional;

/**
 * Fraud Alert Data Access Object interface
 */
public interface AlerteDAO {
    
    /**
     * Save a fraud alert
     * @param alerte Fraud alert to save
     * @return Saved alert with generated ID
     */
    AlerteFraude save(AlerteFraude alerte);
    
    /**
     * Find alert by ID
     * @param id Alert ID
     * @return Optional containing alert if found
     */
    Optional<AlerteFraude> findById(Long id);
    
    /**
     * Find all alerts
     * @return List of all alerts
     */
    List<AlerteFraude> findAll();
    
    /**
     * Find alerts by card ID
     * @param carteId Card ID
     * @return List of alerts for the specified card
     */
    List<AlerteFraude> findByCarteId(Long carteId);
    
    /**
     * Find alerts by level
     * @param niveau Alert level
     * @return List of alerts with the specified level
     */
    List<AlerteFraude> findByNiveau(NiveauAlerte niveau);
    
    /**
     * Find unresolved critical alerts
     * @return List of critical alerts
     */
    List<AlerteFraude> findCriticalAlerts();
    
    /**
     * Delete an alert by ID
     * @param id Alert ID
     * @return true if deleted successfully
     */
    boolean deleteById(Long id);
}