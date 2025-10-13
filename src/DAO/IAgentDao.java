package DAO;

import models.Agent;

public interface IAgentDao {
    void save(Agent agent);
    boolean update(Agent agent);
    boolean delete(int idAgent);
}
