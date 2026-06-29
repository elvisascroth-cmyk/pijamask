package service;

import model.*;
import java.util.ArrayList;
import java.util.Calendar;

/**
 * Règles de gestion liées aux statistiques et aux rapports de direction.
 */
public class RapportService {

    /**
     * RG-R1 : Calculer le chiffre d'affaires total (toutes ventes validées).
     */
    public static double calculerChiffreAffaires(ArrayList<Vente> ventes) {
        double total = 0;
        for (Vente v : ventes)
            if (v.isValidee()) total += VenteService.calculerTotal(v);
        return total;
    }

    /**
     * RG-R2 : Calculer le chiffre d'affaires du jour (ventes validées aujourd'hui).
     */
    public static double getChiffreAffairesJour(ArrayList<Vente> ventes) {
        Calendar auj = Calendar.getInstance();
        double total = 0;
        for (Vente v : ventes) {
            if (!v.isValidee()) continue;
            Calendar vc = Calendar.getInstance();
            vc.setTime(v.getDate());
            if (memeJour(vc, auj)) total += VenteService.calculerTotal(v);
        }
        return total;
    }

    /**
     * RG-R3 : Compter le nombre de ventes validées du jour.
     */
    public static int getNombreVentesJour(ArrayList<Vente> ventes) {
        Calendar auj = Calendar.getInstance();
        int count = 0;
        for (Vente v : ventes) {
            if (!v.isValidee()) continue;
            Calendar vc = Calendar.getInstance();
            vc.setTime(v.getDate());
            if (memeJour(vc, auj)) count++;
        }
        return count;
    }

    /**
     * RG-R4 : Calculer la valeur totale du stock
     * (somme des prix de vente × quantités disponibles pour tous les produits).
     */
    public static double calculerValeurTotaleStock(ArrayList<Produit> produits) {
        double total = 0;
        for (Produit p : produits) total += p.getPrixVente() * p.getQuantiteStock();
        return total;
    }

    /**
     * RG-R5 : Calculer la valeur du stock d'un rayon
     * (somme des prix de vente × quantités disponibles pour les produits du rayon).
     */
    public static double calculerValeurRayon(Rayon rayon) {
        double valeur = 0;
        for (Produit p : rayon.getListeProduits())
            valeur += p.getPrixVente() * p.getQuantiteStock();
        return valeur;
    }

    /**
     * RG-R6 : Retourner les N produits avec la valeur de stock la plus élevée
     * (proxy des produits les plus significatifs pour le tableau de bord).
     */
    public static ArrayList<Produit> getTopProduits(ArrayList<Produit> produits, int n) {
        ArrayList<Produit> tries = new ArrayList<>(produits);
        tries.sort((a, b) -> Double.compare(
                b.getPrixVente() * b.getQuantiteStock(),
                a.getPrixVente() * a.getQuantiteStock()));
        return tries.size() > n ? new ArrayList<>(tries.subList(0, n)) : tries;
    }

    /**
     * RG-R7 : Calculer la marge brute totale réalisée sur les ventes validées.
     * Marge = Σ (prix_vente - prix_achat) × quantité vendue.
     */
    public static double calculerMargeBrute(ArrayList<Vente> ventes) {
        double marge = 0;
        for (Vente v : ventes) {
            if (!v.isValidee()) continue;
            for (Produit p : v.getPanier()) {
                int qte = v.getQuantites().getOrDefault(p.getReference(), 1);
                marge += (p.getPrixVente() - p.getPrixAchat()) * qte;
            }
        }
        return marge;
    }

    // --- utilitaire privé ---
    private static boolean memeJour(Calendar a, Calendar b) {
        return a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)
                && a.get(Calendar.YEAR) == b.get(Calendar.YEAR);
    }
}
