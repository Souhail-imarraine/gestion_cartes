-- Schema de base de données pour le système de gestion des cartes bancaires
-- MySQL Database Schema

CREATE DATABASE IF NOT EXISTS bank_cards_db;
USE bank_cards_db;

-- Table Client
CREATE TABLE client (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telephone VARCHAR(20) NOT NULL,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_modification TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Table Carte
CREATE TABLE carte (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(16) NOT NULL UNIQUE,
    date_expiration DATE NOT NULL,
    statut ENUM('ACTIVE', 'SUSPENDUE', 'BLOQUEE') NOT NULL DEFAULT 'ACTIVE',
    type_carte ENUM('DEBIT', 'CREDIT', 'PREPAYEE') NOT NULL,
    id_client BIGINT NOT NULL,
    
    -- Champs spécifiques selon le type de carte
    plafond_journalier DECIMAL(10,2) NULL,  -- Pour carte de débit
    plafond_mensuel DECIMAL(10,2) NULL,     -- Pour carte de crédit
    taux_interet DECIMAL(5,4) NULL,         -- Pour carte de crédit
    solde_disponible DECIMAL(10,2) NULL,    -- Pour carte prépayée
    
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_modification TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (id_client) REFERENCES client(id) ON DELETE CASCADE,
    INDEX idx_client_id (id_client),
    INDEX idx_numero (numero),
    INDEX idx_statut (statut)
);

-- Table OperationCarte
CREATE TABLE operation_carte (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_operation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    montant DECIMAL(10,2) NOT NULL CHECK (montant > 0),
    type_operation ENUM('ACHAT', 'RETRAIT', 'PAIEMENTENLIGNE') NOT NULL,
    lieu VARCHAR(255) NOT NULL,
    id_carte BIGINT NOT NULL,
    
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (id_carte) REFERENCES carte(id) ON DELETE CASCADE,
    INDEX idx_carte_id (id_carte),
    INDEX idx_date_operation (date_operation),
    INDEX idx_type_operation (type_operation),
    INDEX idx_lieu (lieu)
);

-- Table AlerteFraude
CREATE TABLE alerte_fraude (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    description TEXT NOT NULL,
    niveau ENUM('INFO', 'AVERTISSEMENT', 'CRITIQUE') NOT NULL,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_carte BIGINT NOT NULL,
    resolu BOOLEAN DEFAULT FALSE,
    date_resolution TIMESTAMP NULL,
    
    FOREIGN KEY (id_carte) REFERENCES carte(id) ON DELETE CASCADE,
    INDEX idx_carte_id (id_carte),
    INDEX idx_niveau (niveau),
    INDEX idx_date_creation (date_creation),
    INDEX idx_resolu (resolu)
);

-- Vues utiles pour les rapports

-- Vue pour les statistiques des cartes actives
CREATE VIEW vue_cartes_actives AS
SELECT 
    c.type_carte,
    COUNT(*) as nombre_cartes,
    AVG(CASE 
        WHEN c.type_carte = 'DEBIT' THEN c.plafond_journalier
        WHEN c.type_carte = 'CREDIT' THEN c.plafond_mensuel
        WHEN c.type_carte = 'PREPAYEE' THEN c.solde_disponible
    END) as plafond_moyen
FROM carte c
WHERE c.statut = 'ACTIVE'
GROUP BY c.type_carte;

-- Vue pour l'historique des opérations avec informations client
CREATE VIEW vue_operations_client AS
SELECT 
    oc.id,
    oc.date_operation,
    oc.montant,
    oc.type_operation,
    oc.lieu,
    c.numero as numero_carte,
    c.type_carte,
    cl.nom as nom_client,
    cl.email as email_client
FROM operation_carte oc
JOIN carte c ON oc.id_carte = c.id
JOIN client cl ON c.id_client = cl.id;

-- Vue pour les alertes de fraude avec détails carte
CREATE VIEW vue_alertes_fraude AS
SELECT 
    af.id,
    af.description,
    af.niveau,
    af.date_creation,
    af.resolu,
    c.numero as numero_carte,
    c.type_carte,
    cl.nom as nom_client,
    cl.email as email_client
FROM alerte_fraude af
JOIN carte c ON af.id_carte = c.id
JOIN client cl ON c.id_client = cl.id;

-- Procédures stockées utiles

DELIMITER //

-- Procédure pour créer une alerte de fraude
CREATE PROCEDURE CreerAlerteFraude(
    IN p_description TEXT,
    IN p_niveau ENUM('INFO', 'AVERTISSEMENT', 'CRITIQUE'),
    IN p_id_carte BIGINT
)
BEGIN
    INSERT INTO alerte_fraude (description, niveau, id_carte)
    VALUES (p_description, p_niveau, p_id_carte);
    
    -- Si l'alerte est critique, bloquer automatiquement la carte
    IF p_niveau = 'CRITIQUE' THEN
        UPDATE carte SET statut = 'BLOQUEE' WHERE id = p_id_carte;
    END IF;
END //

-- Procédure pour obtenir les statistiques mensuelles
CREATE PROCEDURE StatistiquesMensuelles(
    IN p_annee INT,
    IN p_mois INT
)
BEGIN
    SELECT 
        type_operation,
        COUNT(*) as nombre_operations,
        SUM(montant) as montant_total,
        AVG(montant) as montant_moyen,
        MIN(montant) as montant_min,
        MAX(montant) as montant_max
    FROM operation_carte
    WHERE YEAR(date_operation) = p_annee 
      AND MONTH(date_operation) = p_mois
    GROUP BY type_operation
    ORDER BY montant_total DESC;
END //

-- Procédure pour détecter les opérations suspectes
CREATE PROCEDURE DetecterOperationsSuspectes(
    IN p_id_carte BIGINT,
    IN p_heures_precedentes INT DEFAULT 2
)
BEGIN
    DECLARE v_count INT DEFAULT 0;
    DECLARE v_montant_total DECIMAL(10,2) DEFAULT 0;
    DECLARE v_lieux_differents INT DEFAULT 0;
    
    -- Compter les opérations récentes
    SELECT 
        COUNT(*),
        SUM(montant),
        COUNT(DISTINCT lieu)
    INTO v_count, v_montant_total, v_lieux_differents
    FROM operation_carte
    WHERE id_carte = p_id_carte
      AND date_operation >= DATE_SUB(NOW(), INTERVAL p_heures_precedentes HOUR);
    
    -- Créer des alertes selon les critères
    IF v_count > 5 THEN
        CALL CreerAlerteFraude(
            CONCAT('Nombre élevé d''opérations détectées: ', v_count, ' opérations en ', p_heures_precedentes, ' heures'),
            'AVERTISSEMENT',
            p_id_carte
        );
    END IF;
    
    IF v_lieux_differents > 3 THEN
        CALL CreerAlerteFraude(
            CONCAT('Opérations dans ', v_lieux_differents, ' lieux différents en ', p_heures_precedentes, ' heures'),
            'CRITIQUE',
            p_id_carte
        );
    END IF;
    
    IF v_montant_total > 5000 THEN
        CALL CreerAlerteFraude(
            CONCAT('Montant élevé d''opérations: ', v_montant_total, ' € en ', p_heures_precedentes, ' heures'),
            'AVERTISSEMENT',
            p_id_carte
        );
    END IF;
END //

DELIMITER ;

-- Index pour optimiser les performances
CREATE INDEX idx_operation_carte_date_montant ON operation_carte(date_operation, montant);
CREATE INDEX idx_carte_client_statut ON carte(id_client, statut);
CREATE INDEX idx_alerte_niveau_date ON alerte_fraude(niveau, date_creation);

-- Données de test (optionnel)
INSERT INTO client (nom, email, telephone) VALUES
('Jean Dupont', 'jean.dupont@email.com', '0123456789'),
('Marie Martin', 'marie.martin@email.com', '0987654321'),
('Pierre Durand', 'pierre.durand@email.com', '0147258369');

INSERT INTO carte (numero, date_expiration, type_carte, id_client, plafond_journalier, plafond_mensuel, taux_interet, solde_disponible) VALUES
('4000123456789012', '2027-12-31', 'DEBIT', 1, 1000.00, NULL, NULL, NULL),
('5000987654321098', '2026-06-30', 'CREDIT', 2, NULL, 3000.00, 0.1950, NULL),
('6000555666777888', '2025-03-31', 'PREPAYEE', 3, NULL, NULL, NULL, 500.00);