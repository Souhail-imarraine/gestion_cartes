package com.bankcard.dao;

import com.bankcard.entity.Carte;
import com.bankcard.entity.StatutCarte;
import java.util.List;
import java.util.Optional;

/**
 * Card Data Access Object interface
 */
public interface CarteDAO {
    
    /**
     * Save a card
     * @param carte Card to save
     * @return Saved card with generated ID
     */
    Carte save(Carte carte);
    
    /**
     * Find card by ID
     * @param id Card ID
     * @return Optional containing card if found
     */
    Optional<Carte> findById(Long id);
    
    /**
     * Find all cards
     * @return List of all cards
     */
    List<Carte> findAll();
    
    /**
     * Find cards by client ID
     * @param clientId Client ID
     * @return List of cards belonging to the client
     */
    List<Carte> findByClientId(Long clientId);
    
    /**
     * Find card by card number
     * @param numero Card number
     * @return Optional containing card if found
     */
    Optional<Carte> findByNumero(String numero);
    
    /**
     * Find cards by status
     * @param statut Card status
     * @return List of cards with the specified status
     */
    List<Carte> findByStatut(StatutCarte statut);
    
    /**
     * Update a card
     * @param carte Card to update
     * @return Updated card
     */
    Carte update(Carte carte);
    
    /**
     * Delete a card by ID
     * @param id Card ID
     * @return true if deleted successfully
     */
    boolean deleteById(Long id);
}