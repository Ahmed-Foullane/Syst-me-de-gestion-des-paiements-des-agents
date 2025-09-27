package controller;

import Service.AgentService;
import Service.DepartementService;
import models.Agent;
import models.Departement;
import models.TypeAgent;

import java.util.Optional;

public class AgentController {
    private AgentService agentService;
    private DepartementService departementService;

    public AgentController(){
        this.agentService = new AgentService();
        this.departementService = new DepartementService();
    }

    public String createAgent(String nomDepartment, String nom, String prenom, String email, String motDepasse, int option) {
        try {
            boolean success = agentService.createAgent(nomDepartment, nom, prenom, email, motDepasse, option);
            return success ? "Agent created successfully" : "department not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

}
