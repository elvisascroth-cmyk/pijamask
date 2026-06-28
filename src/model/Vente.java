package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Vente {
    private static int compteur = 1;
    private int numeroVente;
    private Date date;
    private Client client;
    private Caissier caissier;
    private ArrayList<Produit> panier;
    private Map<Integer, Integer> quantites; // referenceProduct -> quantite
    private boolean validee;

    public Vente(Client client, Caissier caissier) {
        this.numeroVente = compteur++;
        this.date = new Date();
        this.client = client;
        this.caissier = caissier;
        this.panier = new ArrayList<>();
        this.quantites = new HashMap<>();
        this.validee = false;
    }

    public void ajouterProduit(Produit produit, int quantite) {
        if (!panier.contains(produit)) {
            panier.add(produit);
            quantites.put(produit.getReference(), quantite);
        } else {
            // Accumuler la quantité si le produit est déjà dans le panier
            int existant = quantites.getOrDefault(produit.getReference(), 0);
            quantites.put(produit.getReference(), existant + quantite);
        }
    }

    public void supprimerProduit(Produit produit) {
        panier.remove(produit);
        quantites.remove(produit.getReference());
    }

    public double calculerTotal() {
        double total = 0;
        for (Produit p : panier) {
            int qte = quantites.getOrDefault(p.getReference(), 1);
            total += p.getPrixVente() * qte;
        }
        return total;
    }

    public boolean validerVente() {
        if (validee) return false; // Garde contre la double-validation
        for (Produit p : panier) {
            int qte = quantites.getOrDefault(p.getReference(), 1);
            if (p.getQuantiteStock() < qte) return false;
        }
        for (Produit p : panier) {
            int qte = quantites.getOrDefault(p.getReference(), 1);
            p.retirerStock(qte);
        }
        if (client != null) client.ajouterPoints((int)(calculerTotal() / 1000));
        this.validee = true;
        return true;
    }

    public int getNumeroVente() { return numeroVente; }
    public Date getDate() { return date; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Caissier getCaissier() { return caissier; }
    public ArrayList<Produit> getPanier() { return panier; }
    public Map<Integer, Integer> getQuantites() { return quantites; }
    public boolean isValidee() { return validee; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        return String.format("VENTE#%04d | %s | Total: %.0f F CFA | %s",
                numeroVente,
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(date),
                calculerTotal(),
                validee ? "VALIDEE" : "EN COURS");
    }
}
