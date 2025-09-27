package controller;

import Service.AgentService;
import Service.DepartementService;

public class AgentController {
    private AgentService agentService;
    private DepartementService departementService;

    public AgentController(){
        agentService = new AgentService();
        departementService = new DepartementService();
    }

    public String createResponsable(String nomDepartment, String nom, String prenom, String email, String motDepasse) {
        try {
            boolean success = agentService.create(nomDepartment, nom, prenom, email, motDepasse);
            return success ? "Agent created successfully" : "department not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String createAgent(String nomDepartment, String nom, String prenom, String email, String motDepasse, int option){
        try {
            boolean success = agentService.createAgent(nomDepartment, nom, prenom, email, motDepasse, option);
            return success ? "Agent created successfully" : "department not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

}
