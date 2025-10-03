package view.agent;

import java.util.Scanner;

public class AgentMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void agentMenu(){
        System.out.println("----welcome agent----");
        System.out.println("Enter number 1 to consult personal info");
        System.out.println("Enter number 2 to consult department");
        System.out.println("Enter number 3 to view full payment history");
        System.out.println("Enter number 4 to filter payments by type");
        System.out.println("Enter number 5 to sort payments by amount");
        System.out.println("Enter number 6 to sort payments by date");
        int option = sc.nextInt();
        switch (option){
            case 1:
                AgentView.showPersonalInfo();
                agentMenu();
                break;
            case 2:
                AgentView.showDepartment();
                agentMenu();
                break;
            case 3:
                AgentView.showPaymentHistory();
                agentMenu();
                break;
            case 4:
                AgentView.filterPaymentsByType();
                agentMenu();
                break;
            case 5:
                AgentView.sortPaymentsByAmount();
                agentMenu();
                break;
            case 6:
                AgentView.sortPaymentsByDate();
                agentMenu();
                break;
            default:
                System.out.println("invalid option");
        }
    }
}


