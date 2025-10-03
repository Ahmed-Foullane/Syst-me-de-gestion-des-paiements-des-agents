package repository.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import models.Agent;
import models.Departement;
import models.Paiement;
import models.TypeAgent;
import models.TypePaiement;
import repository.IPaiementRepository;

public class PaiementRepositoryImpl implements IPaiementRepository {
    private final Connection connection;

    public PaiementRepositoryImpl(Connection connection){
        this.connection = connection;
    }
    @Override
    public Optional<Paiement> findById(int idPaiement) {
        String query = "SELECT p.idPaiement, p.typePaiement, p.montant, p.datePaiement, p.motif, p.idAgent, p.conditionValidee, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Paiement p JOIN Agent a ON p.idAgent = a.idAgent JOIN Departement d ON a.idDepartement = d.idDepartement WHERE p.idPaiement = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, idPaiement);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    TypePaiement typePaiement = switch (rs.getString("typePaiement")){
                        case "SALAIRE" -> TypePaiement.SALAIRE;
                        case "PRIME" -> TypePaiement.PRIME;
                        case "BONUS" -> TypePaiement.BONUS;
                        default -> TypePaiement.INDMNITE;
                    };
                    Paiement paiement = new Paiement(rs.getInt("idPaiement"), typePaiement, rs.getDouble("montant"), rs.getString("motif"), agent, new java.util.Date(rs.getDate("datePaiement").getTime()), rs.getBoolean("conditionValidee"));
                    return Optional.of(paiement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    @Override
    public List<Paiement> findAll() {
        String query = "SELECT p.idPaiement, p.typePaiement, p.montant, p.datePaiement, p.motif, p.idAgent, p.conditionValidee, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Paiement p JOIN Agent a ON p.idAgent = a.idAgent JOIN Departement d ON a.idDepartement = d.idDepartement";
        List<Paiement> paiements = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    TypePaiement typePaiement = switch (rs.getString("typePaiement")){
                        case "SALAIRE" -> TypePaiement.SALAIRE;
                        case "PRIME" -> TypePaiement.PRIME;
                        case "BONUS" -> TypePaiement.BONUS;
                        default -> TypePaiement.INDMNITE;
                    };
                    Paiement paiement = new Paiement(rs.getInt("idPaiement"), typePaiement, rs.getDouble("montant"), rs.getString("motif"), agent, new java.util.Date(rs.getDate("datePaiement").getTime()), rs.getBoolean("conditionValidee"));
                    paiements.add(paiement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return paiements;
    }

    @Override
    public List<Paiement> findByAgent(int agentId) {
        String query = "SELECT p.idPaiement, p.typePaiement, p.montant, p.datePaiement, p.motif, p.idAgent, p.conditionValidee, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Paiement p JOIN Agent a ON p.idAgent = a.idAgent JOIN Departement d ON a.idDepartement = d.idDepartement WHERE p.idAgent = ?";
        List<Paiement> paiements = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setInt(1, agentId);
            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    TypePaiement typePaiement = switch (rs.getString("typePaiement")){
                        case "SALAIRE" -> TypePaiement.SALAIRE;
                        case "PRIME" -> TypePaiement.PRIME;
                        case "BONUS" -> TypePaiement.BONUS;
                        default -> TypePaiement.INDMNITE;
                    };
                    Paiement paiement = new Paiement(rs.getInt("idPaiement"), typePaiement, rs.getDouble("montant"), rs.getString("motif"), agent, new java.util.Date(rs.getDate("datePaiement").getTime()), rs.getBoolean("conditionValidee"));
                    paiements.add(paiement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return paiements;
    }

    @Override
    public List<Paiement> findByType(TypePaiement typePaiement) {
        String query = "SELECT p.idPaiement, p.typePaiement, p.montant, p.datePaiement, p.motif, p.idAgent, p.conditionValidee, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Paiement p JOIN Agent a ON p.idAgent = a.idAgent JOIN Departement d ON a.idDepartement = d.idDepartement WHERE p.typePaiement = ?";
        List<Paiement> paiements = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setString(1, typePaiement.getLabel());
            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    TypePaiement t = switch (rs.getString("typePaiement")){
                        case "SALAIRE" -> TypePaiement.SALAIRE;
                        case "PRIME" -> TypePaiement.PRIME;
                        case "BONUS" -> TypePaiement.BONUS;
                        default -> TypePaiement.INDMNITE;
                    };
                    Paiement paiement = new Paiement(rs.getInt("idPaiement"), t, rs.getDouble("montant"), rs.getString("motif"), agent, new java.util.Date(rs.getDate("datePaiement").getTime()), rs.getBoolean("conditionValidee"));
                    paiements.add(paiement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return paiements;
    }

    @Override
    public List<Paiement> findByMotif(String motif) {
        String query = "SELECT p.idPaiement, p.typePaiement, p.montant, p.datePaiement, p.motif, p.idAgent, p.conditionValidee, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Paiement p JOIN Agent a ON p.idAgent = a.idAgent JOIN Departement d ON a.idDepartement = d.idDepartement WHERE p.motif = ?";
        List<Paiement> paiements = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setString(1, motif);
            try (ResultSet rs = stmt.executeQuery()){
                while (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    TypePaiement typePaiement = switch (rs.getString("typePaiement")){
                        case "SALAIRE" -> TypePaiement.SALAIRE;
                        case "PRIME" -> TypePaiement.PRIME;
                        case "BONUS" -> TypePaiement.BONUS;
                        default -> TypePaiement.INDMNITE;
                    };
                    Paiement paiement = new Paiement(rs.getInt("idPaiement"), typePaiement, rs.getDouble("montant"), rs.getString("motif"), agent, new java.util.Date(rs.getDate("datePaiement").getTime()), rs.getBoolean("conditionValidee"));
                    paiements.add(paiement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return paiements;
    }

    @Override
    public double calculateAverageSalary() {
        String query = "SELECT AVG(montant) AS avg_salary FROM Paiement WHERE typePaiement = 'SALAIRE'";
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            try (ResultSet rs = stmt.executeQuery()){
                if (rs.next()){
                    return rs.getDouble("avg_salary");
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return 0;
    }


}