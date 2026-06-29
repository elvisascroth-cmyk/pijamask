package model;

import java.util.ArrayList;

/**
 * Modèle de données principal du supermarché.
 * Contient les collections de toutes les entités.
 * Les règles de gestion (alertes stock, CA, statistiques)
 * sont gérées par StockService et RapportService.
 */
public class Supermarche {
    private String nom;
    private ArrayList<Produit> produits;
    private ArrayList<Client> clients;
    private ArrayList<Employe> employes;
    private ArrayList<Rayon> rayons;
    private ArrayList<Vente> ventes;
    private ArrayList<Fournisseur> fournisseurs;
    private ArrayList<CommandeFournisseur> commandes;

    public Supermarche(String nom) {
        this.nom = nom;
        this.produits = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.employes = new ArrayList<>();
        this.rayons = new ArrayList<>();
        this.ventes = new ArrayList<>();
        this.fournisseurs = new ArrayList<>();
        this.commandes = new ArrayList<>();
    }

    // --- Gestion des produits ---
    public void ajouterProduit(Produit p) { produits.add(p); }
    public void supprimerProduit(Produit p) { produits.remove(p); }

    public Produit rechercherProduit(int ref) {
        for (Produit p : produits) if (p.getReference() == ref) return p;
        return null;
    }

    public Produit rechercherProduitParNom(String nom) {
        for (Produit p : produits)
            if (p.getDesignation().toLowerCase().contains(nom.toLowerCase())) return p;
        return null;
    }

    // --- Gestion des clients ---
    public void ajouterClient(Client c) { clients.add(c); }
    public void supprimerClient(Client c) { clients.remove(c); }

    public Client rechercherClient(int num) {
        for (Client c : clients) if (c.getNumeroClient() == num) return c;
        return null;
    }

    public Client rechercherClientParNom(String nom) {
        for (Client c : clients)
            if (c.getNom().toLowerCase().contains(nom.toLowerCase())) return c;
        return null;
    }

    // --- Gestion des employés ---
    public void ajouterEmploye(Employe e) { employes.add(e); }
    public void supprimerEmploye(Employe e) { employes.remove(e); }

    public Employe rechercherEmploye(int matricule) {
        for (Employe e : employes) if (e.getMatricule() == matricule) return e;
        return null;
    }

    public ArrayList<Caissier> getCaissiers() {
        ArrayList<Caissier> caissiers = new ArrayList<>();
        for (Employe e : employes) if (e instanceof Caissier) caissiers.add((Caissier) e);
        return caissiers;
    }

    // --- Gestion des rayons ---
    public void ajouterRayon(Rayon r) { rayons.add(r); }
    public void supprimerRayon(Rayon r) { rayons.remove(r); }

    // --- Gestion des fournisseurs et commandes ---
    public void ajouterFournisseur(Fournisseur f) { fournisseurs.add(f); }
    public void ajouterCommande(CommandeFournisseur c) { commandes.add(c); }

    // --- Gestion des ventes ---
    public void enregistrerVente(Vente v) { ventes.add(v); }

    // --- Getters ---
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public ArrayList<Produit> getProduits() { return produits; }
    public ArrayList<Client> getClients() { return clients; }
    public ArrayList<Employe> getEmployes() { return employes; }
    public ArrayList<Rayon> getRayons() { return rayons; }
    public ArrayList<Vente> getVentes() { return ventes; }
    public ArrayList<Fournisseur> getFournisseurs() { return fournisseurs; }
    public ArrayList<CommandeFournisseur> getCommandes() { return commandes; }
}
