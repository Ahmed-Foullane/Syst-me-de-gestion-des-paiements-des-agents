package repository;
import models.Paiement;
import models.TypePaiement;

import java.util.List;
import java.util.Optional;

public interface IPaiementRepository {



    Optional<Paiement> findById(int idPaiement);
    List<Paiement> findAll();
    List<Paiement> findByAgent(int agentId);
    List<Paiement> findByType(TypePaiement typePaiement);
    List<Paiement> findByMotif(String motif);

    double calculateAverageSalary();

}
