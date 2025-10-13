package Service;

import DAO.IAgentDao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import models.Agent;
import models.Departement;
import models.Paiement;
import models.TypeAgent;
import repository.IAgentRepository;

public class AgentService {
        private IAgentDao agentDao;
        DepartementService departementService;
        IAgentRepository agentRepository;
        PaiementService paiementService;

        public AgentService(IAgentDao agentDao, DepartementService departementService, IAgentRepository agentRepository, PaiementService paiementService){
            this.agentDao = agentDao;
            this.departementService = departementService;
            this.agentRepository = agentRepository;
            this.paiementService = paiementService;
        }

    public boolean create(String nomDepartment, String nom, String prenom, String email, String motDepasse) throws Exception {
            Optional<Agent>  departmentResponsible = departementService.getDepartmentResponsable(nomDepartment);
            if (departmentResponsible.isPresent()){
                throw new Exception("this department already has responsible it's " + departmentResponsible.get().getNom());
            }
        Optional<Departement> dp = departementService.getByNom(nomDepartment);
        if (dp.isEmpty()) {
            return false;
        }
        Agent agentResponsable = new Agent(nom, prenom, email, motDepasse, TypeAgent.RESPONSABLE_DEPARTEMENT, dp.get());
        agentDao.save(agentResponsable);
        return true;
    }

    public boolean create(String nomDepartment, String nom, String prenom, String email, String motDepasse, int option){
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

    public boolean delete(int id){
       return agentDao.delete(id);
    }

    public Optional<Agent> getById(int id){
        return agentRepository.findById(id);
    }

    public String update(String nomDepartment, String nom, String prenom, String email, String motDepasse,int id,int option){
       Optional<Agent> agent = this.getById(id);
        if (agent.isEmpty()) {
            return "agent id not found";
        }
        Optional<Departement> dp = departementService.getByNom(nomDepartment);
        if (dp.isEmpty()) {
            return "department name not found";
        }
            TypeAgent typeAgent = switch (option) {
                case 1 -> TypeAgent.OUVRIER;
                default -> TypeAgent.STAGIAIRE;
            };
           Agent agentUpdated = new Agent(nom, prenom, email, motDepasse, id, typeAgent, dp.get());
           if (agentDao.update(agentUpdated)){
               return "updated successfully";
       }
           return "could not update this agent";
    }


    public List<Agent> findAgentByDepartment(int idDepartment){
        return agentRepository.findByDepartement(idDepartment);

    }

    public void findAvrageSalaryBydepartment(int idDepartment){
        System.out.println(findAgentByDepartment(idDepartment).size());
        System.out.println(paiementService.getHistoryByAgentSortedByDate(2, true).size());
    findAgentByDepartment(idDepartment).stream().forEach(agent ->
        System.out.println( agent.getPrenom()+"   " +paiementService.getHistoryByAgentSortedByDate(2, true).stream().mapToDouble(Paiement::getMontant).sum())
    );
    }
}