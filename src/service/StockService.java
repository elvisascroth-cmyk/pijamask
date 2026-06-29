package service;

import model.Produit;
import model.ProduitFrais;
import java.util.ArrayList;

/**
 * Règles de gestion liées au stock.
 */
public class StockService {

    /** RG-S0 : Seuil minimum en dessous duquel une alerte stock faible est déclenchée. */
    public static final int SEUIL_STOCK_MINIMUM = 5;

    /**
     * RG-S1 : Détecter les produits en stock faible.
     * Un produit est en stock faible si sa quantité est inférieure ou égale au seuil minimum.
     */
    public static ArrayList<Produit> getProduitsCritiques(ArrayList<Produit> produits) {
        ArrayList<Produit> faibles = new ArrayList<>();
        for (Produit p : produits)
            if (p.getQuantiteStock() <= SEUIL_STOCK_MINIMUM) faibles.add(p);
        return faibles;
    }

    /**
     * RG-S2 : Détecter les produits frais périmés.
     * Seuls les ProduitFrais dont la date de péremption est dépassée sont listés.
     */
    public static ArrayList<Produit> getProduitsExpires(ArrayList<Produit> produits) {
        ArrayList<Produit> expires = new ArrayList<>();
        for (Produit p : produits)
            if (p instanceof ProduitFrais && ((ProduitFrais) p).estPerime()) expires.add(p);
        return expires;
    }

    /**
     * RG-S3 : Enregistrer une entrée de stock (réception marchandise).
     * La quantité ajoutée doit être strictement positive.
     *
     * @return true si l'entrée est acceptée
     */
    public static boolean entreeStock(Produit produit, int quantite) {
        if (produit == null || quantite <= 0) return false;
        produit.ajouterStock(quantite);
        return true;
    }

    /**
     * RG-S4 : Enregistrer une sortie de stock (perte, casse, correction).
     * La quantité retirée doit être positive et ne pas dépasser le stock disponible.
     *
     * @return true si la sortie est acceptée
     */
    public static boolean sortieStock(Produit produit, int quantite) {
        if (produit == null || quantite <= 0) return false;
        if (produit.getQuantiteStock() < quantite) return false; // RG-S4a : stock insuffisant
        produit.retirerStock(quantite);
        return true;
    }

    /**
     * RG-S5 : Déterminer l'état d'un produit pour l'affichage.
     * Priorité : EXPIRÉ > STOCK FAIBLE > OK
     */
    public static String getEtatProduit(Produit produit) {
        if (produit instanceof ProduitFrais && ((ProduitFrais) produit).estPerime())
            return "PRODUIT EXPIRÉ";
        if (produit.getQuantiteStock() <= SEUIL_STOCK_MINIMUM)
            return "STOCK FAIBLE";
        return "OK";
    }
}
