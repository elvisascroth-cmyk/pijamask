package model;

public class Magasinier extends Employe {

    public Magasinier(int matricule, String nom, String prenom, double salaire) {
        super(matricule, nom, prenom, salaire);
    }

    public void receptionnerLivraison(String fournisseur, int quantite) {
        System.out.println("Livraison reçue de " + fournisseur + " : " + quantite + " unités");
    }

    public void mettreAJourStock(Produit produit, int quantite) {
        produit.ajouterStock(quantite);
        System.out.println("Stock mis à jour pour " + produit.getDesignation() + " : +" + quantite);
    }

    @Override
    public String afficherRole() { return "Magasinier"; }
}
