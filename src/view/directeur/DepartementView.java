package view.directeur;


import controller.AgentController;
import controller.DepartementController;

import java.util.Scanner;

public class DepartementView {
    private static final DepartementController departementController = new DepartementController();
    private static final AgentController agentController = new AgentController();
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
    }

    public static void  searchDepartmentByNameForm(){
        System.out.println("enter the name of the department to search: ");
        String nom = scanner.nextLine();
        String message = departementController.getDepartmentNom(nom);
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

    public static void createAgentForm(){
        System.out.println("----enter agent info----");
        System.out.println("enter first name: ");
        String firstName = scanner.nextLine();
        System.out.println("enter last name: ");
        String lastName = scanner.nextLine();
        System.out.println("enter email: ");
        String email = scanner.nextLine();
        System.out.println("enter password: ");
        String password = scanner.nextLine();
        System.out.println("chose the type of agent enter \n1 DIRECTED \n2 RESPONSIBLE \n3 OUVRIER \n4 STAGIAIRE");
        int agentType = scanner.nextInt();
        scanner.nextLine();
        System.out.println("enter name of department: ");
        String departmentName = scanner.nextLine();
        agentController.createAgent(departmentName, firstName, lastName, email, password, agentType);
    }


}