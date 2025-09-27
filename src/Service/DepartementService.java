package Service;

import DAO.IDepartementDao;
import DAO.impl.DepartementDaoImpl;
import models.Departement;

public class DepartementService {
    private IDepartementDao departementDao;

    public DepartementService(){
        departementDao = new DepartementDaoImpl();
    }

    public void create(String nom){
        Departement departement = new Departement(nom);
        departementDao.save(departement);
    }

    public boolean delete(String  nom){
       return departementDao.remove(nom);
    }


    public boolean update(Departement departement){
        return departementDao.edite(departement);
    }
}