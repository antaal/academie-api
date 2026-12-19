-- =====================================================================
-- academie.sql
-- Script SQL rejouable : schema + donnees de demonstration
-- Projet Final - Developpement Web Full-Stack (Spring Boot / PostgreSQL)
--
-- Utilisation :
--   psql -U postgres -d academie -f academie.sql
--
-- Ce script peut etre execute plusieurs fois de suite sans erreur :
-- il supprime et recree les tables a chaque execution.
-- =====================================================================

BEGIN;

-- ---------------------------------------------------------------------
-- 1. Suppression des tables existantes (ordre inverse des dependances)
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS inscriptions CASCADE;
DROP TABLE IF EXISTS etudiants CASCADE;
DROP TABLE IF EXISTS cours CASCADE;
DROP TABLE IF EXISTS filieres CASCADE;
DROP TABLE IF EXISTS utilisateurs CASCADE;

-- ---------------------------------------------------------------------
-- 2. Creation du schema
-- ---------------------------------------------------------------------

CREATE TABLE filieres (
    id      BIGSERIAL PRIMARY KEY,
    code    VARCHAR(20)  NOT NULL UNIQUE,
    libelle VARCHAR(150) NOT NULL
);

CREATE TABLE cours (
    id       BIGSERIAL PRIMARY KEY,
    code     VARCHAR(20)  NOT NULL UNIQUE,
    intitule VARCHAR(150) NOT NULL,
    credits  INTEGER      NOT NULL
);

CREATE TABLE etudiants (
    id             BIGSERIAL PRIMARY KEY,
    matricule      VARCHAR(20)  NOT NULL UNIQUE,
    nom            VARCHAR(100) NOT NULL,
    prenom         VARCHAR(100) NOT NULL,
    email          VARCHAR(150) NOT NULL UNIQUE,
    date_naissance DATE,
    filiere_id     BIGINT       NOT NULL REFERENCES filieres(id)
);

CREATE TABLE inscriptions (
    id                   BIGSERIAL PRIMARY KEY,
    etudiant_id          BIGINT      NOT NULL REFERENCES etudiants(id),
    cours_id             BIGINT      NOT NULL REFERENCES cours(id),
    annee_universitaire  VARCHAR(9)  NOT NULL,
    note                 NUMERIC(4,2),
    CONSTRAINT uk_inscription UNIQUE (etudiant_id, cours_id, annee_universitaire)
);

CREATE TABLE utilisateurs (
    id           BIGSERIAL PRIMARY KEY,
    username     VARCHAR(50)  NOT NULL UNIQUE,
    mot_de_passe VARCHAR(100) NOT NULL,
    role         VARCHAR(20)  NOT NULL,
    actif        BOOLEAN      NOT NULL DEFAULT TRUE
);

-- ---------------------------------------------------------------------
-- 3. Donnees de demonstration
-- ---------------------------------------------------------------------

-- 2 filieres
INSERT INTO filieres (code, libelle) VALUES
    ('GL',    'Genie Logiciel'),
    ('MIAGE', 'Management Informatique Applique a la Gestion des Entreprises');

-- 6 cours (3 par filiere)
INSERT INTO cours (code, intitule, credits) VALUES
    ('GL101',  'Algorithmique et Structures de Donnees',      5),
    ('GL102',  'Developpement Web Full-Stack',                6),
    ('GL201',  'Genie Logiciel et Architecture Applicative',  5),
    ('MIA101', 'Systemes d''Information de Gestion',          5),
    ('MIA102', 'Gestion de Projet Informatique',              4),
    ('MIA201', 'Business Intelligence et Data Visualisation', 5);

