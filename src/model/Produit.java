package model;

public class Produit {
    protected int reference;
    protected String designation;
    protected double prixAchat;
    protected double prixVente;
    protected int quantiteStock;
    protected String categorie;
    protected String rayon;

    public Produit(int reference, String designation, double prixAchat, double prixVente, int quantiteStock) {
        this.reference = reference;
        this.designation = designation;
        this.prixAchat = prixAchat;
        this.prixVente = prixVente;
        this.quantiteStock = quantiteStock;
        this.categorie = "General";
        this.rayon = "Non affecte";
    }

    public void ajouterStock(int quantite) {
        if (quantite > 0) {
            this.quantiteStock += quantite;
        }
    }

    public boolean retirerStock(int quantite) {
        if (quantite > 0 && this.quantiteStock >= quantite) {
            this.quantiteStock -= quantite;
            return true;
        }
        return false;
    }

    public void modifierPrix(double nouveauPrixAchat, double nouveauPrixVente) {
        if (nouveauPrixAchat > 0) this.prixAchat = nouveauPrixAchat;
        if (nouveauPrixVente > 0) this.prixVente = nouveauPrixVente;
    }

    public double calculerMarge() {
        return prixVente - prixAchat;
    }

    public int getReference() { return reference; }
    public void setReference(int reference) { this.reference = reference; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public double getPrixAchat() { return prixAchat; }
    public void setPrixAchat(double prixAchat) { this.prixAchat = prixAchat; }
    public double getPrixVente() { return prixVente; }
    public void setPrixVente(double prixVente) { this.prixVente = prixVente; }
    public int getQuantiteStock() { return quantiteStock; }
    public void setQuantiteStock(int quantiteStock) { this.quantiteStock = quantiteStock; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public String getRayon() { return rayon; }
    public void setRayon(String rayon) { this.rayon = rayon; }

    @Override
    public String toString() {
        return String.format("REF:%04d | %-20s | PA:%.0f F | PV:%.0f F | QTE:%d",
                reference, designation, prixAchat, prixVente, quantiteStock);
    }
}
