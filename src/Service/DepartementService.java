package Service;

import DAO.IDepartementDao;
import java.util.Optional;
import models.Departement;
import repository.IDepartementRepository;

public class DepartementService {
    private IDepartementDao departementDao;
    private IDepartementRepository departementRepository;

    public DepartementService(IDepartementDao departementDao, IDepartementRepository departementRepository){
        this.departementDao = departementDao;
        this.departementRepository = departementRepository;
    }

    public void create(String nom){
        Departement departement = new Departement(nom);
        departementDao.save(departement);
    }

    public boolean delete(String  nom){
       return departementDao.remove(nom);
    }


    public boolean update(String nom, String newNom){
        Optional<Departement> dp = departementRepository.findByNom(nom);
        if (dp.isPresent()){
          Departement newDepartment = new Departement(newNom, dp.get().getIdDepartement());
          return departementDao.edite(newDepartment);
        }
        return false;
    }


    public Optional<Departement> getByNom(String nom){
        return departementRepository.findByNom(nom);
    }
}