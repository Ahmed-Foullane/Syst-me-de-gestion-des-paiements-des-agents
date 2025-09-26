package models;

public enum TypeAgent {
    OUVRIER("OUVRIER"),
    RESPONSABLE_DEPARTEMENT("RESPONSABLE_DEPARTEMENT"),
    DIRECTEUR("DIRECTEUR"),
    STAGIAIRE("STAGIAIRE");

    private final String label; // string representation

    TypeAgent(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }


}

