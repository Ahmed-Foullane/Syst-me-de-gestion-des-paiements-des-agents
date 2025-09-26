CREATE TABLE Departement (
    idDepartement INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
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
    idAgent INT,
    conditionValidee BOOLEAN,
    FOREIGN KEY (idAgent) REFERENCES Agent(idAgent)
);

