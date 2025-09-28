package repository.impl;

import models.Agent;
import models.Departement;
import models.TypeAgent;
import repository.IAgentRepository;
import utils.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AgentRepositoryImpl implements IAgentRepository {
    private Connection connection;
    public AgentRepositoryImpl(){
        connection = DbConnection.getConnection();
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
        return List.of();
    }

    @Override
    public List<Agent> findByDepartement(int departementId) {
        return List.of();
    }

    @Override
    public List<Agent> findByType(TypeAgent typeAgent) {
        return List.of();
    }

    @Override
    public Agent findByEmail(String email) {
        return null;
    }

    @Override
    public List<Agent> findByNom(String nom) {
        return List.of();
    }

    @Override
    public List<Agent> findByPrenom(String prenom) {
        return List.of();
    }

    @Override
    public List<Agent> getClassementByPayment() {
        return List.of();
    }

    @Override
    public int getTotalNumber() {
        return 0;
    }
}
