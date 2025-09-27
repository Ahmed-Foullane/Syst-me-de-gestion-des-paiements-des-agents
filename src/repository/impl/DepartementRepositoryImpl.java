package repository.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import models.Departement;
import repository.IDepartementRepository;
import utils.DbConnection;

public class DepartementRepositoryImpl implements IDepartementRepository {

    private Connection connection;

    public DepartementRepositoryImpl(){
        this.connection = DbConnection.getConnection();
    }

    @Override
    public Optional<Departement> findById(int idDepartement) {
        return Optional.empty();
    }

    @Override
    public List<Departement> findAll() {
        return List.of();
    }

    @Override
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
        return Optional.empty();
    }
}
