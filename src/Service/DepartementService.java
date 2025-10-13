package Service;

import DAO.IAgentDao;
import DAO.IDepartementDao;
import java.util.Optional;

import models.Agent;
import models.Departement;
import models.TypeAgent;
import repository.IAgentRepository;
import repository.IDepartementRepository;

public class DepartementService {
    private IDepartementDao departementDao;
    private IDepartementRepository departementRepository;
    private IAgentDao agentDao;
    private IAgentRepository agentRepository;

    public DepartementService(IDepartementDao departementDao, IDepartementRepository departementRepository, IAgentDao agentDao,IAgentRepository agentRepository){
        this.departementDao = departementDao;
        this.departementRepository = departementRepository;
        this.agentDao = agentDao;
        this.agentRepository = agentRepository;
    }

    public void create(String nom){
        Departement departement = new Departement(nom);
        departementDao.save(departement);
    }

    public boolean delete(String  nom){
       return departementDao.remove(nom);
    }


    public boolean update(String nom, String newNom){
        Optional<Departement> dp = departementRepository.findByNom(nom);
        if (dp.isPresent()){
          Departement newDepartment = new Departement(newNom, dp.get().getIdDepartement());
          return departementDao.edite(newDepartment);
        }
        return false;
    }


    public Optional<Departement> getByNom(String nom){
        return departementRepository.findByNom(nom);
    }

    public Optional<Agent> getDepartmentResponsable(String nomDepartment){
      return departementRepository.getDepartmentResponsible(nomDepartment);
    }

    public void changeDepartmentResponsible(int idNewResponsible, String nomDepartment) throws Exception {
        Optional<Agent> currentResponsable = getDepartmentResponsable(nomDepartment);
        Optional<Agent> agent = agentRepository.findById(idNewResponsible);
        if (agent.isEmpty()) {
            throw new Exception("This agent id does not exist.");
        }
        Agent newAgent = agent.get();

        if (!newAgent.getDepartement().getNom().equals(nomDepartment)) {
            throw new Exception("This agent does not belong to the department " + nomDepartment);
        }

        if (currentResponsable.isPresent() && currentResponsable.get().getIdAgent() == idNewResponsible) {
            throw new Exception("This agent is already the responsible for department " + nomDepartment);
        }

        currentResponsable.ifPresent(a -> {
            a.setTypeAgent(TypeAgent.OUVRIER);
            agentDao.update(a);
        });

        newAgent.setTypeAgent(TypeAgent.RESPONSABLE_DEPARTEMENT);
        agentDao.update(newAgent);
    }
}