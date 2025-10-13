CREATE TABLE Departement (
    idDepartement INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) unique
);

CREATE TABLE Agent (
    idAgent INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    email VARCHAR(150),
    motDePasse VARCHAR(150),
    typeAgent ENUM('OUVRIER', 'RESPONSABLE_DEPARTEMENT', 'DIRECTEUR', 'STAGIAIRE'),
    idDepartement INT,
    FOREIGN KEY (idDepartement) REFERENCES Departement(idDepartement)
);

CREATE TABLE Paiement (
    idPaiement INT AUTO_INCREMENT PRIMARY KEY,
    typePaiement ENUM('SALAIRE', 'PRIME', 'BONUS', 'INDEMNITE'),
    montant DOUBLE,
    datePaiement DATE,
    motif VARCHAR(255),
    idAgent INT NOT NULL ,
    conditionValidee BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (idAgent) REFERENCES Agent(idAgent)
);

-- Insert 5 Departments
INSERT INTO Departement (nom) VALUES
                                  ('Ressources Humaines'),
                                  ('Informatique'),
                                  ('Comptabilité'),
                                  ('Marketing'),
                                  ('Production');

-- Insert 1 Director (only one in the entire company)
INSERT INTO Agent (nom, prenom, email, motDePasse, typeAgent, idDepartement) VALUES
    ('foullane', 'Ahmed', 'ahmedfoullane@gmial.ma', 'ahmed123', 'DIRECTEUR', NULL);

-- Insert 5 Responsible agents (each in a different department)
INSERT INTO Agent (nom, prenom, email, motDePasse, typeAgent, idDepartement) VALUES
                                                                                 ('El Amrani', 'Fatima', 'fatima.elamrani@company.ma', 'resp123', 'RESPONSABLE_DEPARTEMENT', 1),
                                                                                 ('Tazi', 'Mehdi', 'mehdi.tazi@company.ma', 'resp123', 'RESPONSABLE_DEPARTEMENT', 2),
                                                                                 ('Alaoui', 'Sara', 'sara.alaoui@company.ma', 'resp123', 'RESPONSABLE_DEPARTEMENT', 3),
                                                                                 ('Benjelloun', 'Karim', 'karim.benjelloun@company.ma', 'resp123', 'RESPONSABLE_DEPARTEMENT', 4),
                                                                                 ('Cherkaoui', 'Nadia', 'nadia.cherkaoui@company.ma', 'resp123', 'RESPONSABLE_DEPARTEMENT', 5);

-- Insert 5 Regular Workers (distributed across departments)
INSERT INTO Agent (nom, prenom, email, motDePasse, typeAgent, idDepartement) VALUES
                                                                                 ('Hamdaoui', 'Salma', 'salma.hamdaoui@company.ma', 'ouv123', 'OUVRIER', 1),
                                                                                 ('Boukhris', 'Hassan', 'hassan.boukhris@company.ma', 'ouv123', 'OUVRIER', 2),
                                                                                 ('Ziani', 'Leila', 'leila.ziani@company.ma', 'ouv123', 'OUVRIER', 3),
                                                                                 ('Kettani', 'Amine', 'amine.kettani@company.ma', 'ouv123', 'OUVRIER', 4),
                                                                                 ('Sqalli', 'Meriem', 'meriem.sqalli@company.ma', 'ouv123', 'OUVRIER', 5);

-- Insert 5 Interns (distributed across departments)
INSERT INTO Agent (nom, prenom, email, motDePasse, typeAgent, idDepartement) VALUES
                                                                                 ('Elhaddad', 'Yasmine', 'yasmine.elhaddad@company.ma', 'stag123', 'STAGIAIRE', 1),
                                                                                 ('Fennane', 'Adil', 'adil.fennane@company.ma', 'stag123', 'STAGIAIRE', 2),
                                                                                 ('Guerraoui', 'Malika', 'malika.guerraoui@company.ma', 'stag123', 'STAGIAIRE', 3),
                                                                                 ('Haddad', 'Bilal', 'bilal.haddad@company.ma', 'stag123', 'STAGIAIRE', 4),
                                                                                 ('Idrissi', 'Hanae', 'hanae.idrissi2@company.ma', 'stag123', 'STAGIAIRE', 5);

-- Insert 5 Payments (one of each type)
INSERT INTO Paiement (typePaiement, montant, datePaiement, motif, idAgent, conditionValidee) VALUES
                                                                                                 ('SALAIRE', 45000.00, '2024-04-30', 'Salaire mensuel Avril 2024', 1, TRUE),
                                                                                                 ('PRIME', 3000.00, '2024-06-15', 'Prime de performance Q2', 2, TRUE),
                                                                                                 ('BONUS', 4000.00, '2024-07-01', 'Bonus annuel mi-année', 3, TRUE),
                                                                                                 ('INDEMNITE', 1500.00, '2024-04-15', 'Indemnité déplacement', 7, TRUE),
                                                                                                 ('SALAIRE', 8000.00, '2024-04-30', 'Salaire mensuel Avril 2024', 12, FALSE);