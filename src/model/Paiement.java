package model;

import java.util.Date;

/**
 * Modèle de données représentant un paiement.
 * Les règles de gestion (validation du montant, calcul de la monnaie)
 * sont gérées par PaiementService.
 */
public class Paiement {
    public enum ModePaiement { ESPECES, CARTE_BANCAIRE, MOBILE_MONEY }

    private static int compteur = 1;
    private int numeroPaiement;
    private double montant;
    private ModePaiement modePaiement;
    private Date datePaiement;
    private Vente vente;
    private boolean valide;

    public Paiement(double montant, ModePaiement modePaiement, Vente vente) {
        this.numeroPaiement = compteur++;
        this.montant = montant;
        this.modePaiement = modePaiement;
        this.datePaiement = new Date();
        this.vente = vente;
        this.valide = false;
    }

    // --- Getters / Setters ---
    public int getNumeroPaiement() { return numeroPaiement; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }
    public Date getDatePaiement() { return datePaiement; }
    public Vente getVente() { return vente; }
    public boolean isValide() { return valide; }
    public void setValide(boolean valide) { this.valide = valide; }

    public static void resetCompteur() { compteur = 1; }

    public String getModePaiementString() {
        switch (modePaiement) {
            case ESPECES:       return "Espèces";
            case CARTE_BANCAIRE: return "Carte Bancaire";
            case MOBILE_MONEY:  return "Mobile Money";
            default:            return "Inconnu";
        }
    }

    @Override
    public String toString() {
        return String.format("PAIEMENT#%04d | %s | %.0f F CFA | %s",
                numeroPaiement, getModePaiementString(), montant,
                valide ? "VALIDE" : "EN ATTENTE");
    }
}
