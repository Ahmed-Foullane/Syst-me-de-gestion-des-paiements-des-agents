package DAO.impl;

import DAO.IDepartementDao;
import DAO.IPaiementDao;
import models.Departement;
import models.Paiement;
import utils.DbConnection;

import java.sql.*;

public class PaiementDaoImpl implements IPaiementDao {
    private Connection connection;
    public PaiementDaoImpl(){
        this.connection = DbConnection.getConnection();
    }

    @Override
    public void save(Paiement paiement) {
        try{
            String query = "INSERT INTO Paiement (typePaiement, montant, datePaiement, motif, idAgent, conditionValidee) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, paiement.getType());
            stmt.setDouble(2, paiement.getMontant());
            stmt.setDate(3, (Date) paiement.getDatePaiement());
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
            e.printStackTrace();
        }
    }

    @Override
    public int update(Paiement paiement) {
        return 0;
    }

    @Override
    public boolean delete(int idPaiement) {
        return false;
    }
}
