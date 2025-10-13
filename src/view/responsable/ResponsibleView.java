package view.responsable;

import config.ApplicationInitializer;
import controller.AgentController;
import controller.PaiementController;
import java.util.Date;
import java.util.Optional;
import java.util.Scanner;
import models.Agent;

public class ResponsibleView {
    private static final AgentController agentController = ApplicationInitializer.getAgentController();
    private static final PaiementController paiementController = ApplicationInitializer.getPaiementController();
    private static final Scanner scanner = new Scanner(System.in);

    static void test(){
        paiementController.test();
    }

    static void createAgentForm(){
        System.out.println("----Enter agent info----");
        System.out.println("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.println("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.println("Enter email: ");
        String email = scanner.nextLine();
        System.out.println("Enter password: ");
        String password = scanner.nextLine();
        System.out.println("Enter the agent type");
        System.out.println("1 OUVRIER");
        System.out.println("2 STAGIER");
        System.out.println("Enter your option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter name of department: ");
        String departmentName = scanner.nextLine();
        String message = agentController.createAgent(departmentName, firstName, lastName, email, password, option);
        System.out.println(message);
    }

    public static void deleteAgentForm(){
        System.out.println("Enter the id of agent to delete: ");
        int id = scanner.nextInt();
        String message = agentController.deleteAgent(id);
        System.out.println(message);
    }

    public static void searchAgentByIdForm(){
        System.out.println("Enter the id of agent to display his profile: ");
        int id = scanner.nextInt();
        Optional<Agent> agent = agentController.getAgent();
        if (agent.isPresent()){
            System.out.println(agent.get());
        }else{
            System.out.println("there's no agent with this id");
        }
    }

    public static void updateAgentForm(){
        System.out.println("Enter the id of agent to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Optional<Agent> agent = agentController.getAgent();
        if (agent.isPresent()){
            System.out.println(agent.get());
            System.out.println("enter new agent department name: ");
            String departmentName = scanner.nextLine();
            System.out.println("Enter new agent first name: ");
            String firstName = scanner.nextLine();
            System.out.println("Enter new agent last name: ");
            String lastName = scanner.nextLine();
            System.out.println("Enter new agent email: ");
            String email = scanner.nextLine();
            System.out.println("Enter new agent password: ");
            String password = scanner.nextLine();
            System.out.println("Enter the agent type: ");
            System.out.println("1 OUVRIER");
            System.out.println("2 STAGIER");
            System.out.println("Enter your option: ");
            int option = scanner.nextInt();
            scanner.nextLine();
            String message = agentController.updateAgent(departmentName, firstName, lastName, email, password, id, option);
            System.out.println(message);
        }else{
            System.out.println("there's no agent with this id");
        }

    }

    public static void createPaymentForm(){
       // int typePaiement, double montant, String motif, Date datePaiement,int idAgent,boolean conditionValidee
        System.out.println("Enter your responsible id: ");
        int idResponsible = scanner.nextInt();
        System.out.println("Enter type of payment: ");
        System.out.println("1 SALAIRE");
        System.out.println("2 PRIME");
        System.out.println("3 BONUS");
        System.out.println("4 INDMNITE");
        int option = scanner.nextInt();
        System.out.println("Enter montane: ");
        double montane = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter motif: ");
        String motif = scanner.nextLine();
        Date date = new Date();
        System.out.println("Enter agent id: ");
        int idAgent = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter 1 if condition is valid enter 0 if not: ");
        int num = scanner.nextInt();
        scanner.nextLine();
        boolean condationValid = (num == 1);
        String message = paiementController.createPaiement(idResponsible, option, montane, motif, date,idAgent, condationValid);
        System.out.println(message);
    }

    public static void deletePaymentForm(){
        System.out.println("Enter the id of payment to delete: ");
        int idPayment = scanner.nextInt();
        String message = paiementController.deletePaiement(idPayment);
        System.out.println(message);
    }

    public static void updatePaymentForm(){
        System.out.println("Enter the id of payment to update: ");
        int idPayment = scanner.nextInt();
        System.out.println("Enter type of payment: ");
        System.out.println("1 SALAIRE");
        System.out.println("2 PRIME");
        System.out.println("3 BONUS");
        System.out.println("4 INDMNITE");
        int option = scanner.nextInt();
        System.out.println("Enter montant: ");
        double montant = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter motif: ");
        String motif = scanner.nextLine();
        Date date = new Date();
        System.out.println("Enter agent id: ");
        int idAgent = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter 1 if condition is valid enter 0 if not: ");
        int num = scanner.nextInt();
        scanner.nextLine();
        boolean condationValid = (num == 1);
        String message = paiementController.updatePaiement(idPayment, option, montant, motif, date, idAgent, condationValid);
        System.out.println(message);
    }

    public static void getAllPaymentsAvrage(){
        agentController.displayAllPaymentsAvrage();
    }
}