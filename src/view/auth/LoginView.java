package view.auth;

import Storage.Data;
import config.ApplicationInitializer;
import controller.AuthController;

import java.util.Scanner;

public class LoginView {
    private static final Data data = Data.getInstance();
    private static final AuthController authController = ApplicationInitializer.getAuthController();
    private static final Scanner scanner = new Scanner(System.in);

    public static void loginForm(){
        System.out.println("--login form--");
        System.out.println("Enter your email: ");
        String email = scanner.nextLine();
        System.out.println("Enter you password: ");
        String password = scanner.nextLine();
        String message = authController.login(email, password);
        System.out.println(message);
        if (data.getAgent() == null){
            loginForm();
        }
    }
}
