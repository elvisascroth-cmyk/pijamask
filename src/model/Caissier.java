package model;

public class Caissier extends Employe {
    private int numeroCaisse;
    private boolean casseOuverte;

    public Caissier(int matricule, String nom, String prenom, double salaire, int numeroCaisse) {
        super(matricule, nom, prenom, salaire);
        this.numeroCaisse = numeroCaisse;
        this.casseOuverte = false;
    }

    public void ouvrirCaisse() {
        this.casseOuverte = true;
        System.out.println("Caisse " + numeroCaisse + " ouverte par " + prenom + " " + nom);
    }

    public void effectuerVente() {
        if (!casseOuverte) ouvrirCaisse();
        System.out.println("Vente en cours sur caisse " + numeroCaisse);
    }

    public void encaisserPaiement(double montant) {
        System.out.println("Paiement de " + montant + " F CFA encaissé sur caisse " + numeroCaisse);
    }

    @Override
    public String afficherRole() { return "Caissier"; }

    public int getNumeroCaisse() { return numeroCaisse; }
    public void setNumeroCaisse(int numeroCaisse) { this.numeroCaisse = numeroCaisse; }
    public boolean isCasseOuverte() { return casseOuverte; }
}
