package view.auth;

import utils.BoldText;
import utils.ConsoleColors;

import java.util.Scanner;

public class AuthMenu {
    private static final Scanner scanner = new Scanner(System.in);
    public static void authMenu(){
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  ================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |"
                + ConsoleColors.YELLOW + BoldText.BOLD + "       WELCOME To AUTH MENU     "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " |================================|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + " | "
                + ConsoleColors.GREEN + BoldText.BOLD + "1. Login                       "
                + ConsoleColors.BLUE + BoldText.BOLD + "|" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + BoldText.BOLD + "  ================================" + ConsoleColors.RESET);

        int option = 0;
        try {
            option =  scanner.nextInt();
        }catch (Exception e){
            System.out.println("enter a valid number");
            scanner.nextLine();
            authMenu();
        }

        switch (option){
            case 1:
                LoginView.loginForm();
                break;
            default:
                System.out.println("invalid option");
                authMenu();
        }

    }
}
