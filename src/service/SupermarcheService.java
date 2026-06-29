package service;

import model.*;
import java.util.ArrayList;

/**
 * Service central — point d'entrée unique pour les interfaces graphiques.
 * Délègue les règles de gestion aux services spécialisés :
 *   - VenteService    : règles de vente et panier
 *   - PaiementService : règles de paiement
 *   - StockService    : règles de stock et alertes
 *   - ClientService   : règles de fidélité
 *   - CommandeService : règles des commandes fournisseurs
 *   - RapportService  : règles des statistiques et rapports
 */
public class SupermarcheService {
    private static Supermarche supermarche;
    private static Utilisateur utilisateurConnecte;

    public static void initialiser(Supermarche s) { supermarche = s; }
    public static Supermarche getSupermarche() { return supermarche; }

    public static Utilisateur getUtilisateurConnecte() { return utilisateurConnecte; }
    public static void setUtilisateurConnecte(Utilisateur u) { utilisateurConnecte = u; }
    public static void deconnecter() { utilisateurConnecte = null; }

    // =========================================================
    // PRODUITS
    // =========================================================
    public static void ajouterProduit(Produit p) { supermarche.ajouterProduit(p); }

    public static void supprimerProduit(int ref) {
        Produit p = supermarche.rechercherProduit(ref);
        if (p != null) supermarche.supprimerProduit(p);
    }

    public static void modifierProduit(int ref, String designation,
                                       double prixAchat, double prixVente, int quantite) {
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

    // =========================================================
    // CLIENTS
    // =========================================================
    public static void ajouterClient(Client c) { supermarche.ajouterClient(c); }
    public static void supprimerClient(Client c) { supermarche.supprimerClient(c); }
    public static ArrayList<Client> getClients() { return supermarche.getClients(); }
    public static Client rechercherClientParNom(String nom) { return supermarche.rechercherClientParNom(nom); }

    /** RG déléguée à ClientService — niveau de fidélité d'un client. */
    public static String getNiveauFidelite(Client client) {
        return ClientService.getNiveauFidelite(client);
    }

    // =========================================================
    // EMPLOYÉS
    // =========================================================
    public static void ajouterEmploye(Employe e) { supermarche.ajouterEmploye(e); }
    public static void supprimerEmploye(Employe e) { supermarche.supprimerEmploye(e); }
    public static ArrayList<Employe> getEmployes() { return supermarche.getEmployes(); }
    public static Employe rechercherEmploye(int mat) { return supermarche.rechercherEmploye(mat); }

    // =========================================================
    // FOURNISSEURS & COMMANDES
    // =========================================================
    public static void ajouterFournisseur(Fournisseur f) { supermarche.ajouterFournisseur(f); }
    public static ArrayList<Fournisseur> getFournisseurs() { return supermarche.getFournisseurs(); }
    public static void ajouterCommande(CommandeFournisseur c) { supermarche.ajouterCommande(c); }
    public static ArrayList<CommandeFournisseur> getCommandes() { return supermarche.getCommandes(); }

    /** RG déléguée à CommandeService — confirmer une commande fournisseur. */
    public static boolean confirmerCommande(CommandeFournisseur c) {
        return CommandeService.confirmerCommande(c);
    }

    /** RG déléguée à CommandeService — réceptionner une commande et mettre à jour le stock. */
    public static boolean receptionnerCommande(CommandeFournisseur c) {
        return CommandeService.receptionnerCommande(c);
    }

    /** RG déléguée à CommandeService — annuler une commande. */
    public static boolean annulerCommande(CommandeFournisseur c) {
        return CommandeService.annulerCommande(c);
    }

    /** RG déléguée à CommandeService — calculer le montant total d'une commande. */
    public static double calculerMontantCommande(CommandeFournisseur c) {
        return CommandeService.calculerMontantTotal(c);
    }

    // =========================================================
    // VENTES
    // =========================================================
    public static ArrayList<Vente> getVentes() { return supermarche.getVentes(); }

    /**
     * Enregistre une vente validée : l'ajoute à la liste du supermarché
     * et à l'historique du client via ClientService.
     */
    public static void enregistrerVente(Vente v) {
        supermarche.enregistrerVente(v);
        if (v.getClient() != null) ClientService.enregistrerAchat(v.getClient(), v);
    }

    // =========================================================
    // RAYONS
    // =========================================================
    public static void ajouterRayon(Rayon r) { supermarche.ajouterRayon(r); }
    public static ArrayList<Rayon> getRayons() { return supermarche.getRayons(); }

    /** RG déléguée à RapportService — valeur du stock d'un rayon. */
    public static double getValeurRayon(Rayon r) {
        return RapportService.calculerValeurRayon(r);
    }

    // =========================================================
    // STOCK — règles déléguées à StockService
    // =========================================================
    /** RG-S1 : Produits dont le stock est inférieur ou égal au seuil minimum. */
    public static ArrayList<Produit> getProduitsCritiques() {
        return StockService.getProduitsCritiques(supermarche.getProduits());
    }

    /** RG-S2 : Produits frais dont la date de péremption est dépassée. */
    public static ArrayList<Produit> getProduitsExpires() {
        return StockService.getProduitsExpires(supermarche.getProduits());
    }

    /** RG-S3 : Entrée de stock (réception marchandise). */
    public static boolean entreeStock(Produit p, int quantite) {
        return StockService.entreeStock(p, quantite);
    }

    /** RG-S4 : Sortie de stock (perte, casse, correction). */
    public static boolean sortieStock(Produit p, int quantite) {
        return StockService.sortieStock(p, quantite);
    }

    /** RG-S5 : État d'un produit pour l'affichage (OK / STOCK FAIBLE / PRODUIT EXPIRÉ). */
    public static String getEtatProduit(Produit p) {
        return StockService.getEtatProduit(p);
    }

    // =========================================================
    // STATISTIQUES & RAPPORTS — règles déléguées à RapportService
    // =========================================================
    /** RG-R1 : Chiffre d'affaires total (toutes ventes validées). */
    public static double getChiffreAffaires() {
        return RapportService.calculerChiffreAffaires(supermarche.getVentes());
    }

    /** RG-R2 : Chiffre d'affaires du jour. */
    public static double getChiffreAffairesJour() {
        return RapportService.getChiffreAffairesJour(supermarche.getVentes());
    }

    /** RG-R3 : Nombre de ventes validées du jour. */
    public static int getNombreVentesJour() {
        return RapportService.getNombreVentesJour(supermarche.getVentes());
    }

    /** RG-R4 : Valeur totale du stock (tous produits). */
    public static double getValeurTotaleStock() {
        return RapportService.calculerValeurTotaleStock(supermarche.getProduits());
    }

    /** RG-R6 : Top N produits par valeur de stock. */
    public static ArrayList<Produit> getTopProduits(int n) {
        return RapportService.getTopProduits(supermarche.getProduits(), n);
    }

    /** RG-R7 : Marge brute totale. */
    public static double getMargeBrute() {
        return RapportService.calculerMargeBrute(supermarche.getVentes());
    }

    public static int getNombreCaissiersActifs() {
        return supermarche.getCaissiers().size();
    }
}
