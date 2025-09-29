package view.responsable;

import config.AppConfig;
import controller.AgentController;
import java.util.Optional;
import java.util.Scanner;
import models.Agent;

public class ResponsibleView {
    private static final AgentController agentController = AppConfig.getAgentController();
    private static final Scanner scanner = new Scanner(System.in);

    static void createAgentForm(){
        System.out.println("----Enter agent info----");
        System.out.println("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.println("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.println("Enter email: ");
        String email = scanner.nextLine();
        System.out.println("Enter password: ");
        String password = scanner.nextLine();
        System.out.println("Enter the agent type");
        System.out.println("1 OUVRIER");
        System.out.println("2 STAGIER");
        System.out.println("Enter your option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter name of department: ");
        String departmentName = scanner.nextLine();
        String message = agentController.createAgent(departmentName, firstName, lastName, email, password, option);
        System.out.println(message);
    }

    public static void deleteAgentForm(){
        System.out.println("Enter the id of agent to delete: ");
        int id = scanner.nextInt();
        String message = agentController.deleteAgent(id);
        System.out.println(message);
    }

    public static void searchAgentByIdForm(){
        System.out.println("Enter the id of agent to display his profile: ");
        int id = scanner.nextInt();
        Optional<Agent> agent = agentController.getAgentById(id);
        if (agent.isPresent()){
            System.out.println(agent.get());
        }else{
            System.out.println("there's no agent with this id");
        }
    }

    public static void updateAgentForm(){
        System.out.println("Enter the id of agent to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Optional<Agent> agent = agentController.getAgentById(id);
        if (agent.isPresent()){
            System.out.println(agent.get());
            System.out.println("enter new agent department name: ");
            String departmentName = scanner.nextLine();
            System.out.println("Enter new agent first name: ");
            String firstName = scanner.nextLine();
            System.out.println("Enter new agent last name: ");
            String lastName = scanner.nextLine();
            System.out.println("Enter new agent email: ");
            String email = scanner.nextLine();
            System.out.println("Enter new agent password: ");
            String password = scanner.nextLine();
            System.out.println("Enter the agent type: ");
            System.out.println("1 OUVRIER");
            System.out.println("2 STAGIER");
            System.out.println("Enter your option: ");
            int option = scanner.nextInt();
            scanner.nextLine();
            String message = agentController.updateAgent(departmentName, firstName, lastName, email, password, id, option);
            System.out.println(message);
        }else{
            System.out.println("there's no agent with this id");
        }

    }
}