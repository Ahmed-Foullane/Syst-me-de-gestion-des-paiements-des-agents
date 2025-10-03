package view.directeur;

import view.App;

import java.util.Scanner;

public class DirecteurMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void directeurMenu(){
        System.out.println( "---------------well Comme Directeur-------------");
        System.out.println("-----------Select your choice---------");
        System.out.println("Enter Number 1 to create new department: ");
        System.out.println("Enter Number 2 to delete department: ");
        System.out.println("Enter Number 3 to search for department: ");
        System.out.println("Enter Number 4 to update department name: ");
        System.out.println("Enter Number 5 to create responsible: ");
        System.out.println("Enter number 6 to change department responsible: ");
        System.out.println("Enter number 7 to creat payment for you or responsible: ");
        System.out.println("Enter number 8 to delete payment: ");
        System.out.println("Enter number 9 to update payment: ");
        System.out.println("Enter number 0 to exit:");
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
