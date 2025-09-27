package Service;

import DAO.IAgentDao;
import DAO.impl.AgentDaoImpl;
import models.Agent;
import models.Departement;
import models.TypeAgent;

import java.util.Optional;

public class AgentService {
        private IAgentDao agentDao;
        DepartementService departementService;
        public AgentService(){
            agentDao = new AgentDaoImpl();
            departementService = new DepartementService();
        }

    public boolean create(String nomDepartment, String nom, String prenom, String email, String motDepasse) {
        Optional<Departement> dp = departementService.getByNom(nomDepartment);
        if (dp.isEmpty()) {
            return false;
        }
//        TypeAgent typeAgent = switch (option) {
//            case 1 -> TypeAgent.DIRECTEUR;
//            case 2 -> TypeAgent.RESPONSABLE_DEPARTEMENT;
//            case 3 -> TypeAgent.OUVRIER;
//            default -> TypeAgent.STAGIAIRE;
//        };

        Agent agentResponsable = new Agent(nom, prenom, email, motDepasse, TypeAgent.RESPONSABLE_DEPARTEMENT, dp.get());
        agentDao.save(agentResponsable);
        return true;
    }

    public boolean createAgent(String nomDepartment, String nom, String prenom, String email, String motDepasse, int option){
        Optional<Departement> dp = departementService.getByNom(nomDepartment);
        if (dp.isEmpty()) {
            return false;
        }
        TypeAgent typeAgent = switch (option) {
            case 1 -> TypeAgent.OUVRIER;
            default -> TypeAgent.STAGIAIRE;
        };
        Agent agent = new Agent(nom, prenom, email, motDepasse, typeAgent, dp.get());
        agentDao.save(agent);
        return true;
    }
}