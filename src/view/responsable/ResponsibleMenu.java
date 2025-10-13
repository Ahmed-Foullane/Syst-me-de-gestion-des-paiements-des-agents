package view.responsable;

import utils.BoldText;
import utils.ConsoleColors;
import view.App;

import java.util.Scanner;

public class ResponsibleMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void responsibleMenu(){
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  =======================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |"
                + ConsoleColors.YELLOW + BoldText.BOLD + "       WELCOME RESPONSIBLE MENU       "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |====================================|" + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "1 Create agent                       "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "2 Delete agent                       "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "3 Display agent profile               "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "4 Update agent                        "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "5 Create payment                      "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "6 Delete payment                      "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "7 Update payment                      "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "0 Exit                               "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  =======================================" + ConsoleColors.RESET);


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
            case 8:
                ResponsibleView.getAllPaymentsAvrage();
                System.out.println("payments");
                break;
            default:
                System.out.println("invalid option");
                break;
        }
    }
}