-- 12 etudiants (6 en GL, 6 en MIAGE)
-- Le matricule GL-2026-001 correspond au compte de demonstration etudiant.
INSERT INTO etudiants (matricule, nom, prenom, email, date_naissance, filiere_id) VALUES
    ('GL-2026-001', 'Diallo',  'Moussa',   'moussa.diallo@supdeco.sn',   '2002-03-14', (SELECT id FROM filieres WHERE code = 'GL')),
    ('GL-2026-002', 'Ndoye',   'Fatou',    'fatou.ndoye@supdeco.sn',     '2001-11-02', (SELECT id FROM filieres WHERE code = 'GL')),
    ('GL-2026-003', 'Sarr',    'Ibrahima', 'ibrahima.sarr@supdeco.sn',   '2002-07-21', (SELECT id FROM filieres WHERE code = 'GL')),
    ('GL-2026-004', 'Diop',    'Awa',      'awa.diop@supdeco.sn',        '2001-05-09', (SELECT id FROM filieres WHERE code = 'GL')),
    ('GL-2026-005', 'Fall',    'Cheikh',   'cheikh.fall@supdeco.sn',     '2002-01-30', (SELECT id FROM filieres WHERE code = 'GL')),
    ('GL-2026-006', 'Ba',      'Mariama',  'mariama.ba@supdeco.sn',      '2001-09-17', (SELECT id FROM filieres WHERE code = 'GL')),
    ('MIA-2026-001','Gueye',   'Anta',     'anta.gueye@supdeco.sn',      '2001-12-05', (SELECT id FROM filieres WHERE code = 'MIAGE')),
    ('MIA-2026-002','Sy',      'Omar',     'omar.sy@supdeco.sn',         '2002-02-18', (SELECT id FROM filieres WHERE code = 'MIAGE')),
    ('MIA-2026-003','Diagne',  'Khady',    'khady.diagne@supdeco.sn',    '2001-10-23', (SELECT id FROM filieres WHERE code = 'MIAGE')),
    ('MIA-2026-004','Thiam',   'Modou',    'modou.thiam@supdeco.sn',     '2002-04-11', (SELECT id FROM filieres WHERE code = 'MIAGE')),
    ('MIA-2026-005','Faye',    'Aissatou', 'aissatou.faye@supdeco.sn',   '2001-08-06', (SELECT id FROM filieres WHERE code = 'MIAGE')),
    ('MIA-2026-006','Kane',    'Lamine',   'lamine.kane@supdeco.sn',     '2002-06-28', (SELECT id FROM filieres WHERE code = 'MIAGE'));

-- 20 inscriptions (annee universitaire 2026-2027), avec notes
INSERT INTO inscriptions (etudiant_id, cours_id, annee_universitaire, note) VALUES
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-001'), (SELECT id FROM cours WHERE code = 'GL101'),  '2026-2027', 14.50),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-001'), (SELECT id FROM cours WHERE code = 'GL102'),  '2026-2027', 16.00),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-002'), (SELECT id FROM cours WHERE code = 'GL101'),  '2026-2027', 12.75),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-002'), (SELECT id FROM cours WHERE code = 'GL201'),  '2026-2027', 13.25),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-003'), (SELECT id FROM cours WHERE code = 'GL102'),  '2026-2027', 15.00),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-003'), (SELECT id FROM cours WHERE code = 'GL201'),  '2026-2027', 11.50),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-004'), (SELECT id FROM cours WHERE code = 'GL101'),  '2026-2027', 17.25),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-004'), (SELECT id FROM cours WHERE code = 'GL102'),  '2026-2027', 10.00),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-005'), (SELECT id FROM cours WHERE code = 'GL201'),  '2026-2027', 13.75),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-005'), (SELECT id FROM cours WHERE code = 'GL101'),  '2026-2027', 09.50),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-006'), (SELECT id FROM cours WHERE code = 'GL102'),  '2026-2027', 14.00),
    ((SELECT id FROM etudiants WHERE matricule = 'GL-2026-006'), (SELECT id FROM cours WHERE code = 'GL201'),  '2026-2027', 15.50),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-001'),(SELECT id FROM cours WHERE code = 'MIA101'), '2026-2027', 16.25),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-001'),(SELECT id FROM cours WHERE code = 'MIA102'), '2026-2027', 12.00),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-002'),(SELECT id FROM cours WHERE code = 'MIA101'), '2026-2027', 11.00),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-002'),(SELECT id FROM cours WHERE code = 'MIA201'), '2026-2027', 14.75),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-003'),(SELECT id FROM cours WHERE code = 'MIA102'), '2026-2027', 13.50),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-004'),(SELECT id FROM cours WHERE code = 'MIA201'), '2026-2027', 15.25),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-005'),(SELECT id FROM cours WHERE code = 'MIA101'), '2026-2027', 10.50),
    ((SELECT id FROM etudiants WHERE matricule = 'MIA-2026-006'),(SELECT id FROM cours WHERE code = 'MIA102'), '2026-2027', 17.00);

-- 3 comptes utilisateurs (mots de passe hashes en BCrypt)
-- admin          / Admin#2026
-- prof.ndiaye    / Prof#2026
-- GL-2026-001    / Etu#2026
INSERT INTO utilisateurs (username, mot_de_passe, role, actif) VALUES
    ('admin',       '$2a$10$ArEkEgR.IFJRI4NRhOkdQ.LrEWGDOUoQx5x4jZIez.OpEDFfkaqZe', 'ADMIN',      TRUE),
    ('prof.ndiaye', '$2a$10$XJW66QjJ.LV1wXJGqot2xOJhJlsmCqtYZj2yktcMXLGWIT2TrGvtO', 'ENSEIGNANT', TRUE),
    ('GL-2026-001', '$2a$10$63qWZSFoO55aEYwRvBQkB.pze4DIUdYNx2uLlNmz9hJoJJHJgRC6C', 'ETUDIANT',   TRUE);

COMMIT;
