# Configuration de Base de Données

## MySQL Configuration

### Paramètres de Connexion
- **Host** : localhost
- **Port** : 3306
- **Database** : bank_cards_db
- **Username** : root (à modifier selon votre configuration)
- **Password** : (vide par défaut, à modifier pour la production)

### Configuration dans DatabaseConfig.java
```java
private static final String URL = "jdbc:mysql://localhost:3306/bank_cards_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "votre_mot_de_passe";
```

## Instructions d'Installation

### 1. Installation MySQL
- Télécharger et installer MySQL Server 8.0+
- Démarrer le service MySQL
- Se connecter avec un client MySQL (MySQL Workbench, phpMyAdmin, etc.)

### 2. Création de la Base de Données
```sql
-- Exécuter le contenu du fichier database_schema.sql
-- Ou suivre ces étapes :

CREATE DATABASE bank_cards_db;
USE bank_cards_db;

-- Puis exécuter le reste du script
```

### 3. Vérification de l'Installation
```sql
-- Vérifier que les tables ont été créées
SHOW TABLES;

-- Vérifier les données de test
SELECT * FROM client;
SELECT * FROM carte;
```

### 4. Configuration des Privilèges
```sql
-- Créer un utilisateur dédié (recommandé pour la production)
CREATE USER 'bankcard_user'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON bank_cards_db.* TO 'bankcard_user'@'localhost';
FLUSH PRIVILEGES;
```

## Dépendances JDBC

Le fichier `mysql-connector-j-9.4.0.jar` dans le dossier `lib/` contient le driver MySQL JDBC.

### Alternative : Téléchargement Manuel
Si vous devez télécharger le driver :
1. Aller sur https://dev.mysql.com/downloads/connector/j/
2. Télécharger MySQL Connector/J
3. Placer le fichier JAR dans le dossier `lib/`

## Troubleshooting

### Erreur de Connexion
- Vérifier que MySQL est démarré
- Vérifier les paramètres de connexion
- Vérifier les privilèges utilisateur
- Vérifier le port MySQL (3306 par défaut)

### Erreur de Driver
- Vérifier que le fichier JAR est dans le classpath
- Vérifier la version du driver MySQL

### Erreur de Base de Données
- Vérifier que la base `bank_cards_db` existe
- Exécuter le script SQL de création
- Vérifier les droits sur la base de données