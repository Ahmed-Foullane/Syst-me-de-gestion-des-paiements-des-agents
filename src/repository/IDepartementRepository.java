package repository;

import models.Departement;
import java.util.List;
import java.util.Optional;

public interface IDepartementRepository {


    Optional<Departement> findById(int idDepartement);
    List<Departement> findAll();
    Optional<Departement> findByNom(String nom);
    Optional<Departement> findByResponsable(int responsableId);


}
