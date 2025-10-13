package controller;

import Service.PaiementService;
import java.util.Date;
import java.util.List;

import Storage.Data;
import models.Paiement;

public class PaiementController {
    PaiementService paiementService;
    Data data;

    public PaiementController(PaiementService paiementService, Data data){
        this.paiementService = paiementService;
        this.data = data;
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

    public List<Paiement> getPaymentHistoryByAgent(){
        return paiementService.getHistoryByAgent(data.getAgent().getIdAgent());
    }

    public List<Paiement> getPaymentHistoryByAgentFilteredByType(int typeOption){
        return paiementService.getHistoryByAgentFilteredByType(data.getAgent().getIdAgent(), typeOption);
    }

    public List<Paiement> getPaymentHistoryByAgentSortedByAmount( boolean ascending){
        return paiementService.getHistoryByAgentSortedByAmount(data.getAgent().getIdAgent(), ascending);
    }

    public List<Paiement> getPaymentHistoryByAgentSortedByDate( boolean ascending){
        return paiementService.getHistoryByAgentSortedByDate(data.getAgent().getIdAgent(), ascending);
    }
}
