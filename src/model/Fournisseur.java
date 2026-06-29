package model;

import java.util.ArrayList;

public class Fournisseur {
    private static int compteur = 1;
    private int code;
    private String nom;
    private String telephone;
    private String adresse;
    private ArrayList<Produit> produitsFournis;

    public Fournisseur(String nom, String telephone, String adresse) {
        this.code = compteur++;
        this.nom = nom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.produitsFournis = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit) {
        if (!produitsFournis.contains(produit)) produitsFournis.add(produit);
    }

    public void afficher() {
        System.out.println("Fournisseur #" + code + " | " + nom + " | Tel: " + telephone + " | Adresse: " + adresse);
    }

    public int getCode() { return code; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public ArrayList<Produit> getProduitsFournis() { return produitsFournis; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        return String.format("FOUR#%03d | %-20s | Tel: %-15s | %s", code, nom, telephone, adresse);
    }
}
