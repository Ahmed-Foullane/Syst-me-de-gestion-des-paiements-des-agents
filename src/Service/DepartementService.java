package Service;

import DAO.IDepartementDao;
import DAO.impl.DepartementDaoImpl;
import java.util.Optional;
import models.Departement;
import repository.IDepartementRepository;
import repository.impl.DepartementRepositoryImpl;

public class DepartementService {
    private IDepartementDao departementDao;
    private IDepartementRepository departementRepository;

    public DepartementService(){
        departementDao = new DepartementDaoImpl();
        departementRepository = new DepartementRepositoryImpl();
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

    public Optional<Departement> getByNom(String nom){
        return departementRepository.findByNom(nom);
    }
}