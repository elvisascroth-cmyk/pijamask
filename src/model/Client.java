package model;

import java.util.ArrayList;

/**
 * Modèle de données représentant un client.
 * Les règles de gestion (niveau de fidélité, attribution des points, historique)
 * sont gérées par ClientService.
 */
public class Client {
    private static int compteur = 1;
    private int numeroClient;
    private String nom;
    private String telephone;
    private int pointsFidelite;
    private ArrayList<Vente> historiqueAchats;

    public Client(String nom, String telephone) {
        this.numeroClient = compteur++;
        this.nom = nom;
        this.telephone = telephone;
        this.pointsFidelite = 0;
        this.historiqueAchats = new ArrayList<>();
    }

    // --- Getters / Setters ---
    public int getNumeroClient() { return numeroClient; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public int getPointsFidelite() { return pointsFidelite; }
    public void setPointsFidelite(int pointsFidelite) { this.pointsFidelite = pointsFidelite; }
    public ArrayList<Vente> getHistoriqueAchats() { return historiqueAchats; }

    public static void resetCompteur() { compteur = 1; }

    @Override
    public String toString() {
        return String.format("CLI#%04d | %-20s | Tel: %-15s | Points: %4d",
                numeroClient, nom, telephone, pointsFidelite);
    }
}
