package controller;

import Service.DepartementService;
import java.util.Optional;
import models.Departement;
import validation.DepartementValdation;

public class DepartementController {
    private final DepartementService departementService;

    public DepartementController(DepartementService departementService) {
        this.departementService = departementService;
    }

    public String createDepartement(String nom) {
        try {
            DepartementValdation.validateName(nom);
            departementService.create(nom.trim());
            return "Department created successfully";
        } catch (IllegalArgumentException e) {
            return "Validation error: " + e.getMessage();
        } catch (Exception e) {
            return e.getMessage();
        }
    }


    public String deletDepartement(String nom){
        try {
            DepartementValdation.validateName(nom);
           boolean success = departementService.delete(nom);
           return success ? "department deleted successfully": "the name of department not found";
        } catch (Exception e){
            return e.getMessage();
        }
    }

    public String getDepartmentByNom(String nom){
        try {
            DepartementValdation.validateName(nom);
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
           boolean success = departementService.update(nom.trim(), newNom);
           return  success ? "department updated successfully": "department not found";
        }catch (Exception e){
            return e.getMessage();
        }
    }

    public String changeResponsibleOfDepartment(int idNewResponsible, String nomDepartment){
        try {
          departementService.changeDepartmentResponsible(idNewResponsible, nomDepartment);
          return "responsible set successfully";

        }catch (Exception e){
            return e.getMessage();
        }
    }

}