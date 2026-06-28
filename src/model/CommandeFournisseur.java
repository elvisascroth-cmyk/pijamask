package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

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

    public void ajouterProduit(Produit produit, int quantite) {
        if (!listeProduits.contains(produit)) listeProduits.add(produit);
        quantitesCommandees.put(produit.getReference(), quantite);
    }

    public void confirmerCommande() { this.etatCommande = EtatCommande.CONFIRMEE; }

    public void receptionnerCommande() {
        for (Produit p : listeProduits) {
            int qte = quantitesCommandees.getOrDefault(p.getReference(), 0);
            p.ajouterStock(qte);
        }
        this.etatCommande = EtatCommande.LIVREE;
    }

    public void annulerCommande() { this.etatCommande = EtatCommande.ANNULEE; }

    public double calculerMontantTotal() {
        double total = 0;
        for (Produit p : listeProduits) {
            int qte = quantitesCommandees.getOrDefault(p.getReference(), 0);
            total += p.getPrixAchat() * qte;
        }
        return total;
    }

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
        return String.format("CMD#%04d | %s | Fourn: %-15s | %d articles | %.0f F CFA | %s",
                numeroCommande,
                new java.text.SimpleDateFormat("dd/MM/yyyy").format(date),
                fournisseur.getNom(), listeProduits.size(),
                calculerMontantTotal(), etatCommande.name());
    }
}
