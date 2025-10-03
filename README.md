<<<<<<< HEAD
# gestion_cartes
=======
# Système de Gestion des Cartes Bancaires

## Description

Système de gestion des cartes bancaires avec détection de fraude développé en Java 17. Cette application console permet de gérer le cycle de vie des cartes bancaires, suivre les opérations en temps réel, et détecter automatiquement les comportements suspects.

## Fonctionnalités

### Gestion des Clients
- Créer, modifier, supprimer des clients
- Rechercher par ID, email ou téléphone
- Validation des données client

### Gestion des Cartes
- Émission de cartes (débit, crédit, prépayée)
- Activation, suspension, blocage de cartes
- Renouvellement automatique
- Gestion des plafonds et limites

### Opérations sur Cartes
- Traitement des achats, retraits, paiements en ligne
- Vérification des autorisations
- Historique détaillé des opérations

### Détection de Fraude
- Analyse automatique des comportements suspects
- Alertes en temps réel (INFO, AVERTISSEMENT, CRITIQUE)
- Blocage automatique en cas de fraude critique
- Détection de changements de lieu rapides
- Surveillance des montants inhabituels

### Rapports et Statistiques
- Top 5 des cartes les plus utilisées
- Statistiques mensuelles par type d'opération
- Rapports d'activité client
- Analyse des risques de fraude

## Architecture

### Structure du Projet
```
src/
├── com/bankcard/
│   ├── entity/          # Entités métier (Client, Carte, Operation, etc.)
│   ├── dao/             # Interface d'accès aux données
│   │   └── impl/        # Implémentations JDBC
│   ├── service/         # Services métier
│   │   └── impl/        # Implémentations des services
│   ├── ui/              # Interface utilisateur console
│   ├── util/            # Classes utilitaires
│   └── config/          # Configuration base de données
├── resources/           # Fichiers de ressources
└── Main.java           # Point d'entrée
```

### Technologies Utilisées
- **Java 17** : Records, Sealed Classes, Stream API, Optional
- **JDBC** : Accès base de données
- **MySQL** : Base de données relationnelle
- **Architecture en couches** : Entity, DAO, Service, UI

## Prérequis

- Java 17 ou supérieur
- MySQL 8.0 ou supérieur
- MySQL Connector/J (inclus dans lib/)

## Installation

1. **Cloner le projet**
   ```bash
   git clone [url-du-projet]
   cd bank_cards_projet
   ```

2. **Configurer la base de données**
   - Créer une base de données MySQL
   - Exécuter le script `resources/database_schema.sql`
   - Modifier la configuration dans `DatabaseConfig.java`

3. **Configurer la connexion**
   ```java
   // Dans DatabaseConfig.java
   private static final String URL = "jdbc:mysql://localhost:3306/bank_cards_db";
   private static final String USERNAME = "votre_username";
   private static final String PASSWORD = "votre_password";
   ```

4. **Compiler et exécuter**
   ```bash
   # Compilation
   javac -cp "lib/*" -d bin src/**/*.java
   
   # Exécution
   java -cp "bin:lib/*" Main
   ```

## Utilisation

### Menu Principal
L'application propose un menu interactif avec les options suivantes :

1. **Gestion des clients** : CRUD complet des clients
2. **Gestion des cartes** : Émission et gestion du cycle de vie
3. **Opérations sur cartes** : Traitement des transactions
4. **Analyse des fraudes** : Détection et gestion des alertes
5. **Rapports et statistiques** : Génération de rapports
6. **Import/Export** : Gestion des fichiers Excel

### Exemples d'Utilisation

#### Créer un Client
```
1. Gestion des clients
1. Créer un client
Nom: Jean Dupont
Email: jean.dupont@email.com
Téléphone: 0123456789
```

#### Émettre une Carte
```
2. Gestion des cartes
1. Émettre une carte de débit
ID Client: 1
Plafond journalier: 1000
```

#### Effectuer une Opération
```
3. Opérations sur cartes
1. Effectuer un achat
Numéro de carte: 4000123456789012
Montant: 150.50
Lieu: Paris Centre
```

## Modèle de Données

### Entités Principales

#### Client (Record)
- ID, nom, email, téléphone
- Validation automatique des données

#### Carte (Sealed Class)
- **CarteDebit** : plafond journalier
- **CarteCredit** : plafond mensuel, taux d'intérêt
- **CartePrepayee** : solde disponible

#### OperationCarte (Record)
- ID, date, montant, type, lieu, ID carte
- Types : ACHAT, RETRAIT, PAIEMENTENLIGNE

#### AlerteFraude (Record)
- ID, description, niveau, date, ID carte
- Niveaux : INFO, AVERTISSEMENT, CRITIQUE

## Règles de Détection de Fraude

### Critères d'Analyse
1. **Montants suspects** : Transactions inhabituellement élevées
2. **Changements de lieu rapides** : Opérations dans des lieux éloignés en peu de temps
3. **Dépassement de plafonds** : Tentatives au-delà des limites autorisées
4. **Patterns temporels** : Opérations en dehors des heures normales
5. **Fréquence élevée** : Trop d'opérations en peu de temps

### Actions Automatiques
- **INFO** : Enregistrement pour suivi
- **AVERTISSEMENT** : Notification aux gestionnaires
- **CRITIQUE** : Blocage automatique de la carte

## Base de Données

### Tables Principales
- `client` : Informations clients
- `carte` : Données des cartes avec types spécifiques
- `operation_carte` : Historique des transactions
- `alerte_fraude` : Alertes de sécurité

### Vues et Procédures
- Vues pour statistiques et rapports
- Procédures stockées pour détection automatique
- Index optimisés pour les performances

## Développement

### Patterns Utilisés
- **DAO Pattern** : Séparation données/logique métier
- **Service Layer** : Encapsulation logique applicative
- **Factory Pattern** : Création des différents types de cartes
- **Strategy Pattern** : Algorithmes de détection de fraude

### Bonnes Pratiques
- Gestion des exceptions centralisée
- Validation des données d'entrée
- Transactions atomiques
- Logging des opérations sensibles

## Tests

Les classes de test couvrent :
- Validation des entités
- Logique métier des services
- Intégration base de données
- Scénarios de fraude

## Contribution

1. Fork le projet
2. Créer une branche feature
3. Commiter les changements
4. Pousser vers la branche
5. Ouvrir une Pull Request

## Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## Auteur

Développé dans le cadre du projet de gestion des cartes bancaires avec détection de fraude.

## Support

Pour toute question ou problème :
- Créer une issue sur GitHub
- Consulter la documentation technique
- Vérifier les logs d'erreur dans la console
>>>>>>> 48afb18 (Initial commit)
