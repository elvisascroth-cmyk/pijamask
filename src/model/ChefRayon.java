package model;

public class ChefRayon extends Employe {
    private String rayonGere;

    public ChefRayon(int matricule, String nom, String prenom, double salaire, String rayonGere) {
        super(matricule, nom, prenom, salaire);
        this.rayonGere = rayonGere;
    }

    public void demanderReapprovisionnement(Produit produit) {
        System.out.println("Réapprovisionnement demandé pour : " + produit.getDesignation());
    }

    public void retirerProduitNonConforme(Produit produit) {
        System.out.println("Produit non conforme retiré : " + produit.getDesignation());
    }

    @Override
    public String afficherRole() { return "Chef de Rayon"; }

    public String getRayonGere() { return rayonGere; }
    public void setRayonGere(String rayonGere) { this.rayonGere = rayonGere; }
}
