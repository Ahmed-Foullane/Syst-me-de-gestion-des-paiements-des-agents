package DAO;

import models.Departement;

public interface IDepartementDao {

    void save(Departement departement);
    boolean edite(Departement departement);
    boolean remove(String nom);

}
