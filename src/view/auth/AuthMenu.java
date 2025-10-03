package view.auth;

import java.util.Scanner;

public class AuthMenu {
    private static final Scanner scanner = new Scanner(System.in);
    public static void authMenu(){
        System.out.println("--well come to auth menu--");
        System.out.println("Enter number 1 to login: ");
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
