package DAO.impl;

import DAO.IDepartementDao;
import models.Agent;
import models.Departement;
import models.TypeAgent;
import utils.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
            e.printStackTrace();;
        }
    }

    @Override
    public boolean update(Departement departement) {
        int rowsAffected = 0;
        try {
            String query = "UPDATE set nom = ? where id = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, departement.getNom());
             rowsAffected = stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();

        }
        return rowsAffected > 0 ? true: false;
    }

    @Override
    public boolean delete(int idDepartement) {
        int rowsAffected = 0;
        try {
            String query = "DELETE from Departement where id = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, idDepartement);
            rowsAffected = stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return rowsAffected > 0 ? true: false;
    }
}
