package view.directeur;

import utils.BoldText;
import utils.ConsoleColors;
import view.App;

import java.util.Scanner;

public class DirecteurMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void directeurMenu(){
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  =======================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  |"
                + ConsoleColors.YELLOW + BoldText.BOLD + "        WELCOME DIRECTEUR MENU        "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |=======================================|" + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "1 Create new department             "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "2 Delete department                 "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "3 Search for department             "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "4 Update department name            "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "5 Create responsible                "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "6 Change department responsible     "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "7 Create payment for you/responsible"
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "| "
                + ConsoleColors.GREEN + BoldText.BOLD + "8 Delete payment                     "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "| "
                + ConsoleColors.GREEN + BoldText.BOLD + "9 Update payment                     "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "| "
                + ConsoleColors.GREEN + BoldText.BOLD + "0 Exit                               "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  =======================================" + ConsoleColors.RESET);

        int option = 0;
        try {
        option =  sc.nextInt();
        }catch (Exception e){
            System.out.println("enter a valid number");
            sc.nextLine();
            directeurMenu();
        }
        switch (option){
            case 0:
                System.out.println("loged out");
                App.main(new String[0]);
            case 1:
                DirecteurView.createDepartmentForm();
                directeurMenu();
                break;
            case 2:
                DirecteurView.deleteDepartmentForm();
                directeurMenu();
                break;
            case 3:
                DirecteurView.searchDepartmentByNameForm();
                directeurMenu();
                break;
            case 4:
                DirecteurView.updateDepartmentForm();
                directeurMenu();
                break;
            case 5:
                DirecteurView.createResponsableForm();
                directeurMenu();
                break;
            case 6:
                DirecteurView.changeResponsible();
                directeurMenu();
                break;
            case 7:
                DirecteurView.createPaymentForm();
                directeurMenu();
            case 8:
                DirecteurView.deletePaymentForm();
                directeurMenu();
            case 9:
                DirecteurView.updatePaymentForm();
                directeurMenu();
            default:
                System.out.println("invalid option");
                break;
        }
    }
}
