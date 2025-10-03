package com.bankcard.service;

import com.bankcard.entity.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Card service interface
 */
public interface CarteService {
    
    /**
     * Create a debit card
     * @param clientId Client ID
     * @param plafondJournalier Daily limit
     * @return Created debit card
     */
    CarteDebit createCarteDebit(Long clientId, BigDecimal plafondJournalier);
    
    /**
     * Create a credit card
     * @param clientId Client ID
     * @param plafondMensuel Monthly limit
     * @param tauxInteret Interest rate
     * @return Created credit card
     */
    CarteCredit createCarteCredit(Long clientId, BigDecimal plafondMensuel, BigDecimal tauxInteret);
    
    /**
     * Create a prepaid card
     * @param clientId Client ID
     * @param soldeInitial Initial balance
     * @return Created prepaid card
     */
    CartePrepayee createCartePrepayee(Long clientId, BigDecimal soldeInitial);
    
    /**
     * Activate a card
     * @param carteId Card ID
     * @return true if activated successfully
     */
    boolean activateCard(Long carteId);
    
    /**
     * Suspend a card
     * @param carteId Card ID
     * @return true if suspended successfully
     */
    boolean suspendCard(Long carteId);
    
    /**
     * Block a card
     * @param carteId Card ID
     * @return true if blocked successfully
     */
    boolean blockCard(Long carteId);
    
    /**
     * Renew a card
     * @param carteId Card ID
     * @return Renewed card
     */
    Carte renewCard(Long carteId);
    
    /**
     * Find card by ID
     * @param id Card ID
     * @return Optional containing card if found
     */
    Optional<Carte> findCardById(Long id);
    
    /**
     * Find cards by client ID
     * @param clientId Client ID
     * @return List of client's cards
     */
    List<Carte> findCardsByClientId(Long clientId);
    
    /**
     * Find card by number
     * @param numero Card number
     * @return Optional containing card if found
     */
    Optional<Carte> findCardByNumber(String numero);
    
    /**
     * Check if operation is authorized
     * @param carteId Card ID
     * @param montant Operation amount
     * @return true if authorized
     */
    boolean isOperationAuthorized(Long carteId, BigDecimal montant);
    
    /**
     * Get blocked cards
     * @return List of blocked cards
     */
    List<Carte> getBlockedCards();
    
    /**
     * Get cards expiring soon
     * @param days Number of days to check
     * @return List of cards expiring within the specified days
     */
    List<Carte> getCardsExpiringSoon(int days);
}