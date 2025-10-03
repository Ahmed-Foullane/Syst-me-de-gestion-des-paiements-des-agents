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
import repository.IDepartementRepository;

public class DepartementRepositoryImpl implements IDepartementRepository {

    private final Connection connection;

    public DepartementRepositoryImpl(Connection connection){
        this.connection = connection;
    }

    @Override
    public Optional<Departement> findById(int idDepartement) {
        String query = "SELECT idDepartement, nom FROM Departement WHERE idDepartement = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, idDepartement);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Departement departement = new Departement(rs.getString("nom"), rs.getInt("idDepartement"));
                    return Optional.of(departement);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting department by id", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Departement> findAll() {
        String query = "SELECT idDepartement, nom FROM Departement";
        List<Departement> departements = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    departements.add(new Departement(rs.getString("nom"), rs.getInt("idDepartement")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all departments", e);
        }
        return departements;
    }

    public Optional<Departement> findByNom(String nom) {
            String query = "SELECT * FROM Departement WHERE nom = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, nom);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    Departement departement = new Departement(rs.getString("nom"), rs.getInt("idDepartement"));
                    return Optional.of(departement);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException("Error getting department by name", e);
        }
        return Optional.empty();
    }
    @Override
    public Optional<Departement> findByResponsable(int responsableId) {
        String query = "SELECT d.idDepartement, d.nom FROM Departement d JOIN Agent a ON a.idDepartement = d.idDepartement WHERE a.idAgent = ? AND a.typeAgent = 'RESPONSABLE_DEPARTEMENT'";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, responsableId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Departement(rs.getString("nom"), rs.getInt("idDepartement")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting department by responsable", e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Agent> getDepartmentResponsible(String nomDepartment) {
        String query = "SELECT a.idAgent, a.nom AS agent_nom, a.prenom, a.email, a.motDePasse, a.typeAgent, d.idDepartement, d.nom AS departement_nom FROM Agent a JOIN Departement d ON a.idDepartement = d.idDepartement where d.nom = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, nomDepartment);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    Departement departement = new Departement(rs.getString("departement_nom"), rs.getInt("idDepartement"));
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };
                    Agent agent = new Agent(rs.getString( "agent_nom"),rs.getString("prenom") ,rs.getString("email") ,rs.getString("motDePasse") ,rs.getInt("idAgent") ,typeAgent,departement );
                    return Optional.of(agent);
                }else {
                    return Optional.empty();
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
