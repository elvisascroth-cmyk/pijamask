package model;

import java.util.ArrayList;

public class Supermarche {
    private String nom;
    private ArrayList<Produit> produits;
    private ArrayList<Client> clients;
    private ArrayList<Employe> employes;
    private ArrayList<Rayon> rayons;
    private ArrayList<Vente> ventes;
    private ArrayList<Fournisseur> fournisseurs;
    private ArrayList<CommandeFournisseur> commandes;
    private static final int SEUIL_STOCK_MINIMUM = 5;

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

    public void ajouterProduit(Produit p) { produits.add(p); }
    public void supprimerProduit(Produit p) { produits.remove(p); }

    public void ajouterClient(Client c) { clients.add(c); }
    public void supprimerClient(Client c) { clients.remove(c); }

    public void ajouterEmploye(Employe e) { employes.add(e); }
    public void supprimerEmploye(Employe e) { employes.remove(e); }

    public void ajouterRayon(Rayon r) { rayons.add(r); }
    public void supprimerRayon(Rayon r) { rayons.remove(r); }

    public void ajouterFournisseur(Fournisseur f) { fournisseurs.add(f); }
    public void ajouterCommande(CommandeFournisseur c) { commandes.add(c); }

    public void enregistrerVente(Vente v) {
        ventes.add(v);
        if (v.getClient() != null) v.getClient().ajouterAchat(v);
    }

    public double calculerChiffreAffaires() {
        double total = 0;
        for (Vente v : ventes) if (v.isValidee()) total += v.calculerTotal();
        return total;
    }

    public ArrayList<Produit> afficherStockFaible() {
        ArrayList<Produit> faibles = new ArrayList<>();
        for (Produit p : produits)
            if (p.getQuantiteStock() <= SEUIL_STOCK_MINIMUM) faibles.add(p);
        return faibles;
    }

    public ArrayList<Produit> afficherProduitsExpires() {
        ArrayList<Produit> expires = new ArrayList<>();
        for (Produit p : produits)
            if (p instanceof ProduitFrais && ((ProduitFrais) p).estPerime()) expires.add(p);
        return expires;
    }

    public Produit rechercherProduit(int ref) {
        for (Produit p : produits) if (p.getReference() == ref) return p;
        return null;
    }

    public Produit rechercherProduitParNom(String nom) {
        for (Produit p : produits)
            if (p.getDesignation().toLowerCase().contains(nom.toLowerCase())) return p;
        return null;
    }

    public Client rechercherClient(int num) {
        for (Client c : clients) if (c.getNumeroClient() == num) return c;
        return null;
    }

    public Client rechercherClientParNom(String nom) {
        for (Client c : clients)
            if (c.getNom().toLowerCase().contains(nom.toLowerCase())) return c;
        return null;
    }

    public Employe rechercherEmploye(int matricule) {
        for (Employe e : employes) if (e.getMatricule() == matricule) return e;
        return null;
    }

    public ArrayList<Caissier> getCaissiers() {
        ArrayList<Caissier> caissiers = new ArrayList<>();
        for (Employe e : employes) if (e instanceof Caissier) caissiers.add((Caissier) e);
        return caissiers;
    }

    public int getNombreVentesJour() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        int count = 0;
        for (Vente v : ventes) {
            java.util.Calendar vc = java.util.Calendar.getInstance();
            vc.setTime(v.getDate());
            if (vc.get(java.util.Calendar.DAY_OF_YEAR) == cal.get(java.util.Calendar.DAY_OF_YEAR)
                    && vc.get(java.util.Calendar.YEAR) == cal.get(java.util.Calendar.YEAR)
                    && v.isValidee()) count++;
        }
        return count;
    }

    public double getChiffreAffairesJour() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        double total = 0;
        for (Vente v : ventes) {
            java.util.Calendar vc = java.util.Calendar.getInstance();
            vc.setTime(v.getDate());
            if (vc.get(java.util.Calendar.DAY_OF_YEAR) == cal.get(java.util.Calendar.DAY_OF_YEAR)
                    && vc.get(java.util.Calendar.YEAR) == cal.get(java.util.Calendar.YEAR)
                    && v.isValidee()) total += v.calculerTotal();
        }
        return total;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public ArrayList<Produit> getProduits() { return produits; }
    public ArrayList<Client> getClients() { return clients; }
    public ArrayList<Employe> getEmployes() { return employes; }
    public ArrayList<Rayon> getRayons() { return rayons; }
    public ArrayList<Vente> getVentes() { return ventes; }
    public ArrayList<Fournisseur> getFournisseurs() { return fournisseurs; }
    public ArrayList<CommandeFournisseur> getCommandes() { return commandes; }
    public int getSeuilStockMinimum() { return SEUIL_STOCK_MINIMUM; }
}
