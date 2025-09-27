package repository;

import models.Agent;
import models.TypeAgent;
import java.util.List;
import java.util.Optional;

public interface IAgentRepository {




    Optional<Agent> findById(int idAgent);
    List<Agent> findAll();
    List<Agent> findByDepartement(int departementId);
    List<Agent> findByType(TypeAgent typeAgent);
    Agent findByEmail(String email);
    List<Agent> findByNom(String nom);
    List<Agent> findByPrenom(String prenom);

    List<Agent> getClassementByPayment();
    int getTotalNumber();


}
