package controller;

import Service.DepartementService;
import models.Departement;
import validation.DepartementValdation;

import java.util.Optional;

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

    public String getDepartmentNom(String nom){
        try {
            Optional<Departement> department = departementService.getByNom(nom.trim());
            if (department.isPresent()){
                return "department found" + department;
            }else {
                return "no department found with this name";
            }
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public String updateDepartment(String nom, String newNom){
        try {
           if (departementService.update(nom.trim(), newNom)){
            return "department updated successfully";
           }else{
               return "department not found";
           }
        }catch (Exception e){
            return e.getMessage();
        }
    }

}