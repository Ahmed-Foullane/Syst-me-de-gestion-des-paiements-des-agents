package controller;

import Service.PaiementService;
import java.util.Date;
import java.util.List;
import models.Paiement;

public class PaiementController {
    PaiementService paiementService;

    public PaiementController(PaiementService paiementService){
        this.paiementService = paiementService;
    }

    public void test(){

    }
    public String  createPaiement(int idResponsible, int typePaiement, double montant, String motif, Date datePaiement, int idAgent, boolean conditionValidee){
        try {
            boolean success = paiementService.create(idResponsible, typePaiement, montant, motif, datePaiement, idAgent, conditionValidee);
            return success? "payment created successfully": "the agent id not found";
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public String  createPaiement(int typePaiement, double montant, String motif, Date datePaiement, int idAgent, boolean conditionValidee){
        try {
            boolean success = paiementService.create( typePaiement, montant, motif, datePaiement, idAgent, conditionValidee);
            return success? "payment created successfully": "the agent id not found";
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public String deletePaiement(int idPaiement){
        try {
            boolean success = paiementService.delete(idPaiement);
            return success?"payment deleted successfully": "payment id not found";
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public String updatePaiement(int idPaiement, int typePaiement, double montant, String motif, Date datePaiement, int idAgent, boolean conditionValidee){
        try {
            boolean success = paiementService.update(idPaiement, typePaiement, montant, motif, datePaiement, idAgent, conditionValidee);
            return success? "payment updated successfully" : "payment not updated";
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public List<Paiement> getPaymentHistoryByAgent(int agentId){
        return paiementService.getHistoryByAgent(agentId);
    }

    public List<Paiement> getPaymentHistoryByAgentFilteredByType(int agentId, int typeOption){
        return paiementService.getHistoryByAgentFilteredByType(agentId, typeOption);
    }

    public List<Paiement> getPaymentHistoryByAgentSortedByAmount(int agentId, boolean ascending){
        return paiementService.getHistoryByAgentSortedByAmount(agentId, ascending);
    }

    public List<Paiement> getPaymentHistoryByAgentSortedByDate(int agentId, boolean ascending){
        return paiementService.getHistoryByAgentSortedByDate(agentId, ascending);
    }
}
