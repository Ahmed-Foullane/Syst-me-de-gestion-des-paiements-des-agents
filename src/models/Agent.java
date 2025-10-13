package models;

import java.util.ArrayList;

public class Agent extends Peronne {

    private int idAgent;
    private TypeAgent typeAgent;
    private Departement departement;
    private ArrayList<Paiement> paiements = new ArrayList<>();

    public Agent(String nom, String prenom, String email, String motDepasse, int idAgent, TypeAgent typeAgent, Departement departement){
        super(nom, prenom, email, motDepasse);
        this.idAgent = idAgent;
        this.typeAgent = typeAgent;
        this.departement = departement;
    }
    public Agent(String nom, String prenom, String email, String motDepasse, TypeAgent typeAgent, Departement departement) {
        super(nom, prenom, email, motDepasse);
        this.typeAgent = typeAgent;
        this.departement = departement;
    }
    public Agent(String nom, String prenom, String email, String motDepasse,int id, TypeAgent typeAgent) {
        super(nom, prenom, email, motDepasse);
        this.typeAgent = typeAgent;
        this.idAgent = id;
    }

    public int getIdAgent() {
        return idAgent;
    }

    public void setIdAgent(int idAgent) {
        this.idAgent = idAgent;
    }

    public String  getTypeAgent() {
        return typeAgent.getLabel();
    }

    public void setTypeAgent(TypeAgent typeAgent) {
        this.typeAgent = typeAgent;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public ArrayList<Paiement> getPaiements() {
        return paiements;
    }

    public void setPaiements(ArrayList<Paiement> paiements) {
        this.paiements = paiements;
    }

    @Override
    public String toString() {
        return "Agent{" +
                "idAgent=" + idAgent +
                ", typeAgent=" + typeAgent +
                ", departement=" + departement +
                ", paiements=" + paiements +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", motDepasse='" + motDepasse + '\'' +
                '}';
    }
}
