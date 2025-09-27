package view.directeur;

import java.util.Scanner;

public class DirecteurMenu {
    private static Scanner sc = new Scanner(System.in);
//    LIME_GREEN
    public static void directeurMenu(){
        System.out.println( "---------------well Comme-------------");
        System.out.println("-----------Select your choice---------");
        System.out.println("Enter Number 1 to create new department: ");
        System.out.println("Enter Number 2 to delete department: ");
        System.out.println("Enter Number 3 to search for department: ");
        int option = sc.nextInt();
        switch (option){
            case 1:
                DepartementView.createDepartmentForm();
                directeurMenu();
                break;
            case 2:
                DepartementView.deleteDepartmentForm();
                directeurMenu();
                break;
            case 3:
                DepartementView.searchDepartmentByNameForm();
                directeurMenu();
                break;
            default:
                System.out.println("invalid option");
                break;
        }
    }



}
