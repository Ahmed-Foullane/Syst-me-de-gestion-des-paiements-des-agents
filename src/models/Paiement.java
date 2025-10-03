package models;

import java.util.Date;

public class Paiement {
    private int idPaiement;
    private TypePaiement type;
    private double montant;
    private String motif;
    private Agent agent;
    private Date datePaiement;
    private boolean conditionValidee;
    private Agent initiator;

    public Paiement(int idPaiement, TypePaiement type, double montant, String motif, Agent agent, Date datePaiement, boolean conditionValidee) {
        this.idPaiement = idPaiement;
        this.type = type;
        this.montant = montant;
        this.motif = motif;
        this.agent = agent;
        this.datePaiement = datePaiement;
        this.conditionValidee = conditionValidee;
    }
    public Paiement(TypePaiement type, double montant, String motif, Agent agent, Date datePaiement, boolean conditionValidee) {
        this.type = type;
        this.montant = montant;
        this.motif = motif;
        this.agent = agent;
        this.datePaiement = datePaiement;
        this.conditionValidee = conditionValidee;
    }

    public int getIdPaiement() {
        return idPaiement;
    }

    public void setIdPaiement(int idPaiement) {
        this.idPaiement = idPaiement;
    }

    public String getType() {
        return type.getLabel();
    }

    public void setType(TypePaiement type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public Date getDatePaiement(){
        return this.datePaiement;
    }

    public void setDatePaiement(Date datePaiement){
        this.datePaiement = datePaiement;
    }

    public boolean getCondationValid(){
        return this.conditionValidee;
    }

    public void setConditionValidee(boolean conditionValidee){
        this.conditionValidee = conditionValidee;
    }

    public void setInitiator(Agent initiator){
        this.initiator = initiator;
    }

    public Agent getInitiator(){
        return this.initiator;
    }

    @Override
    public String toString() {
        return "Paiement{" +
                "idPaiement=" + idPaiement +
                ", type=" + type +
                ", montant=" + montant +
                ", motif='" + motif + '\'' +
                ", agent=" + agent +
                ", date paiement=" + datePaiement +
                ", condition validee=" + conditionValidee +
                ", initiator = " + initiator +
                '}';
    }
}
