-- ------------------------------------------------------------
--  SENKALPE — Schéma SQL complet
-- ------------------------------------------------------------

CREATE DATABASE IF NOT EXISTS mobile_money_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE mobile_money_db;


--  TABLE : ADMINISTRATEUR

CREATE TABLE ADMINISTRATEUR (
    login VARCHAR(50)  PRIMARY KEY,
    mdp   VARCHAR(50)  NOT NULL
);

-- Compte admin par défaut 
INSERT INTO ADMINISTRATEUR (login, mdp) VALUES ('admin', '12345');


--  TABLE : CLIENT

CREATE TABLE CLIENT (
    id           INT          AUTO_INCREMENT PRIMARY KEY,
    nom          VARCHAR(100) NOT NULL,
    prenom       VARCHAR(100) NOT NULL,
    telephone    VARCHAR(12)  NOT NULL UNIQUE, 
    adresse      VARCHAR(200),
    mot_de_passe VARCHAR(50)  NOT NULL
);


--  TABLE : MARCHAND

CREATE TABLE MARCHAND (
    id           INT          AUTO_INCREMENT PRIMARY KEY,
    nom          VARCHAR(100) NOT NULL UNIQUE,
    telephone    VARCHAR(12)  NOT NULL UNIQUE,
    adresse      VARCHAR(200),
    mot_de_passe VARCHAR(50)  NOT NULL
);


--  TABLE : COMPTE
--  Un compte appartient soit à un CLIENT soit à un MARCHAND

CREATE TABLE COMPTE (
    id             INT         AUTO_INCREMENT PRIMARY KEY,
    numero_compte  VARCHAR(50) NOT NULL UNIQUE,
    solde          DOUBLE      NOT NULL DEFAULT 0,
    client_id      INT         DEFAULT NULL,
    marchand_id    INT         DEFAULT NULL,

    FOREIGN KEY (client_id)   REFERENCES CLIENT(id)   ON DELETE CASCADE,
    FOREIGN KEY (marchand_id) REFERENCES MARCHAND(id) ON DELETE CASCADE,

    -- Un compte appartient à l'un ou l'autre, jamais aux deux
    CONSTRAINT chk_compte_proprietaire
        CHECK (
            (client_id IS NOT NULL AND marchand_id IS NULL)
            OR
            (client_id IS NULL AND marchand_id IS NOT NULL)
        )
);


--  TABLE : OPERATION
--  Types possibles : DEPOT | RETRAIT | TRANSFERT | PAIEMENT | PAIEMENT_RECU
--  frais : prélevés sur l'expéditeur (transfert client-client) ou déduits du marchand (paiement marchand)

CREATE TABLE OPERATION (
    id                  INT          AUTO_INCREMENT PRIMARY KEY,
    type_operation      VARCHAR(20)  NOT NULL,
    montant             DOUBLE       NOT NULL,
    frais               DOUBLE       NOT NULL DEFAULT 0,
    date_operation      DATETIME     NOT NULL DEFAULT NOW(),
    compte_source       VARCHAR(50)  NOT NULL,
    compte_destination  VARCHAR(50)  NOT NULL DEFAULT '-',
    marchand            VARCHAR(100) NOT NULL DEFAULT '-'
);
