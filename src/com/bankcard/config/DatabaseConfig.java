package com.bankcard.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database configuration and connection management
 */
public class DatabaseConfig {
    private static final String URL = "jdbc:mysql://localhost:3306/bank_cards_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
   
   public static Connection getConnection() throws SQLException{
    return DriverManager.getConnection(URL, USERNAME, PASSWORD);
   }

   
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Erreur lors de la fermeture de la connexion: " + e.getMessage());
            }
        }
    }

 
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la base de données: " + e.getMessage());
            return false;
        }
    }
}