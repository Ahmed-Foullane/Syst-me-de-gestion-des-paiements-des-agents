package Service;

import DAO.IPaiementDao;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import models.Agent;
import models.Paiement;
import models.TypeAgent;
import models.TypePaiement;
import repository.IPaiementRepository;

public class PaiementService {
    private IPaiementDao paiementDao;
    private IPaiementRepository paiementRepository;
    private AgentService agentService;

    public PaiementService(IPaiementDao paiementDao, IPaiementRepository paiementRepository, AgentService agentService){
        this.paiementDao = paiementDao;
        this.paiementRepository = paiementRepository;
        this.agentService = agentService;
    }
    // create payment for agent if role is responsible and agent is in the same department as agent
    public boolean create(int idResponsible, int typePaiement, double montant, String motif,  Date datePaiement,int idAgent,boolean conditionValidee) throws Exception {
        try {
            checkResponsibleIsInTheSameDepartmentAsAgent(idResponsible, idAgent);
        }catch (Exception e){
            throw new Exception(e.getMessage());
        }
        TypePaiement tp = switch (typePaiement) {
            case 1 -> TypePaiement.SALAIRE;
            case 2 -> TypePaiement.PRIME;
            case 3 -> TypePaiement.BONUS;
            default -> TypePaiement.INDMNITE;
        };
        Optional<Agent> agent = agentService.getById(idAgent);
        if (agent.isPresent()){
        Paiement paiement = new Paiement(tp, montant, motif, agent.get(),datePaiement, conditionValidee);
        paiementDao.save(paiement);
        return true;
        }else {
            return false;
        }
    }


    // create payment for responsible or directeur if role is directeur
    public boolean create(int typePaiement, double montant, String motif,  Date datePaiement,int idAgent,boolean conditionValidee) throws Exception {
        Optional<Agent> responsible = agentService.getById(idAgent);
        if (responsible.isPresent()){
            if (responsible.get().getTypeAgent().equals(TypeAgent.RESPONSABLE_DEPARTEMENT.getLabel())){
                TypePaiement tp = switch (typePaiement) {
                    case 1 -> TypePaiement.SALAIRE;
                    case 2 -> TypePaiement.PRIME;
                    case 3 -> TypePaiement.BONUS;
                    default -> TypePaiement.INDMNITE;
                };
                Paiement paiement = new Paiement(tp, montant, motif, responsible.get(),datePaiement, conditionValidee);
                paiementDao.save(paiement);
                return true;
            }else{
                throw new Exception("this agent is not a responsible it's " + responsible.get().getTypeAgent());
            }
        }else {
            return false;
        }

    }

    public boolean delete(int idPaiement){
        return paiementDao.remove(idPaiement);
    }

    public void checkResponsibleIsInTheSameDepartmentAsAgent(int idResponsible, int agentId) throws Exception {
        Optional<Agent> responsible = agentService.getById(idResponsible) ;
        Optional<Agent> agent = agentService.getById(agentId);
        if (agent.isEmpty()){
            throw new Exception("agent id does not exists");
        }
        if (responsible.isPresent()){
            if (responsible.get().getDepartement().getIdDepartement() != agent.get().getDepartement().getIdDepartement()){
                throw new Exception("this agent is not in you department");
            }
        }
    }

    public boolean update(int idPaiement, int typePaiement, double montant, String motif, Date datePaiement, int idAgent, boolean conditionValidee) throws Exception {

        TypePaiement tp = switch (typePaiement) {
            case 1 -> TypePaiement.SALAIRE;
            case 2 -> TypePaiement.PRIME;
            case 3 -> TypePaiement.BONUS;
            default -> TypePaiement.INDMNITE;
        };
        Optional<Agent> agent = agentService.getById(idAgent);
        if (agent.isEmpty()) {
            throw new Exception("agent id does not exists ");
        }
        Paiement paiement = new Paiement(tp, montant, motif, agent.get(), datePaiement, conditionValidee);
        paiement.setIdPaiement(idPaiement);
        return paiementDao.update(paiement);
    }

    public List<Paiement> getHistoryByAgent(int agentId){
        return paiementRepository.findByAgent(agentId);
    }

    public List<Paiement> getHistoryByAgentFilteredByType(int agentId, int typeOption){
        TypePaiement tp = switch (typeOption) {
            case 1 -> TypePaiement.SALAIRE;
            case 2 -> TypePaiement.PRIME;
            case 3 -> TypePaiement.BONUS;
            default -> TypePaiement.INDMNITE;
        };
        return paiementRepository.findByAgent(agentId)
                .stream()
                .filter(p -> tp.getLabel().equals(p.getType()))
                .collect(Collectors.toList());
    }

    public List<Paiement> getHistoryByAgentSortedByAmount(int agentId, boolean ascending){
        Comparator<Paiement> comparator = Comparator.comparingDouble(Paiement::getMontant);
        if (!ascending){
            comparator = comparator.reversed();
        }
        return paiementRepository.findByAgent(agentId)
                .stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public List<Paiement> getHistoryByAgentSortedByDate(int agentId, boolean ascending){
        Comparator<Paiement> comparator = Comparator.comparing(Paiement::getDatePaiement);
        if (!ascending){
            comparator = comparator.reversed();
        }
        return paiementRepository.findByAgent(agentId)
                .stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }
}