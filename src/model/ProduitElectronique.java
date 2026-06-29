package model;

public class ProduitElectronique extends Produit {
    private String marque;
    private int garantie; // en mois

    public ProduitElectronique(int reference, String designation, double prixAchat, double prixVente,
                                int quantiteStock, String marque, int garantie) {
        super(reference, designation, prixAchat, prixVente, quantiteStock);
        this.marque = marque;
        this.garantie = garantie;
        this.categorie = "Electronique";
    }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public int getGarantie() { return garantie; }
    public void setGarantie(int garantie) { this.garantie = garantie; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | ELEC | Marque:%s | Garantie:%d mois", marque, garantie);
    }
}
