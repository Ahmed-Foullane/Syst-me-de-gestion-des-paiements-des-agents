package view.responsable;

import view.App;

import java.util.Scanner;

public class ResponsibleMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void responsibleMenu(){
        System.out.println("----well come responsible----");
        System.out.println("Enter number 1 to create agent: ");
        System.out.println("Enter number 2 to delete agent: ");
        System.out.println("Enter number 3 to display agent profile: ");
        System.out.println("Enter number 4 to update agent: ");
        System.out.println("Enter number 5 to create payment: ");
        System.out.println("Enter number 6 to delete payment: ");
        System.out.println("Enter number 7 to update payment: ");
        System.out.println("Enter number 0 to exit: ");
        int option = 0;
        try {
            option =  sc.nextInt();
        }catch (Exception e){
            System.out.println("enter a valid number");
            sc.nextLine();
            responsibleMenu();
        }
        switch (option){
            case 0:
                System.out.println("loged out");
                App.main(new String[0]);
                break;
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
                break;
            case 5:
                ResponsibleView.createPaymentForm();
                responsibleMenu();
                break;
            case 6:
                ResponsibleView.deletePaymentForm();
                responsibleMenu();
                break;
            case 7:
                ResponsibleView.updatePaymentForm();
                responsibleMenu();
                break;
            default:
                System.out.println("invalid option");
                break;
        }
    }
}
