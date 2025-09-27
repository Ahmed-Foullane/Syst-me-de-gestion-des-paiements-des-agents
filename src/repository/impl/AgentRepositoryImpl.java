package repository.impl;

import models.Agent;
import models.TypeAgent;
import repository.IAgentRepository;

import java.util.List;
import java.util.Optional;

public class AgentRepositoryImpl implements IAgentRepository {
    @Override
    public Optional<Agent> findById(int idAgent) {
        return Optional.empty();
    }

    @Override
    public List<Agent> findAll() {
        return List.of();
    }

    @Override
    public List<Agent> findByDepartement(int departementId) {
        return List.of();
    }

    @Override
    public List<Agent> findByType(TypeAgent typeAgent) {
        return List.of();
    }

    @Override
    public Agent findByEmail(String email) {
        return null;
    }

    @Override
    public List<Agent> findByNom(String nom) {
        return List.of();
    }

    @Override
    public List<Agent> findByPrenom(String prenom) {
        return List.of();
    }

    @Override
    public List<Agent> getClassementByPayment() {
        return List.of();
    }

    @Override
    public int getTotalNumber() {
        return 0;
    }
}
