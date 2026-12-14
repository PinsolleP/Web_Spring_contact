# 02 – Spécifications fonctionnelles

## 1. Gestion des contacts

### 1.1 – Ajouter un contact

L'utilisateur peut ajouter un nouveau contact à l'aide d'un formulaire.

Les informations disponibles sont :
- Nom (obligatoire)
- Prénom (obligatoire)
- Adresse email (obligatoire et unique)
- Téléphone (obligatoire)
- Adresse postale (facultative)
- Entreprise (facultative)
- Notes (facultatives)
- Catégories (facultatives)

Le formulaire devra contrôler les informations saisies avant leur enregistrement.

### 1.2 – Consulter les contacts

L'utilisateur peut consulter la liste des contacts enregistrés.

Chaque contact sera présenté avec ses principales informations :
- Nom et prénom
- Adresse email
- Téléphone
- Catégories associées

Une action permettra d'accéder aux informations détaillées d'un contact.

### 1.3 – Modifier un contact

L'utilisateur peut modifier les informations d'un contact existant.

Le formulaire sera prérempli avec les données actuelles du contact.

Les modifications seront enregistrées après validation.

L'adresse email devra rester unique. Un contact pourra conserver sa propre adresse email sans être considéré comme un doublon.

### 1.4 – Supprimer un contact

L'utilisateur peut supprimer un contact existant.

Une confirmation sera demandée avant la suppression afin d'éviter les erreurs de manipulation.

La suppression entraînera également la suppression de ses associations avec les catégories.

## 2. Gestion des catégories

### 2.5 – Ajouter une catégorie

L'utilisateur peut créer une catégorie afin de classer ses contacts.

Exemples :
- Personnel
- Professionnel
- Famille
- Amis

### 2.6 – Modifier une catégorie

L'utilisateur peut modifier le nom d'une catégorie existante.

### 2.7 – Supprimer une catégorie

L'utilisateur peut supprimer une catégorie existante uniquement si aucun contact ne lui est associé.

Si des contacts utilisent cette catégorie, l'application devra refuser la suppression et afficher un message explicatif.

### 2.8 – Associer des catégories

Un contact pourra être associé à une ou plusieurs catégories.

L'utilisateur pourra modifier les catégories associées lors de la création ou de la modification d'un contact.

## 3. Recherche et filtrage

### 3.9 – Rechercher un contact

L'utilisateur pourra effectuer une recherche à partir :
- Du nom.
- Du prénom.
- De l'adresse email.

La recherche devra être insensible à la casse.

### 3.10 – Filtrer par catégorie

L'utilisateur pourra sélectionner une catégorie afin d'afficher uniquement les contacts qui lui sont associés.

Il devra également pouvoir revenir à l'affichage de tous les contacts.

## 4. Gestion des erreurs

L'application devra prévoir les situations suivantes :

- Formulaire incomplet.
- Adresse email invalide.
- Adresse email déjà utilisée.
- Contact inexistant.
- Catégorie inexistante.
- Tentative de suppression d'une catégorie encore utilisée.

Les erreurs devront être présentées clairement à l'utilisateur.

## 5. Ergonomie et navigation

L'interface devra proposer :

- Une page d'accueil affichant les contacts.
- Une barre de navigation.
- Un accès à la gestion des catégories.
- Un formulaire d'ajout et de modification.
- Un moteur de recherche accessible depuis la liste des contacts.
- Des messages de confirmation et d'erreur.

Bootstrap sera utilisé pour garantir une présentation cohérente et responsive.
