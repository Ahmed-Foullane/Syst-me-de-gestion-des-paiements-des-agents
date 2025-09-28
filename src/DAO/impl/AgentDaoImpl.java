package DAO.impl;

import DAO.IAgentDao;
import models.Agent;
import utils.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class AgentDaoImpl implements IAgentDao {
    private Connection connection;

    public AgentDaoImpl(){
        this.connection = DbConnection.getConnection();
    }

    @Override
    public void save(Agent agent) {
            String query = "INSERT INTO Agent (nom, prenom, email, motDePasse, typeAgent, IdDepartement) VALUES(?, ?, ?, ?, ?, ?) ";
        try (PreparedStatement stmt = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, agent.getNom());
            stmt.setString(2, agent.getPrenom());
            stmt.setString(3, agent.getEmail());
            stmt.setString(4, agent.getMotDepasse());
            stmt.setString(5, agent.getTypeAgent());
            stmt.setInt(6, agent.getDepartement().getIdDepartement());
            stmt.executeUpdate();
            try (ResultSet genreatedKeys = stmt.getGeneratedKeys()){
                if (genreatedKeys.next()){
                    agent.setIdAgent(genreatedKeys.getInt(1));
                }else {
                    throw new SQLException("creating client failed, can't get id from db");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    @Override
    public boolean update(Agent agent) {
        int rowsUpdated = 0;
            String query = "UPDATE Agent set nom = ?, prenom = ?, email = ?, motDePasse = ? , typeAgent = ?, idDepartement = ? where idAgent = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setString(1, agent.getNom());
            stmt.setString(2, agent.getPrenom());
            stmt.setString(3, agent.getEmail());
            stmt.setString(4, agent.getMotDepasse());
            stmt.setString(5, agent.getTypeAgent());
            stmt.setInt(6, agent.getDepartement().getIdDepartement());
            stmt.setInt(7, agent.getIdAgent());
            rowsUpdated = stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return rowsUpdated > 0;
    }

    @Override
    public boolean delete(int idAgent) {
        int rowsUpdated = 0;
            String query = "DELETE FROM Agent WHERE idAgent = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setInt(1, idAgent);
            rowsUpdated = stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }

        return rowsUpdated > 0;
    }
}