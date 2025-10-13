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
import models.TypeAgent;
import repository.IAgentRepository;

public class AgentRepositoryImpl implements IAgentRepository {
    private final Connection connection;
    public AgentRepositoryImpl(Connection connection){
        this.connection = connection;
    }
    @Override
        public Optional<Agent> findById(int idAgent) {
            String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE a.idAgent = ?";
            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                stmt.setInt(1, idAgent);
               try (ResultSet rs = stmt.executeQuery()) {
                   if (rs.next()){
                       Departement departement = new Departement(rs.getString("departement_nom") ,rs.getInt("idDepartement"));
                       TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                            case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                            case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                            case "OUVRIER" -> TypeAgent.OUVRIER;
                            default -> TypeAgent.STAGIAIRE;
                        };
                       Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom") ,rs.getString("email"), rs.getString("motDePasse"),rs.getInt("idAgent"),typeAgent, departement);
                       return Optional.of(agent);
                   }
               }
            }catch (SQLException e){
                throw new RuntimeException(e);
            }
            return Optional.empty();
        }

    @Override
    public List<Agent> findAll() {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public List<Agent> findByDepartement(int departementId) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE d.idDepartement = ?";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, departementId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public List<Agent> findByType(TypeAgent typeAgent) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE a.typeAgent = ?";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, typeAgent.getLabel());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent t = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), t, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public Agent findByEmail(String email) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE a.email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    return new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Agent> findByNom(String nom) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE a.nom = ?";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, nom);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public List<Agent> findByPrenom(String prenom) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement WHERE a.prenom = ?";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, prenom);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public List<Agent> getClassementByPayment() {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom, SUM(p.montant) AS total_montant FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement LEFT JOIN Paiement p ON p.idAgent = a.idAgent GROUP BY a.idAgent, a.nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom ORDER BY total_montant DESC";
        List<Agent> agents = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString("agent_nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("motDePasse"), rs.getInt("idAgent"), typeAgent, departement);
                    agents.add(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return agents;
    }

    @Override
    public int getTotalNumber() {
        String query = "SELECT COUNT(*) AS total FROM Agent";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }
}
