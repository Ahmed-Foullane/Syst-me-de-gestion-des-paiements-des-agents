package repository;

import models.Departement;
import java.util.List;
import java.util.Optional;

public interface IDepartementRepository {


    Optional<Departement> findDepartementById(int idDepartement);
    List<Departement> findAllDepartements();
    Optional<Departement> findDepartementByNom(String nom);
    Optional<Departement> findDepartementByResponsable(int responsableId);


}
