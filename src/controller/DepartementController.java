package controller;

import Service.DepartementService;
import validation.DepartementValdation;

public class DepartementController {
    private final DepartementService departementService;


    public DepartementController() {
        this.departementService = new DepartementService();
    }

    public String createDepartement(String nom) {
        try {
            DepartementValdation.validateName(nom);
            departementService.create(nom.trim());
            return "Department created successfully";
        } catch (IllegalArgumentException e) {
            return "Validation error: " + e.getMessage();
        } catch (Exception e) {
            return "Error while creating department: " + e.getMessage();
        }
    }

    public String deletDepartement(String nom){
        try {
           if (departementService.delete(nom)) {
               return "department deleted successfully";
           }else {
               return "the name of department not found";
           }
        }catch (Exception e){
            return "Error while deleting department: " + e.getMessage();
        }

    }

}