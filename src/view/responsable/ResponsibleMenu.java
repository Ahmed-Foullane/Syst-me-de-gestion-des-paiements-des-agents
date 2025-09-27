package view.responsable;

import java.util.Scanner;

public class ResponsibleMenu {
    private static final Scanner sc = new Scanner(System.in);

    public static void responsibleMenu(){
        System.out.println("----well come responsible----");
        System.out.println("enter number 1 to create agent: ");
        int option = sc.nextInt();
        switch (option){
            case 1:
                ResponsibleView.createAgentView();
                break;
        }
    }
}
