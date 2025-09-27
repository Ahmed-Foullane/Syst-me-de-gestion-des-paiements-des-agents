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
    initiator_id INT Not NULL,
    conditionValidee BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (idAgent) REFERENCES Agent(idAgent),
    FOREIGN KEY (initiator_id) REFERENCES Agent(idAgent)
);

drop table Paiement;