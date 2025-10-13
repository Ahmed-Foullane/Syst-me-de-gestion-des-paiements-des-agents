package controller;

import Service.AgentService;
import Service.DepartementService;

import java.util.Optional;

import Storage.Data;
import models.Agent;

public class AgentController {
    private AgentService agentService;
    private DepartementService departementService;
    private Data data;

    public AgentController(AgentService agentService, DepartementService departementService, Data data){
        this.agentService = agentService;
        this.departementService = departementService;
        this.data = data;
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
            boolean success = agentService.create(nomDepartment, nom, prenom, email, motDepasse, option);
            return success ? "Agent created successfully" : "department not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String deleteAgent(int id){
        try {
            boolean success = agentService.delete(id);
            return success ? "agent deleted successfully": "id not found";
        }catch (Exception e){
            return "Error: " + e.getMessage();
        }
    }

    public Optional<Agent> getAgent(){
        try {
          return agentService.getById(data.getAgent().getIdAgent());
        }catch (Exception e){
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public String updateAgent(String nomDepartment, String nom, String prenom, String email, String motDepasse,int id,int option){
        try {
            return agentService.update(nomDepartment, nom, prenom, email, motDepasse, id, option);
        }catch (Exception e){
            return e.getMessage();
        }
    }


    public void displayAllPaymentsAvrage(){
        agentService.findAvrageSalaryBydepartment(1);
    }


}
