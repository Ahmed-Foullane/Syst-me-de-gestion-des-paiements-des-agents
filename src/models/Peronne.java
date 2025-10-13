package models;

abstract class Peronne {
    protected String nom;
    protected String prenom;
    protected String email;
    protected String motDepasse;

    public Peronne(String nom, String prenom, String email, String motDepasse){
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDepasse = motDepasse;

    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDepasse() {
        return motDepasse;
    }

    public void setMotDepasse(String motDepasse) {
        this.motDepasse = motDepasse;
    }

    @Override
    public String toString() {
        return "Peronne{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", motDepasse='" + motDepasse + '\'' +
                '}';
    }
}
