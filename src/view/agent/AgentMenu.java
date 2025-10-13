package view.agent;

import com.sun.tools.javac.Main;
import utils.BoldText;
import utils.ConsoleColors;
import view.App;

import java.util.Scanner;

public class AgentMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void agentMenu(){
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  ================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |"
                + ConsoleColors.YELLOW + BoldText.BOLD + "       WELCOME AGENT MENU       "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |================================|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "1 Consult personal info        "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "2 Consult department           "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "3 View full payment history    "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "4 Filter payments by type      "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "5 Sort payments by amount      "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "6 Sort payments by date        "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "0 Exit                         "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  ================================" + ConsoleColors.RESET);


        int option = 0;
        try {
            option =  sc.nextInt();
        }catch (Exception e){
            System.out.println("enter a valid number");
            sc.nextLine();
            agentMenu();
        }
        switch (option){
            case 0:
                System.out.println("logged out");
                App.main(new String[0]);
                break;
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


