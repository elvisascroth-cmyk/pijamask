package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Modèle de données représentant une commande fournisseur.
 * Les règles de gestion (confirmation, réception, annulation, calcul montant)
 * sont gérées par CommandeService.
 */
public class CommandeFournisseur {
    public enum EtatCommande { EN_ATTENTE, CONFIRMEE, LIVREE, ANNULEE }

    private static int compteur = 1;
    private int numeroCommande;
    private Date date;
    private Fournisseur fournisseur;
    private ArrayList<Produit> listeProduits;
    private Map<Integer, Integer> quantitesCommandees;
    private EtatCommande etatCommande;

    public CommandeFournisseur(Fournisseur fournisseur) {
        this.numeroCommande = compteur++;
        this.date = new Date();
        this.fournisseur = fournisseur;
        this.listeProduits = new ArrayList<>();
        this.quantitesCommandees = new HashMap<>();
        this.etatCommande = EtatCommande.EN_ATTENTE;
    }

    /** Ajouter un produit à la commande (données uniquement). */
    public void ajouterProduit(Produit produit, int quantite) {
        if (!listeProduits.contains(produit)) listeProduits.add(produit);
        quantitesCommandees.put(produit.getReference(), quantite);
    }

    // --- Getters / Setters ---
    public int getNumeroCommande() { return numeroCommande; }
    public Date getDate() { return date; }
    public Fournisseur getFournisseur() { return fournisseur; }
    public ArrayList<Produit> getListeProduits() { return listeProduits; }
    public Map<Integer, Integer> getQuantitesCommandees() { return quantitesCommandees; }
    public EtatCommande getEtatCommande() { return etatCommande; }
    public void setEtatCommande(EtatCommande etatCommande) { this.etatCommande = etatCommande; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        return String.format("CMD#%04d | %s | Fourn: %-15s | %d articles | %s",
                numeroCommande,
                new java.text.SimpleDateFormat("dd/MM/yyyy").format(date),
                fournisseur.getNom(), listeProduits.size(),
                etatCommande.name());
    }
}
