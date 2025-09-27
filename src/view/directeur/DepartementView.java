package view.directeur;


import controller.DepartementController;
import utils.ConsoleColors;

import java.util.Scanner;

public class DepartementView {
    private static final DepartementController departementController = new DepartementController();
     private static final Scanner scanner = new Scanner(System.in);

    public static void createDepartmentForm(){
        System.out.print("Enter the name of the department: ");
        String nom = scanner.nextLine();
        String message = departementController.createDepartement(nom);
        System.out.println(message);
        if (!message.equals("Department created successfully")){
            createDepartmentForm();
        }
    }

    public static void deleteDepartmentForm(){
        System.out.println("Enter the name of the department to delete: ");
        String nom = scanner.nextLine();
        String message = departementController.deletDepartement(nom);
        System.out.println(message);
    }

    public static void  searchDepartmentByNameForm(){
        System.out.println("enter the name of the department to search: ");
        String nom = scanner.nextLine();
        String message = departementController.getDepartmentNom(nom);
        System.out.println(message);
    }

    public static void updateDepartment(){
        System.out.println("enter the name of department to update: ");
        String nom = scanner.nextLine();
        System.out.println("enter the new name of the department: ");
        String newNom = scanner.nextLine();
        String message = departementController.updateDepartment(nom, newNom);
        System.out.println(message);
    }


}