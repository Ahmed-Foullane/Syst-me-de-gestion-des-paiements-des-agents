package repository;

import models.Agent;
import models.TypeAgent;
import java.util.List;
import java.util.Optional;

public interface IAgentRepository {




    Optional<Agent> findAgentById(int idAgent);
    List<Agent> findAllAgents();
    List<Agent> findAgentsByDepartement(int departementId);
    List<Agent> findAgentsByType(TypeAgent typeAgent);
    Agent findAgentByEmail(String email);
    List<Agent> findAgentsByNom(String nom);
    List<Agent> findAgentsByPrenom(String prenom);

    List<Agent> getAgentsClassementByPayment();
    int getTotalNumberOfAgents();


}
