package DAO;

import models.Paiement;

public interface IPaiementDao {
    void save(Paiement paiement);
    boolean update(Paiement paiement);
    boolean remove(int idPaiement);
}