
# CONTACTS – Gestion d'un agenda de contacts

## Présentation du projet

CONTACTS est une application web permettant de gérer un carnet d'adresses personnel ou professionnel.

Elle permet à un utilisateur de centraliser les informations de ses contacts, de les organiser par catégories et de retrouver facilement une personne grâce à un moteur de recherche.

## Objectifs

- Centraliser les coordonnées des contacts.
- Faciliter la gestion des informations personnelles et professionnelles.
- Organiser les contacts par catégories.
- Proposer une recherche rapide et efficace.
- Offrir une interface intuitive et ergonomique.

## Fonctionnalités principales

- Ajouter un contact.
- Consulter la liste des contacts.
- Modifier les informations d'un contact.
- Supprimer un contact.
- Rechercher un contact par nom, prénom ou email.
- Créer et gérer des catégories.
- Associer une ou plusieurs catégories à un contact.
- Filtrer les contacts par catégorie.

## Informations d'un contact

Un contact peut contenir les informations suivantes :

- Nom
- Prénom
- Adresse email
- Téléphone
- Adresse postale
- Entreprise
- Notes
- Catégories associées

## Environnement technique

- Langage : Java 17
- Framework : Spring Boot
- Architecture web : Spring MVC
- Moteur de templates : Thymeleaf
- Frontend : HTML / CSS Bootstrap
- Base de données : MariaDB 11.7.1
- Persistance : Spring Data JPA / Hibernate
- Gestion de versions : Git / GitHub

## Architecture

L'application reposera sur une architecture séparant les responsabilités :

- **Entity** : représentation des données.
- **DAO** : accès aux données.
- **Business** : logique métier.
- **Web (Controller)** : réception des requêtes HTTP, gestion des traitements et navigation.
- **View (Thymeleaf)** : affichage des pages HTML et interaction avec l'utilisateur.

La base de données MariaDB assurera la persistance des informations.
Bootstrap sera utilisé pour la mise en forme et l'ergonomie de l'interface.

## Documentation

La documentation détaillée du projet sera disponible dans le dossier `conception/`.

Elle comprendra notamment :

- L'expression des besoins.
- Les spécifications fonctionnelles et techniques.
- Les diagrammes UML.
- Les maquettes de l'application.
- Les choix de conception.

## Évolutions possibles

Une fonctionnalité de messagerie pourra être envisagée en complément :

- Envoyer un message à un contact.
- Consulter les messages reçus.
- Visualiser l'historique des échanges.

Cette fonctionnalité sera étudiée en fonction du temps disponible.
