package com.bankcard.ui;

import com.bankcard.entity.*;
import com.bankcard.service.*;
import com.bankcard.service.impl.ClientServiceImpl;
import com.bankcard.dao.impl.ClientDAOImpl;
import com.bankcard.config.DatabaseConfig;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main menu interface for the bank card management system
 */
public class MainMenu {
    
    private final Scanner scanner;
    private final ClientService clientService;
    private final CarteService carteService;
    private final OperationService operationService;
    private final FraudeService fraudeService;
    private final RapportService rapportService;
    
    public MainMenu() {
        this.scanner = new Scanner(System.in);
        
        // Initialize DAOs
        var clientDAO = new ClientDAOImpl();
        
        // Initialize services
        this.clientService = new ClientServiceImpl(clientDAO);
        this.carteService = null; // TODO: Implement CarteServiceImpl
        this.operationService = null; // TODO: Implement OperationServiceImpl
        this.fraudeService = null; // TODO: Implement FraudeServiceImpl
        this.rapportService = null; // TODO: Implement RapportServiceImpl
    }
    
    /**
     * Start the main menu application
     */
    public void start() {
        System.out.println("=================================");
        System.out.println("  SYSTÈME DE GESTION DES CARTES");
        System.out.println("=================================");
        
        // Test database connection
        if (!DatabaseConfig.testConnection()) {
            System.err.println("Erreur: Impossible de se connecter à la base de données!");
            System.err.println("Veuillez vérifier votre configuration de base de données.");
            return;
        }
        
        System.out.println("Connexion à la base de données établie avec succès!");
        
        while (true) {
            displayMainMenu();
            int choice = getIntInput();
            
            try {
                switch (choice) {
                    case 1 -> handleClientManagement();
                    case 2 -> handleCardManagement();
                    case 3 -> handleOperations();
                    case 4 -> handleFraudAnalysis();
                    case 5 -> handleReports();
                    case 6 -> handleImportExport();
                    case 0 -> {
                        System.out.println("Au revoir!");
                        return;
                    }
                    default -> System.out.println("Option invalide. Veuillez réessayer.");
                }
            } catch (Exception e) {
                System.err.println("Erreur: " + e.getMessage());
                System.out.println("Appuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\\n" + "=".repeat(50));
        System.out.println("                 MENU PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. Gestion des clients");
        System.out.println("2. Gestion des cartes");
        System.out.println("3. Opérations sur cartes");
        System.out.println("4. Analyse des fraudes");
        System.out.println("5. Rapports et statistiques");
        System.out.println("6. Import/Export");
        System.out.println("0. Quitter");
        System.out.println("=".repeat(50));
        System.out.print("Votre choix: ");
    }
    
    private void handleClientManagement() {
        while (true) {
            System.out.println("\\n" + "=".repeat(40));
            System.out.println("         GESTION DES CLIENTS");
            System.out.println("=".repeat(40));
            System.out.println("1. Créer un client");
            System.out.println("2. Rechercher un client");
            System.out.println("3. Lister tous les clients");
            System.out.println("4. Modifier un client");
            System.out.println("5. Supprimer un client");
            System.out.println("0. Retour au menu principal");
            System.out.print("Votre choix: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> createClient();
                case 2 -> searchClient();
                case 3 -> listAllClients();
                case 4 -> updateClient();
                case 5 -> deleteClient();
                case 0 -> { return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }
    
    private void handleCardManagement() {
        while (true) {
            System.out.println("\\n" + "=".repeat(40));
            System.out.println("         GESTION DES CARTES");
            System.out.println("=".repeat(40));
            System.out.println("1. Émettre une carte de débit");
            System.out.println("2. Émettre une carte de crédit");
            System.out.println("3. Émettre une carte prépayée");
            System.out.println("4. Activer une carte");
            System.out.println("5. Suspendre une carte");
            System.out.println("6. Bloquer une carte");
            System.out.println("7. Renouveler une carte");
            System.out.println("8. Consulter les cartes d'un client");
            System.out.println("0. Retour au menu principal");
            System.out.print("Votre choix: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> createDebitCard();
                case 2 -> createCreditCard();
                case 3 -> createPrepaidCard();
                case 4 -> activateCard();
                case 5 -> suspendCard();
                case 6 -> blockCard();
                case 7 -> renewCard();
                case 8 -> viewClientCards();
                case 0 -> { return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }
    
    private void handleOperations() {
        while (true) {
            System.out.println("\\n" + "=".repeat(40));
            System.out.println("       OPÉRATIONS SUR CARTES");
            System.out.println("=".repeat(40));
            System.out.println("1. Effectuer un achat");
            System.out.println("2. Effectuer un retrait");
            System.out.println("3. Paiement en ligne");
            System.out.println("4. Consulter l'historique d'une carte");
            System.out.println("5. Consulter l'historique d'un client");
            System.out.println("0. Retour au menu principal");
            System.out.print("Votre choix: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> processOperation(TypeOperation.ACHAT);
                case 2 -> processOperation(TypeOperation.RETRAIT);
                case 3 -> processOperation(TypeOperation.PAIEMENTENLIGNE);
                case 4 -> viewCardHistory();
                case 5 -> viewClientHistory();
                case 0 -> { return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }
    
    private void handleFraudAnalysis() {
        while (true) {
            System.out.println("\\n" + "=".repeat(40));
            System.out.println("       ANALYSE DES FRAUDES");
            System.out.println("=".repeat(40));
            System.out.println("1. Lancer une analyse globale");
            System.out.println("2. Analyser une carte spécifique");
            System.out.println("3. Voir les alertes critiques");
            System.out.println("4. Voir les cartes bloquées");
            System.out.println("0. Retour au menu principal");
            System.out.print("Votre choix: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> runGlobalFraudAnalysis();
                case 2 -> analyzeSpecificCard();
                case 3 -> viewCriticalAlerts();
                case 4 -> viewBlockedCards();
                case 0 -> { return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }
    
    private void handleReports() {
        while (true) {
            System.out.println("\\n" + "=".repeat(40));
            System.out.println("     RAPPORTS ET STATISTIQUES");
            System.out.println("=".repeat(40));
            System.out.println("1. Top 5 des cartes les plus utilisées");
            System.out.println("2. Statistiques mensuelles");
            System.out.println("3. Rapport d'activité client");
            System.out.println("4. Rapport de détection de fraude");
            System.out.println("5. Rapport du cycle de vie des cartes");
            System.out.println("0. Retour au menu principal");
            System.out.print("Votre choix: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> showTop5Cards();
                case 2 -> showMonthlyStatistics();
                case 3 -> showClientActivityReport();
                case 4 -> showFraudDetectionReport();
                case 5 -> showCardLifecycleReport();
                case 0 -> { return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }
    
    private void handleImportExport() {
        System.out.println("\\nFonctionnalité Import/Export - En cours de développement");
        System.out.println("Appuyez sur Entrée pour continuer...");
        scanner.nextLine();
    }
    
    // Helper methods for client management
    private void createClient() {
        System.out.println("\\n--- Création d'un nouveau client ---");
        
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Téléphone: ");
        String telephone = scanner.nextLine().trim();
        
        try {
            Client client = clientService.createClient(nom, email, telephone);
            System.out.println("Client créé avec succès! ID: " + client.id());
        } catch (Exception e) {
            System.err.println("Erreur lors de la création du client: " + e.getMessage());
        }
    }
    
    private void searchClient() {
        System.out.println("\\n--- Recherche de client ---");
        System.out.println("1. Par ID");
        System.out.println("2. Par email");
        System.out.println("3. Par téléphone");
        System.out.print("Votre choix: ");
        
        int choice = getIntInput();
        Optional<Client> client = Optional.empty();
        
        switch (choice) {
            case 1 -> {
                System.out.print("ID du client: ");
                Long id = getLongInput();
                client = clientService.findClientById(id);
            }
            case 2 -> {
                System.out.print("Email: ");
                String email = scanner.nextLine().trim();
                client = clientService.findClientByEmail(email);
            }
            case 3 -> {
                System.out.print("Téléphone: ");
                String telephone = scanner.nextLine().trim();
                client = clientService.findClientByTelephone(telephone);
            }
            default -> System.out.println("Option invalide.");
        }
        
        if (client.isPresent()) {
            displayClientInfo(client.get());
        } else {
            System.out.println("Client non trouvé.");
        }
    }
    
    private void listAllClients() {
        System.out.println("\\n--- Liste de tous les clients ---");
        List<Client> clients = clientService.findAllClients();
        
        if (clients.isEmpty()) {
            System.out.println("Aucun client trouvé.");
        } else {
            clients.forEach(this::displayClientInfo);
        }
    }
    
    private void updateClient() {
        System.out.println("\\n--- Modification d'un client ---");
        System.out.print("ID du client à modifier: ");
        Long id = getLongInput();
        
        Optional<Client> existingClient = clientService.findClientById(id);
        if (existingClient.isEmpty()) {
            System.out.println("Client non trouvé.");
            return;
        }
        
        Client client = existingClient.get();
        System.out.println("Client actuel:");
        displayClientInfo(client);
        
        System.out.print("Nouveau nom (actuel: " + client.nom() + "): ");
        String nom = scanner.nextLine().trim();
        if (nom.isEmpty()) nom = client.nom();
        
        System.out.print("Nouvel email (actuel: " + client.email() + "): ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) email = client.email();
        
        System.out.print("Nouveau téléphone (actuel: " + client.telephone() + "): ");
        String telephone = scanner.nextLine().trim();
        if (telephone.isEmpty()) telephone = client.telephone();
        
        try {
            Client updatedClient = new Client(id, nom, email, telephone);
            clientService.updateClient(updatedClient);
            System.out.println("Client mis à jour avec succès!");
        } catch (Exception e) {
            System.err.println("Erreur lors de la mise à jour: " + e.getMessage());
        }
    }
    
    private void deleteClient() {
        System.out.println("\\n--- Suppression d'un client ---");
        System.out.print("ID du client à supprimer: ");
        Long id = getLongInput();
        
        Optional<Client> client = clientService.findClientById(id);
        if (client.isEmpty()) {
            System.out.println("Client non trouvé.");
            return;
        }
        
        displayClientInfo(client.get());
        System.out.print("Êtes-vous sûr de vouloir supprimer ce client? (oui/non): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if ("oui".equals(confirmation)) {
            if (clientService.deleteClient(id)) {
                System.out.println("Client supprimé avec succès!");
            } else {
                System.out.println("Erreur lors de la suppression.");
            }
        } else {
            System.out.println("Suppression annulée.");
        }
    }
    
    // Placeholder methods for card management (to be implemented)
    private void createDebitCard() {
        System.out.println("Création de carte de débit - En cours de développement");
    }
    
    private void createCreditCard() {
        System.out.println("Création de carte de crédit - En cours de développement");
    }
    
    private void createPrepaidCard() {
        System.out.println("Création de carte prépayée - En cours de développement");
    }
    
    private void activateCard() {
        System.out.println("Activation de carte - En cours de développement");
    }
    
    private void suspendCard() {
        System.out.println("Suspension de carte - En cours de développement");
    }
    
    private void blockCard() {
        System.out.println("Blocage de carte - En cours de développement");
    }
    
    private void renewCard() {
        System.out.println("Renouvellement de carte - En cours de développement");
    }
    
    private void viewClientCards() {
        System.out.println("Consultation des cartes client - En cours de développement");
    }
    
    // Placeholder methods for operations (to be implemented)
    private void processOperation(TypeOperation type) {
        System.out.println("Traitement d'opération " + type + " - En cours de développement");
    }
    
    private void viewCardHistory() {
        System.out.println("Historique de carte - En cours de développement");
    }
    
    private void viewClientHistory() {
        System.out.println("Historique client - En cours de développement");
    }
    
    // Placeholder methods for fraud analysis (to be implemented)
    private void runGlobalFraudAnalysis() {
        System.out.println("Analyse globale des fraudes - En cours de développement");
    }
    
    private void analyzeSpecificCard() {
        System.out.println("Analyse de carte spécifique - En cours de développement");
    }
    
    private void viewCriticalAlerts() {
        System.out.println("Alertes critiques - En cours de développement");
    }
    
    private void viewBlockedCards() {
        System.out.println("Cartes bloquées - En cours de développement");
    }
    
    // Placeholder methods for reports (to be implemented)
    private void showTop5Cards() {
        System.out.println("Top 5 des cartes - En cours de développement");
    }
    
    private void showMonthlyStatistics() {
        System.out.println("Statistiques mensuelles - En cours de développement");
    }
    
    private void showClientActivityReport() {
        System.out.println("Rapport d'activité client - En cours de développement");
    }
    
    private void showFraudDetectionReport() {
        System.out.println("Rapport de détection de fraude - En cours de développement");
    }
    
    private void showCardLifecycleReport() {
        System.out.println("Rapport du cycle de vie des cartes - En cours de développement");
    }
    
    // Utility methods
    private void displayClientInfo(Client client) {
        System.out.println("ID: " + client.id());
        System.out.println("Nom: " + client.nom());
        System.out.println("Email: " + client.email());
        System.out.println("Téléphone: " + client.telephone());
        System.out.println("-".repeat(30));
    }
    
    private int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un nombre valide: ");
            }
        }
    }
    
    private Long getLongInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un nombre valide: ");
            }
        }
    }
    
    private BigDecimal getBigDecimalInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un montant valide: ");
            }
        }
    }
}