package DAO;

import models.Departement;

import java.util.Optional;

public interface IDepartementDao {

    void save(Departement departement);
    boolean edite(Departement departement);
    boolean remove(String nom);

}
