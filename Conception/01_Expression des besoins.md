# 01 – Expression des besoins

## 1. Objectifs du projet

Les principaux objectifs sont :

- Centraliser les coordonnées des contacts.
- Faciliter l'ajout, la consultation, la modification et la suppression des contacts.
- Organiser les contacts par catégories.
- Retrouver rapidement un contact grâce à un moteur de recherche.
- Proposer une interface ergonomique et responsive.

## 2. Utilisateurs concernés

La première version de l'application sera mono-utilisateur.

Aucune authentification ne sera nécessaire pour accéder à l'application.

L'ensemble des contacts sera accessible depuis une interface unique.

Une évolution vers une gestion multi-utilisateurs pourra être envisagée ultérieurement.

## 3. Besoins fonctionnels

L'application devra proposer les fonctionnalités suivantes :

### 3.1 Gestion des contacts

- Ajouter un nouveau contact.
- Consulter la liste des contacts.
- Afficher les informations détaillées d'un contact.
- Modifier les informations d'un contact.
- Supprimer un contact.

### 3.2 Gestion des catégories

- Ajouter une catégorie.
- Modifier une catégorie.
- Supprimer une catégorie.
- Associer une ou plusieurs catégories à un contact.
- Filtrer les contacts selon une catégorie.

### 3.3 Recherche

L'utilisateur pourra rechercher un contact à partir de différents critères :

- Nom.
- Prénom.
- Numéro de téléphone

## 4. Informations d'un contact

Un contact sera caractérisé par les informations suivantes :

| Champ | Description |
|---|---|
| id | Identifiant unique |
| lastname | Nom |
| firstname | Prénom |
| email | Adresse électronique |
| phone | Numéro de téléphone |
| address | Adresse postale |
| company | Entreprise |
| notes | Informations complémentaires |
| categories | Catégories associées |

## 5. Besoins non fonctionnels

### Ergonomie
L'interface devra être claire, intuitive et responsive. Bootstrap sera utilisé pour faciliter la mise en page et l'utilisation des composants graphiques.

### Fiabilité
Les données saisies devront être contrôlées afin d'éviter les informations incorrectes.

### Performance
L'affichage des contacts et les recherches devront être suffisamment rapides pour garantir une utilisation fluide.

### Maintenabilité
L'application devra respecter une architecture en couches afin de séparer les responsabilités et faciliter les évolutions.

## 6. Fonctionnalités complémentaires (bonus)
Une fonctionnalité de messagerie pourra être envisagée si le temps disponible le permet.

Elle pourra permettre :

- D'envoyer un message à un contact.
- De consulter les messages reçus.
- De conserver un historique des échanges.

La gestion d'un véritable serveur de messagerie est exclue du périmètre.

## 7. Évolutions possibles

Plusieurs évolutions pourront être envisagées après la première version :

- Gestion de plusieurs utilisateurs.
- Authentification et gestion des comptes.
- Gestion avancée des échanges avec les contacts.