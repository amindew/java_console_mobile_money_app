# SENKALPE
### Système de Gestion de Portefeuille Mobile — Java Console App

---

## Description du projet

**Senkalpe** est une application console Java simulant un système de paiement mobile inspiré des solutions de mobile money utilisées en Afrique de l'Ouest (Wave, Orange Money, etc.).

Le système permet à trois types d'acteurs de réaliser des opérations financières sécurisées via une interface en ligne de commande :

| **Administrateur** | Gestion des clients, marchands, comptes et statistiques globales |
| **Client** | Dépôt, retrait, transfert entre clients, paiement chez un marchand |
| **Marchand** | Consultation du solde, historique des paiements reçus, retrait |

### Fonctionnalités clés

- Inscription et connexion sécurisée (Client et Marchand)
- Création automatique d'un compte à l'inscription
- Transfert d'argent entre clients avec confirmation et récapitulatif avant validation
- Paiement marchand avec affichage des frais avant confirmation
- Historique détaillé des opérations pour chaque compte
- Tableau de bord administrateur avec statistiques complètes
- Validation du numéro de téléphone sénégalais (70, 75, 76, 77, 78)

### Règles métier

- Frais de transfert : **1% du montant, minimum 5 FCFA** — déduits du compte source
- Frais de paiement marchand : **1% du montant, minimum 5 FCFA** — déduits du montant reçu par le marchand
- Montant minimum de dépôt : 5 FCFA
- Montant minimum de retrait : 500 FCFA (client et marchand)
- Le client paie le montant exact ; le marchand reçoit `montant - frais`
- Chaque paiement génère 2 opérations : `PAIEMENT` (côté client) et `PAIEMENT_RECU` (côté marchand)

---

## Instructions d'installation

### Prérequis

| Composant | Version recommandée |
| Java (JDK) | 17 ou supérieur |
| MySQL | 8.0 ou supérieur |
| IDE | IntelliJ IDEA / Eclipse / VS Code |
| Connecteur MySQL | mysql-connector-j-9.6.0.jar(exemple celui qu'on a ici) Télécharger MySQL Connector/J sur :
https://dev.mysql.com/downloads/connector/j/
Renommer le fichier téléchargé en : mysql-connector-j.jar |

### 1. Configuration de la base de données

Démarrer le serveur MySQL, puis exécuter le script SQL fourni :

```bash
mysql -u root -p < shema.sql
```

### 2. Fichier de configuration `db.properties`

Ouvrir le fichier db.properties.exemple et suivre les instructions qui y sont puis `modifier le nom en db.properties` **à la racine du projet** :


### 3. Structure du projet

```
src/
├── ui/
│   ├── Main.java
│   ├── MenuClient.java
│   ├── MenuMarchand.java
│   └── MenuAdmin.java
├── model/
│   ├── Client.java
│   ├── Marchand.java
│   ├── Compte.java
│   └── Operation.java
├── service/
│   ├── ClientService.java
│   ├── MarchandService.java
│   ├── CompteService.java
│   └── OperationService.java
├── dao/
│   ├── ClientDAO.java
│   ├── MarchandDAO.java
│   ├── CompteDAO.java
│   ├── OperationDAO.java
│   └── AdminDAO.java
├── database/
│   └── DatabaseConnection.java
└── util/
    └── Utils.java
db.properties
shema.sql
README.md
mysql-connector-j.jar
```

### 4. Compilation et exécution

**Avec un IDE (IntelliJ / Eclipse) :**

1. Importer le projet comme projet Java
2. Ajouter `mysql-connector-j.jar` dans les dépendances (Build Path / Libraries)
3. Vérifier que `db.properties` est à la racine du projet
4. Lancer `Main.java`

**En ligne de commande :**

```bash
# Linux / Mac
javac -cp .:mysql-connector-j.jar src/**/*.java -d out/
java -cp out:mysql-connector-j.jar:. ui.Main

# Windows
javac -cp .;mysql-connector-j.jar src/**/*.java -d out/
java -cp out;mysql-connector-j.jar;. ui.Main
```

---

## Exemples d'utilisation

### Connexion administrateur

```
Login : admin
Mot de passe : 12345
=> Connexion admin réussie !
```

### Inscription d'un client

```
Nom : Ngom
Prenom : Marie
Téléphone (ex: 771234567) : 776505064
Adresse : Dakar, Ngor
Mot de passe : 0000
=> Inscription réussie ! Vous disposez maintenant d'un compte.
```

### Transfert entre clients

```
Numéro de téléphone du destinataire : 782345678
Destinataire : Fatou Sene

Montant : 1000

--- Recapitulatif du transfert ---
  Destinataire      : Fatou Sene
  Montant envoye    : 1000.0 FCFA
  Frais (1%, min 5) : 10.0 FCFA
  Total debite      : 1010.0 FCFA
  Montant recu      : 1000.0 FCFA

Confirmer ? (O/N) : O
=> Transfert de 1000.0 FCFA vers Fatou reussi !
```

### Paiement chez un marchand

```
--- Marchands disponibles ---
  * MagaScent (Fann, Dakar)

Nom du marchand : MagaScent
Montant : 5000

--- Recapitulatif du paiement ---
  Marchand          : MagaScent (Fann, Dakar)
  Montant payé      : 5000.0 FCFA
  Frais (1%, min 5) : 50.0 FCFA
  Total débité      : 5000.0 FCFA
  Reçu par marchand : 4950.0 FCFA

Confirmer ? (O/N) : O
=> Paiement de 5000.0 FCFA a MagaScent réussi !
```

### Historique du marchand

```
--- Mes operations ---
[2026-04-10 01:19:18] PAIEMENT_RECU | De: MM1775776829652 | Envoye: 5000.0 FCFA | Frais: 50.0 FCFA | Recu: 4950.0 FCFA 
[2026-04-09 23:45:30] RETRAIT | 2000.0 FCFA | Compte: MM77732838
```

---

## Types d'opérations

| Type | Description |
| `DEPOT` | Crédit du compte client (sans frais) |
| `RETRAIT` | Débit du compte (min. 500 FCFA) |
| `TRANSFERT` | Envoi d'argent entre deux clients (frais à la charge de l'envoyeur) |
| `PAIEMENT` | Paiement d'un client vers un marchand (enregistré côté client) |
| `PAIEMENT_RECU` | Réception d'un paiement par le marchand (montant net, frais déduits chez le marchand) |

---

## Notes techniques

- Architecture en couche : séparation claire entre UI, Service et DAO
- Connexion à la base via `DatabaseConnection.java` (chargement depuis `db.properties`)
- Numéros de compte générés automatiquement (`MM` + timestamp pour clients, `MM` + téléphone pour marchands)
- Recherche des marchands insensible à la casse (`LOWER(TRIM(nom))`)
- Normalisation des numéros de téléphone (suppression des espaces)
- Les frais sont calculés et affichés avant confirmation pour transfert et paiement
- Compte admin par défaut : login `admin` / mot de passe `12345`
