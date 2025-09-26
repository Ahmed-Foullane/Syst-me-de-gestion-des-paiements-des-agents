package DAO;

import models.Departement;

public interface IDepartementDao {

    void save(Departement departement);
    boolean update(Departement departement);
    boolean delete(int idDepartement);

}
