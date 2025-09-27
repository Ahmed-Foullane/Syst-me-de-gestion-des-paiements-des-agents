package Service;

import DAO.IAgentDao;
import DAO.impl.AgentDaoImpl;
import models.Agent;

public class AgentService {
        private IAgentDao agentDao;
        public AgentService(){
            agentDao = new AgentDaoImpl();
        }

        public void create(Agent agent){
            agentDao.save(agent);
        }
}