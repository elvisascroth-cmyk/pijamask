package model;

import java.util.ArrayList;

public class Rayon {
    private static int compteur = 1;
    private int codeRayon;
    private String nomRayon;
    private ChefRayon responsable;
    private ArrayList<Produit> listeProduits;

    public Rayon(String nomRayon, ChefRayon responsable) {
        this.codeRayon = compteur++;
        this.nomRayon = nomRayon;
        this.responsable = responsable;
        this.listeProduits = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit) {
        if (!listeProduits.contains(produit)) {
            listeProduits.add(produit);
            produit.setRayon(nomRayon);
        }
    }

    public void retirerProduit(Produit produit) {
        listeProduits.remove(produit);
        produit.setRayon("Non affecte");
    }

    public Produit rechercherProduit(String designation) {
        for (Produit p : listeProduits) {
            if (p.getDesignation().toLowerCase().contains(designation.toLowerCase())) return p;
        }
        return null;
    }

    public void afficherProduits() {
        System.out.println("=== Rayon : " + nomRayon + " ===");
        for (Produit p : listeProduits) System.out.println(p);
    }

    public double calculerValeurStock() {
        double valeur = 0;
        for (Produit p : listeProduits) valeur += p.getPrixVente() * p.getQuantiteStock();
        return valeur;
    }

    public int getCodeRayon() { return codeRayon; }
    public String getNomRayon() { return nomRayon; }
    public void setNomRayon(String nomRayon) { this.nomRayon = nomRayon; }
    public ChefRayon getResponsable() { return responsable; }
    public void setResponsable(ChefRayon responsable) { this.responsable = responsable; }
    public ArrayList<Produit> getListeProduits() { return listeProduits; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        String resp = responsable != null ? responsable.getPrenom() + " " + responsable.getNom() : "Aucun";
        return String.format("RAYON#%02d | %-20s | Responsable: %-20s | %d produits | Valeur: %.0f F CFA",
                codeRayon, nomRayon, resp, listeProduits.size(), calculerValeurStock());
    }
}
