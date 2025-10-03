package view.agent;

import config.ApplicationInitializer;
import controller.AgentController;
import controller.PaiementController;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;
import models.Paiement;

public class AgentView {
    private static final AgentController agentController = ApplicationInitializer.getAgentController();
    private static final PaiementController paiementController = ApplicationInitializer.getPaiementController();
    private static final Scanner scanner = new Scanner(System.in);

    public static void showPersonalInfo(){
        var agent = agentController.getAgent();
            System.out.println(agent.get());

    }

    public static void showDepartment(){

        var agent = agentController.getAgent();
        if (agent.isPresent()){
            System.out.println(agent.get().getDepartement());
        }else{
            System.out.println("No agent found with this id");
        }
    }

    public static void showPaymentHistory(){

        List<Paiement> list = paiementController.getPaymentHistoryByAgent();
        printPayments(list);
    }

    public static void filterPaymentsByType(){
        System.out.println("Filter by type: 1 SALAIRE | 2 PRIME | 3 BONUS | 4 INDMNITE");
        int option = scanner.nextInt();
        List<Paiement> list = paiementController.getPaymentHistoryByAgentFilteredByType( option);
        printPayments(list);
    }

    public static void sortPaymentsByAmount(){

        System.out.println("Enter 1 for ascending, 0 for descending order: ");
        int asc = scanner.nextInt();
        List<Paiement> list = paiementController.getPaymentHistoryByAgentSortedByAmount(asc == 1);
        printPayments(list);
    }

    public static void sortPaymentsByDate(){
        System.out.println("Enter 1 for ascending, 0 for descending order: ");
        int asc = scanner.nextInt();
        List<Paiement> list = paiementController.getPaymentHistoryByAgentSortedByDate(asc == 1);
        printPayments(list);
    }

    private static void printPayments(List<Paiement> paiements){
        if (paiements == null || paiements.isEmpty()){
            System.out.println("No payments found");
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Paiement p : paiements){
            System.out.println("[" + p.getIdPaiement() + "] " + p.getType() + " - " + p.getMontant() + " - " + p.getMotif() + " - " + sdf.format(p.getDatePaiement()));
        }
    }
}


