package models;

import java.util.HashSet;

public class Departement {
    private int idDepartement;
    private String nom;
    private Agent responsable;
    private HashSet<Agent> agents = new HashSet<>();

    public Departement(int idDepartement, String nom, Agent responsable){
        this.nom = nom;
        this.idDepartement = idDepartement;
        this.responsable = responsable;
    }

    public Departement(String nom){
        this.nom = nom;
    }
    public Departement(String nom, int idDepartement){
        this.nom = nom;
        this.idDepartement = idDepartement;
    }



    public int getIdDepartement() {
        return idDepartement;
    }

    public void setIdDepartement(int idDepartement) {
        this.idDepartement = idDepartement;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Agent getResponsable() {
        return responsable;
    }

    public void setResponsable(Agent responsable) {
        this.responsable = responsable;
    }

    public HashSet<Agent> getAgents() {
        return agents;
    }

    public void setAgents(HashSet<Agent> agents) {
        this.agents = agents;
    }

    @Override
    public String toString() {
        return "Departement{" +
                "idDepartement=" + idDepartement +
                ", nom='" + nom + '\'' +
                ", responsable=" + responsable +
                ", agents=" + agents +
                '}';
    }
}
