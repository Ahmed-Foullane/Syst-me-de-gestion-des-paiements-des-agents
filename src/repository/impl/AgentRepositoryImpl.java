package repository.impl;

import models.Agent;
import models.TypeAgent;
import repository.IAgentRepository;

import java.util.List;
import java.util.Optional;

public class AgentRepositoryImpl implements IAgentRepository {
    @Override
    public Optional<Agent> findAgentById(int idAgent) {
        return Optional.empty();
    }

    @Override
    public List<Agent> findAllAgents() {
        return List.of();
    }

    @Override
    public List<Agent> findAgentsByDepartement(int departementId) {
        return List.of();
    }

    @Override
    public List<Agent> findAgentsByType(TypeAgent typeAgent) {
        return List.of();
    }

    @Override
    public Agent findAgentByEmail(String email) {
        return null;
    }

    @Override
    public List<Agent> findAgentsByNom(String nom) {
        return List.of();
    }

    @Override
    public List<Agent> findAgentsByPrenom(String prenom) {
        return List.of();
    }

    @Override
    public List<Agent> getAgentsClassementByPayment() {
        return List.of();
    }

    @Override
    public int getTotalNumberOfAgents() {
        return 0;
    }
}
