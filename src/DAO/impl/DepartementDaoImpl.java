package DAO.impl;

import DAO.IDepartementDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import models.Departement;
import utils.DbConnection;

public class DepartementDaoImpl implements IDepartementDao {
    private Connection connection;

    public DepartementDaoImpl(){
        this.connection = DbConnection.getConnection();
    }

    @Override
    public void save(Departement departement) {

        try {
            String query = "INSERT INTO Departement (nom) VALUES(?)";
            PreparedStatement stmt = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, departement.getNom());
            stmt.executeUpdate();
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()){
                if (generatedKeys.next()){
                    departement.setIdDepartement(generatedKeys.getInt(1));
                }else {
                    throw new SQLException("failed creating departement, can't get the genrated id back");
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean edite(Departement departement) {
        int rowsAffected = 0;
            String query = "UPDATE Departement set nom = ? where IdDepartement = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setString(1, departement.getNom());
            stmt.setInt(2, departement.getIdDepartement());
             rowsAffected = stmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return rowsAffected > 0 ;
    }

    @Override
    public boolean remove(String nom) {
        String query = "DELETE FROM Departement WHERE nom = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, nom);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
