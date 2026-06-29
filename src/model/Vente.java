package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Modèle de données représentant une vente.
 * Les règles de gestion (validation, calcul du total, points fidélité)
 * sont gérées par VenteService.
 */
public class Vente {
    private static int compteur = 1;
    private int numeroVente;
    private Date date;
    private Client client;
    private Caissier caissier;
    private ArrayList<Produit> panier;
    private Map<Integer, Integer> quantites; // reference → quantite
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

    // --- Getters / Setters ---
    public int getNumeroVente() { return numeroVente; }
    public Date getDate() { return date; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Caissier getCaissier() { return caissier; }
    public ArrayList<Produit> getPanier() { return panier; }
    public Map<Integer, Integer> getQuantites() { return quantites; }
    public boolean isValidee() { return validee; }
    public void setValidee(boolean validee) { this.validee = validee; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        return String.format("VENTE#%04d | %s | Articles: %d | %s",
                numeroVente,
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(date),
                panier.size(),
                validee ? "VALIDEE" : "EN COURS");
    }
}
