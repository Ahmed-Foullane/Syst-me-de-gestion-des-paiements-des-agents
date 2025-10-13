package view.directeur;


import config.ApplicationInitializer;
import controller.AgentController;
import controller.DepartementController;
import controller.PaiementController;

import java.util.Date;
import java.util.Scanner;

public class DirecteurView {
    private static final DepartementController departementController = ApplicationInitializer.getDepartementController();
    private static final AgentController agentController = ApplicationInitializer.getAgentController();
    private static final PaiementController paiementController = ApplicationInitializer.getPaiementController();

    private static final Scanner scanner = new Scanner(System.in);

    public static void createDepartmentForm(){
        System.out.print("Enter the name of the department: ");
        String nom = scanner.nextLine();
        String message = departementController.createDepartement(nom);
        System.out.println(message);
        if (!message.equals("Department created successfully")){
            createDepartmentForm();
        }
    }

    public static void deleteDepartmentForm(){
        System.out.println("Enter the name of the department to delete: ");
        String nom = scanner.nextLine();
        String message = departementController.deletDepartement(nom);
        System.out.println(message);
        if (!message.equals("department deleted successfully")){
            deleteDepartmentForm();
        }
    }

    public static void  searchDepartmentByNameForm(){
        System.out.println("enter the name of the department to search: ");
        String nom = scanner.nextLine();
        String message = departementController.getDepartmentByNom(nom);
        System.out.println(message);
    }

    public static void updateDepartmentForm(){
        System.out.println("enter the name of department to update: ");
        String nom = scanner.nextLine();
        System.out.println("enter the new name of the department: ");
        String newNom = scanner.nextLine();
        String message = departementController.updateDepartment(nom, newNom);
        System.out.println(message);
    }

    public static void createResponsableForm(){
        System.out.println("----enter agent info----");
        System.out.println("enter first name: ");
        String firstName = scanner.nextLine();
        System.out.println("enter last name: ");
        String lastName = scanner.nextLine();
        System.out.println("enter email: ");
        String email = scanner.nextLine();
        System.out.println("enter password: ");
        String password = scanner.nextLine();
        System.out.println("enter name of department: ");
        String departmentName = scanner.nextLine();
        String message = agentController.createResponsable(departmentName, firstName, lastName, email, password);
        System.out.println(message);
    }

    public static void changeResponsible(){
        System.out.println("Enter department name");
        String departmentName = scanner.nextLine();
        System.out.println("Enter the agent id of the new responsible");
        int agentId = scanner.nextInt();
        String message = departementController.changeResponsibleOfDepartment(agentId, departmentName);
        System.out.println(message);
    }

    public static void createPaymentForm(){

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
        String message = paiementController.createPaiement(option, montane, motif, date,idAgent, condationValid);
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

}