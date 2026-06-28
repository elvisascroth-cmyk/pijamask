package model;

public abstract class Employe {
    protected int matricule;
    protected String nom;
    protected String prenom;
    protected double salaire;

    public Employe(int matricule, String nom, String prenom, double salaire) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
    }

    public void afficherInformations() {
        System.out.println("Matricule: " + matricule + " | " + prenom + " " + nom +
                " | Salaire: " + salaire + " F CFA | Role: " + afficherRole());
    }

    public double calculerPrime() {
        return salaire * 0.10; // Prime de base 10%
    }

    public abstract String afficherRole();

    public int getMatricule() { return matricule; }
    public void setMatricule(int matricule) { this.matricule = matricule; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public double getSalaire() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    @Override
    public String toString() {
        return String.format("MAT:%04d | %-15s %-15s | %-15s | %.0f F CFA",
                matricule, prenom, nom, afficherRole(), salaire);
    }
}
