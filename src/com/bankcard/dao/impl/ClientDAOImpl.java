package com.bankcard.dao.impl;

import com.bankcard.dao.ClientDAO;
import com.bankcard.entity.Client;
import com.bankcard.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Client DAO implementation using JDBC
 */
public class ClientDAOImpl implements ClientDAO {

    private static final String INSERT_CLIENT = 
        "INSERT INTO client (nom, email, telephone) VALUES (?, ?, ?)";
    
    private static final String SELECT_BY_ID = 
        "SELECT * FROM client WHERE id = ?";
    
    private static final String SELECT_ALL = 
        "SELECT * FROM client";
    
    private static final String SELECT_BY_EMAIL = 
        "SELECT * FROM client WHERE email = ?";
    
    private static final String SELECT_BY_TELEPHONE = 
        "SELECT * FROM client WHERE telephone = ?";
    
    private static final String UPDATE_CLIENT = 
        "UPDATE client SET nom = ?, email = ?, telephone = ? WHERE id = ?";
    
    private static final String DELETE_BY_ID = 
        "DELETE FROM client WHERE id = ?";

    @Override
    public Client save(Client client) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_CLIENT, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, client.nom());
            stmt.setString(2, client.email());
            stmt.setString(3, client.telephone());
            
            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Échec de la création du client");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    Long id = generatedKeys.getLong(1);
                    return new Client(id, client.nom(), client.email(), client.telephone());
                } else {
                    throw new SQLException("Échec de la création du client, aucun ID généré");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la sauvegarde du client", e);
        }
    }

    @Override
    public Optional<Client> findById(Long id) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_ID)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToClient(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du client par ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Client> findAll() {
        List<Client> clients = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                clients.add(mapResultSetToClient(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération de tous les clients", e);
        }
        
        return clients;
    }
    
    @Override
    public Optional<Client> findByEmail(String email) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_EMAIL)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToClient(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du client par email", e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Client> findByTelephone(String telephone) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_TELEPHONE)) {
            
            stmt.setString(1, telephone);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToClient(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du client par téléphone", e);
        }
        return Optional.empty();
    }

    @Override
    public Client update(Client client) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_CLIENT)) {
            
            stmt.setString(1, client.nom());
            stmt.setString(2, client.email());
            stmt.setString(3, client.telephone());
            stmt.setLong(4, client.id());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Échec de la mise à jour du client, aucune ligne affectée");
            }
            
            return client;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du client", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_BY_ID)) {
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du client", e);
        }
    }

    private Client mapResultSetToClient(ResultSet rs) throws SQLException {
        return new Client(
            rs.getLong("id"),
            rs.getString("nom"),
            rs.getString("email"),
            rs.getString("telephone")
        );
    }
}