package DAO;

import models.Paiement;

public interface IPaiementDao {
    void save(Paiement paiement);
    int update(Paiement paiement);
    boolean delete(int idPaiement);
}