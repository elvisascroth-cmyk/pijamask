package model;

import java.util.ArrayList;

/**
 * Modèle de données représentant un rayon du supermarché.
 * Les règles de gestion (calcul de la valeur du stock)
 * sont gérées par RapportService.
 */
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

    /** Affecte un produit à ce rayon (met à jour le libellé du rayon sur le produit). */
    public void ajouterProduit(Produit produit) {
        if (!listeProduits.contains(produit)) {
            listeProduits.add(produit);
            produit.setRayon(nomRayon);
        }
    }

    /** Retire un produit de ce rayon. */
    public void retirerProduit(Produit produit) {
        listeProduits.remove(produit);
        produit.setRayon("Non affecte");
    }

    /** Recherche un produit par désignation dans ce rayon. */
    public Produit rechercherProduit(String designation) {
        for (Produit p : listeProduits)
            if (p.getDesignation().toLowerCase().contains(designation.toLowerCase())) return p;
        return null;
    }

    // --- Getters / Setters ---
    public int getCodeRayon() { return codeRayon; }
    public String getNomRayon() { return nomRayon; }
    public void setNomRayon(String nomRayon) { this.nomRayon = nomRayon; }
    public ChefRayon getResponsable() { return responsable; }
    public void setResponsable(ChefRayon responsable) { this.responsable = responsable; }
    public ArrayList<Produit> getListeProduits() { return listeProduits; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        String resp = responsable != null
                ? responsable.getPrenom() + " " + responsable.getNom() : "Aucun";
        return String.format("RAYON#%02d | %-20s | Responsable: %-20s | %d produits",
                codeRayon, nomRayon, resp, listeProduits.size());
    }
}
