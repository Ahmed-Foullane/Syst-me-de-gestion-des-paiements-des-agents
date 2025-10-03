package DAO.impl;

import DAO.IPaiementDao;
import java.sql.*;
import models.Paiement;

public class PaiementDaoImpl implements IPaiementDao {
    private final Connection connection;
    public PaiementDaoImpl(Connection connection){

        this.connection = connection;
    }

    @Override
    public void save(Paiement paiement) {
            String query = "INSERT INTO Paiement (typePaiement, montant, datePaiement, motif, idAgent, conditionValidee) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, paiement.getType());
            stmt.setDouble(2, paiement.getMontant());
            stmt.setDate(3, new Date(paiement.getDatePaiement().getTime()));
            stmt.setString(4, paiement.getMotif());
            stmt.setInt(5, paiement.getAgent().getIdAgent());
            stmt.setBoolean(6, paiement.getCondationValid());
            stmt.executeUpdate();
            try (ResultSet genratedKeys = stmt.getGeneratedKeys()){
                if (genratedKeys.next()){
                    paiement.setIdPaiement(genratedKeys.getInt(1));
                }else {
                    throw new SQLException("creating payment filed, can't get the genrated id");
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Paiement paiement) {
        int rowsUpdated = 0;
        String query = "UPDATE Paiement SET typePaiement = ?, montant = ?, datePaiement = ?, motif = ?, idAgent = ?, conditionValidee = ? WHERE idPaiement = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, paiement.getType());
            stmt.setDouble(2, paiement.getMontant());
            stmt.setDate(3, new Date(paiement.getDatePaiement().getTime()));
            stmt.setString(4, paiement.getMotif());
            stmt.setInt(5, paiement.getAgent().getIdAgent());
            stmt.setBoolean(6, paiement.getCondationValid());
            stmt.setInt(7, paiement.getIdPaiement());
            rowsUpdated = stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rowsUpdated > 0;
    }

    @Override
    public boolean remove(int idPaiement) {
        int rowUpdated = 0;
        String query = "DELETE FROM Paiement WHERE idPaiement = ?";
        try(PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setInt(1, idPaiement);
            rowUpdated = stmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return rowUpdated > 0;
    }
}