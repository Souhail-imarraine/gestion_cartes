package com.bankcard.service.impl;

import com.bankcard.dao.ClientDAO;
import com.bankcard.entity.Client;
import com.bankcard.service.ClientService;

import java.util.List;
import java.util.Optional;

/**
 * Client service implementation
 */
public class ClientServiceImpl implements ClientService {
    
    private final ClientDAO clientDAO;
    
    public ClientServiceImpl(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }
    
    @Override
    public Client createClient(String nom, String email, String telephone) {
        // Check if email already exists
        if (emailExists(email)) {
            throw new IllegalArgumentException("Un client avec cet email existe déjà");
        }
        
        Client client = new Client(null, nom, email, telephone);
        return clientDAO.save(client);
    }
    
    @Override
    public Optional<Client> findClientById(Long id) {
        return clientDAO.findById(id);
    }
    
    @Override
    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }
    
    @Override
    public Optional<Client> findClientByEmail(String email) {
        return clientDAO.findByEmail(email);
    }
    
    @Override
    public Optional<Client> findClientByTelephone(String telephone) {
        return clientDAO.findByTelephone(telephone);
    }
    
    @Override
    public Client updateClient(Client client) {
        // Check if client exists
        Optional<Client> existing = clientDAO.findById(client.id());
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Client non trouvé");
        }
        
        // Check if new email is already used by another client
        Optional<Client> emailCheck = clientDAO.findByEmail(client.email());
        if (emailCheck.isPresent() && !emailCheck.get().id().equals(client.id())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé par un autre client");
        }
        
        return clientDAO.update(client);
    }
    
    @Override
    public boolean deleteClient(Long id) {
        return clientDAO.deleteById(id);
    }
    
    @Override
    public boolean emailExists(String email) {
        return clientDAO.findByEmail(email).isPresent();
    }
}