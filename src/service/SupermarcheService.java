package service;

import model.*;
import java.util.ArrayList;

public class SupermarcheService {
    private static Supermarche supermarche;
    private static Utilisateur utilisateurConnecte;

    public static void initialiser(Supermarche s) { supermarche = s; }
    public static Supermarche getSupermarche() { return supermarche; }

    public static Utilisateur getUtilisateurConnecte() { return utilisateurConnecte; }
    public static void setUtilisateurConnecte(Utilisateur u) { utilisateurConnecte = u; }
    public static void deconnecter() { utilisateurConnecte = null; }

    // === PRODUITS ===
    public static void ajouterProduit(Produit p) {
        supermarche.ajouterProduit(p);
    }

    public static void supprimerProduit(int ref) {
        Produit p = supermarche.rechercherProduit(ref);
        if (p != null) supermarche.supprimerProduit(p);
    }

    public static void modifierProduit(int ref, String designation, double prixAchat,
                                        double prixVente, int quantite) {
        Produit p = supermarche.rechercherProduit(ref);
        if (p != null) {
            p.setDesignation(designation);
            p.modifierPrix(prixAchat, prixVente);
            p.setQuantiteStock(quantite);
        }
    }

    public static Produit rechercherProduit(int ref) { return supermarche.rechercherProduit(ref); }
    public static Produit rechercherProduitParNom(String nom) { return supermarche.rechercherProduitParNom(nom); }
    public static ArrayList<Produit> getProduits() { return supermarche.getProduits(); }

    // === CLIENTS ===
    public static void ajouterClient(Client c) { supermarche.ajouterClient(c); }
    public static void supprimerClient(Client c) { supermarche.supprimerClient(c); }
    public static ArrayList<Client> getClients() { return supermarche.getClients(); }
    public static Client rechercherClientParNom(String nom) { return supermarche.rechercherClientParNom(nom); }

    // === EMPLOYES ===
    public static void ajouterEmploye(Employe e) { supermarche.ajouterEmploye(e); }
    public static void supprimerEmploye(Employe e) { supermarche.supprimerEmploye(e); }
    public static ArrayList<Employe> getEmployes() { return supermarche.getEmployes(); }
    public static Employe rechercherEmploye(int mat) { return supermarche.rechercherEmploye(mat); }

    // === FOURNISSEURS ===
    public static void ajouterFournisseur(Fournisseur f) { supermarche.ajouterFournisseur(f); }
    public static ArrayList<Fournisseur> getFournisseurs() { return supermarche.getFournisseurs(); }

    // === COMMANDES ===
    public static void ajouterCommande(CommandeFournisseur c) { supermarche.ajouterCommande(c); }
    public static ArrayList<CommandeFournisseur> getCommandes() { return supermarche.getCommandes(); }

    // === VENTES ===
    public static void enregistrerVente(Vente v) { supermarche.enregistrerVente(v); }
    public static ArrayList<Vente> getVentes() { return supermarche.getVentes(); }

    // === RAYONS ===
    public static void ajouterRayon(Rayon r) { supermarche.ajouterRayon(r); }
    public static ArrayList<Rayon> getRayons() { return supermarche.getRayons(); }

    // === STOCK ===
    public static ArrayList<Produit> getProduitsCritiques() { return supermarche.afficherStockFaible(); }
    public static ArrayList<Produit> getProduitsExpires() { return supermarche.afficherProduitsExpires(); }

    // === STATISTIQUES ===
    public static double getChiffreAffaires() { return supermarche.calculerChiffreAffaires(); }
    public static int getNombreVentesJour() { return supermarche.getNombreVentesJour(); }
    public static double getChiffreAffairesJour() { return supermarche.getChiffreAffairesJour(); }
    public static int getNombreCaissiersActifs() { return supermarche.getCaissiers().size(); }

    public static ArrayList<Produit> getTopProduits(int n) {
        // Simplifie : retourne les n premiers produits avec le plus de ventes
        ArrayList<Produit> result = new ArrayList<>(supermarche.getProduits());
        result.sort((a, b) -> Double.compare(b.getPrixVente() * (100 - b.getQuantiteStock()),
                a.getPrixVente() * (100 - a.getQuantiteStock())));
        return result.size() > n ? new ArrayList<>(result.subList(0, n)) : result;
    }

    public static double getValeurTotaleStock() {
        double total = 0;
        for (Produit p : supermarche.getProduits()) total += p.getPrixVente() * p.getQuantiteStock();
        return total;
    }
}
