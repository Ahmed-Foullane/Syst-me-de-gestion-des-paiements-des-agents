package models;

public enum TypePaiement {
    SALAIRE("SALAIRE"),
    PRIME("PRIME"),
    BONUS("BONUS"),
    INDMNITE("INDMNITE");

    private final String label; // string representation
    TypePaiement(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
