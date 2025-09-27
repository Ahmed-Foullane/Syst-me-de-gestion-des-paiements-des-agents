package view.responsable;

import controller.AgentController;

import java.util.Scanner;

public class ResponsibleView {
    private static final AgentController agentController = new AgentController();
    private static final Scanner scanner = new Scanner(System.in);

    static void createAgentView(){
        System.out.println("----enter agent info----");
        System.out.println("enter first name: ");
        String firstName = scanner.nextLine();
        System.out.println("enter last name: ");
        String lastName = scanner.nextLine();
        System.out.println("enter email: ");
        String email = scanner.nextLine();
        System.out.println("enter password: ");
        String password = scanner.nextLine();
        System.out.println("enter the agent type");
        System.out.println("1 OUVRIER");
        System.out.println("2 STAGIER");
        System.out.println("enter your option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        System.out.println("enter name of department: ");
        String departmentName = scanner.nextLine();
        String message = agentController.createAgent(departmentName, firstName, lastName, email, password, option);
        System.out.println(message);
    }
}