package repository;
import models.Paiement;
import models.TypePaiement;

import java.util.List;
import java.util.Optional;

public interface IPaiementRepository {



    Optional<Paiement> findPaiementById(int idPaiement);
    List<Paiement> findAllPaiements();
    List<Paiement> findPaiementsByAgent(int agentId);
    List<Paiement> findPaiementsByType(TypePaiement typePaiement);
    List<Paiement> findPaiementsByMotif(String motif);

    double calculateAverageSalary();

}
