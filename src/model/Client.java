package model;

import java.util.ArrayList;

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

    public void ajouterPoints(int points) {
        if (points > 0) this.pointsFidelite += points;
    }

    public void ajouterAchat(Vente vente) {
        historiqueAchats.add(vente);
    }

    public void consulterHistorique() {
        System.out.println("=== Historique de " + nom + " ===");
        for (Vente v : historiqueAchats) System.out.println(v);
    }

    public void afficherClient() {
        System.out.println("Client #" + numeroClient + " | " + nom + " | Tel: " + telephone
                + " | Points: " + pointsFidelite);
    }

    public String getNiveauFidelite() {
        if (pointsFidelite >= 500) return "Client VIP";
        if (pointsFidelite >= 200) return "Client Privilège";
        if (pointsFidelite >= 50) return "Client Fidèle";
        return "Client Standard";
    }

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
        return String.format("CLI#%04d | %-20s | Tel: %-15s | Points: %4d | %s",
                numeroClient, nom, telephone, pointsFidelite, getNiveauFidelite());
    }
}
