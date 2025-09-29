package view.responsable;

import java.util.Scanner;

public class ResponsibleMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void responsibleMenu(){
        System.out.println("----well come responsible----");
        System.out.println("Enter number 1 to create agent: ");
        System.out.println("Enter number 2 to delete agent: ");
        System.out.println("Enter number 3 to display agent profile: ");
        System.out.println("Enter number 4 to update agent: ");
        int option = sc.nextInt();
        switch (option){
            case 1:
                ResponsibleView.createAgentForm();
                responsibleMenu();
                break;
            case 2:
                ResponsibleView.deleteAgentForm();
                responsibleMenu();
                break;
            case 3:
                ResponsibleView.searchAgentByIdForm();
                responsibleMenu();
                break;
            case 4:
                ResponsibleView.updateAgentForm();
                responsibleMenu();
            default:
                System.out.println("invalid option");
                break;
        }
    }
}
