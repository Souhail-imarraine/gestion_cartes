package com.bankcard.service;

import com.bankcard.entity.Client;
import java.util.List;
import java.util.Optional;

/**
 * Client service interface
 */
public interface ClientService {
    
    /**
     * Create a new client
     * @param nom Client name
     * @param email Client email
     * @param telephone Client phone number
     * @return Created client
     */
    Client createClient(String nom, String email, String telephone);
    
    /**
     * Find client by ID
     * @param id Client ID
     * @return Optional containing client if found
     */
    Optional<Client> findClientById(Long id);
    
    /**
     * Find all clients
     * @return List of all clients
     */
    List<Client> findAllClients();
    
    /**
     * Find client by email
     * @param email Client email
     * @return Optional containing client if found
     */
    Optional<Client> findClientByEmail(String email);
    
    /**
     * Find client by phone number
     * @param telephone Client phone number
     * @return Optional containing client if found
     */
    Optional<Client> findClientByTelephone(String telephone);
    
    /**
     * Update client information
     * @param client Client to update
     * @return Updated client
     */
    Client updateClient(Client client);
    
    /**
     * Delete client by ID
     * @param id Client ID
     * @return true if deleted successfully
     */
    boolean deleteClient(Long id);
    
    /**
     * Check if email is already used
     * @param email Email to check
     * @return true if email exists
     */
    boolean emailExists(String email);
}