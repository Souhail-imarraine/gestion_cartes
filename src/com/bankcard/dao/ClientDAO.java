package com.bankcard.dao;

import com.bankcard.entity.Client;
import java.util.List;
import java.util.Optional;

/**
 * Client Data Access Object interface
 */
public interface ClientDAO {
    
    /**
     * Save a client
     * @param client Client to save
     * @return Saved client with generated ID
     */
    Client save(Client client);
    
    /**
     * Find client by ID
     * @param id Client ID
     * @return Optional containing client if found
     */
    Optional<Client> findById(Long id);
    
    /**
     * Find all clients
     * @return List of all clients
     */
    List<Client> findAll();
    
    /**
     * Find client by email
     * @param email Client email
     * @return Optional containing client if found
     */
    Optional<Client> findByEmail(String email);
    
    /**
     * Find client by phone number
     * @param telephone Client phone number
     * @return Optional containing client if found
     */
    Optional<Client> findByTelephone(String telephone);
    
    /**
     * Update a client
     * @param client Client to update
     * @return Updated client
     */
    Client update(Client client);
    
    /**
     * Delete a client by ID
     * @param id Client ID
     * @return true if deleted successfully
     */
    boolean deleteById(Long id);
}