# Projet Event Sourcing CQRS avec Axon Framework

**Auteur :** Youssouf Tangara

## Description

Ce projet implémente un système de gestion de comptes bancaires utilisant les patterns CQRS (Command Query Responsibility Segregation) et Event Sourcing avec Axon Framework. Il démontre comment gérer les commandes pour les opérations de compte (créer, créditer, débiter, mettre à jour le statut) et maintenir un magasin d'événements pour l'audit et la reconstruction d'état.

## Prérequis

- Java 21 ou supérieur
- Maven 3.6 ou supérieur
- Docker et Docker Compose

## Installation

1. Cloner le dépôt :
   ```
   git clone <repository-url>
   cd events-sourcing-csrs-axon
   ```

2. Démarrer la base de données PostgreSQL et PgAdmin en utilisant Docker Compose :
   ```
   docker-compose up -d
   ```

3. Construire le projet :
   ```
   mvn clean install
   ```

4. Lancer l'application :
   ```
   mvn spring-boot:run
   ```

## Utilisation

- L'application démarrera sur `http://localhost:8066`
- Accéder à Swagger UI pour la documentation et les tests API : `http://localhost:8066/swagger-ui/index.html`
- Accéder à PgAdmin pour voir la base de données : `http://localhost:8088`
  - Email : youssouf@gmail.com
  - Mot de passe : azer

### Points de terminaison API

- `POST /commands/accounts/add` - Créer un nouveau compte
- `POST /commands/accounts/credit` - Créditer un compte
- `POST /commands/accounts/debit` - Débiter un compte
- `PUT /commands/accounts/updateStatus` - Mettre à jour le statut du compte
- `GET /commands/accounts/events/{accountId}` - Obtenir les événements pour un compte

## Explication du projet et rapport

Cette section fournit une explication détaillée du système implémenté, de son architecture et de ses fonctionnalités clés, ainsi que des captures d'écran correspondantes démontrant la fonctionnalité.

### Aperçu de l'architecture

Le système suit les principes CQRS et Event Sourcing :

- **Côté Commande** : Gère les opérations d'écriture (commandes) qui changent l'état du système. Les commandes sont validées et appliquées aux agrégats, générant des événements.
- **Côté Requête** : Gère les opérations de lecture, fournissant des vues des données via des projections.
- **Magasin d'événements** : Persiste tous les événements, permettant l'event sourcing et l'audit.

Composants clés :
- `AccountAggregate` : L'agrégat racine qui gère les commandes et applique les événements.
- `AccountCommandController` : Contrôleur REST pour les opérations de commande.
- Événements : `AccountCreatedEvent`, `AccountActivatedEvent`, `AccountCreditedEvent`, `AccountDebitedEvent`, `AccountStatusUpdatedEvent`.
- Entités de requête : `Account` et `AccountOperation` pour les modèles de lecture.

### Configuration de la base de données

Le projet utilise PostgreSQL pour le stockage des données de production. Docker Compose est utilisé pour exécuter PostgreSQL et PgAdmin pour la gestion de la base de données.

![PostgreSQL en cours d'exécution sur Docker](captures/3-PostgrerunOndocker.png)

![Connexion PostgreSQL dans IntelliJ avec données](captures/3-1-PostgresconnexionOnintelijwithdata.png)

### Test API avec Swagger

Swagger UI fournit une interface interactive pour tester les points de terminaison API.

![Swagger UI montrant le point de terminaison d'ajout de compte](captures/1-swaggerAccountAdd.png)

### Démonstration d'Event Sourcing

Les événements sont stockés et peuvent être récupérés à des fins d'audit.

![Tous les événements de l'ID d'agrégat dans Swagger UI](captures/4-AllEventsOfaggregateId-swagger-ui.png)

![Vue des événements de compte dans la console H2](captures/2-AccountEventsviewH2-cons.png)

### Test des opérations de compte

Les captures d'écran suivantes démontrent le test de diverses opérations de compte via Swagger UI.

![Test des événements créés, activés et crédités](captures/5-EventCreatedActivatedCreditedTestSwagger-ui.png)

![Toutes les vues d'événements dans l'interface PgAdmin](captures/6-AllEventviewsOnPgAdminInterface.png)

![Événement crédité ajoutant au solde existant](captures/7-CreditedEventAddsToexistents.png)

![Événements de statut mis à jour testés](captures/8-StatusUpdatedEventsTested.png)

### Gestion des erreurs

Le système inclut une validation appropriée et une gestion des erreurs pour les règles métier.

![Exception de statut suspendu](captures/9-StatusSuspendedExeption.png)

### Fonctionnalités clés implémentées

1. **Création de compte** : Crée un nouveau compte avec solde initial, définit le statut sur CREATED, puis l'active immédiatement.
2. **Crédit de compte** : Ajoute des fonds à un compte activé.
3. **Débit de compte** : Soustrait des fonds d'un compte activé, en s'assurant d'un solde suffisant.
4. **Mises à jour de statut** : Change le statut du compte (par exemple, à SUSPENDED), avec validation pour empêcher les transitions invalides.
5. **Magasin d'événements** : Toutes les opérations sont enregistrées comme événements, permettant une piste d'audit complète et une reconstruction d'état.
6. **Séparation CQRS** : Les commandes et les requêtes sont gérées séparément pour une meilleure scalabilité et performance.

Cette implémentation montre la puissance de l'Event Sourcing et du CQRS dans la construction de systèmes robustes, audibles et scalables.