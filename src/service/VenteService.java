package service;

import model.*;
import java.util.ArrayList;

/**
 * Règles de gestion liées aux ventes et au panier.
 */
public class VenteService {

    /**
     * RG-V1 : Ajouter un produit au panier.
     * Si le produit est déjà présent, la quantité est cumulée (pas écrasée).
     * La disponibilité du stock est vérifiée avant l'ajout.
     *
     * @return true si l'ajout est accepté, false si le stock est insuffisant
     */
    public static boolean ajouterProduitAuPanier(Vente vente, Produit produit, int quantite) {
        if (produit == null || quantite <= 0) return false;
        int dejaDansPanier = vente.getQuantites().getOrDefault(produit.getReference(), 0);
        int totalVoulu = dejaDansPanier + quantite;
        if (produit.getQuantiteStock() < totalVoulu) return false; // RG-V1a : stock insuffisant

        if (!vente.getPanier().contains(produit)) {
            vente.getPanier().add(produit);
            vente.getQuantites().put(produit.getReference(), quantite);
        } else {
            // RG-V1b : cumul des quantités pour un même produit
            vente.getQuantites().put(produit.getReference(), totalVoulu);
        }
        return true;
    }

    /**
     * RG-V2 : Retirer un produit du panier.
     */
    public static void retirerProduitDuPanier(Vente vente, Produit produit) {
        vente.getPanier().remove(produit);
        vente.getQuantites().remove(produit.getReference());
    }

    /**
     * RG-V3 : Calculer le montant total du panier (quantité × prix de vente).
     */
    public static double calculerTotal(Vente vente) {
        double total = 0;
        for (Produit p : vente.getPanier()) {
            int qte = vente.getQuantites().getOrDefault(p.getReference(), 1);
            total += p.getPrixVente() * qte;
        }
        return total;
    }

    /**
     * RG-V4 : Valider une vente.
     * Règles appliquées :
     *   - RG-V4a : Une vente déjà validée ne peut pas être revalidée.
     *   - RG-V4b : Le stock de chaque produit doit couvrir la quantité commandée.
     *   - RG-V4c : Déduction du stock pour chaque article vendu.
     *   - RG-V4d : Attribution des points de fidélité au client (1 pt / 1 000 F CFA).
     *
     * @return true si la vente est validée avec succès, false sinon
     */
    public static boolean validerVente(Vente vente) {
        if (vente.isValidee()) return false; // RG-V4a

        // RG-V4b : vérification globale du stock avant toute déduction
        for (Produit p : vente.getPanier()) {
            int qte = vente.getQuantites().getOrDefault(p.getReference(), 1);
            if (p.getQuantiteStock() < qte) return false;
        }

        // RG-V4c : déduction du stock
        for (Produit p : vente.getPanier()) {
            int qte = vente.getQuantites().getOrDefault(p.getReference(), 1);
            p.retirerStock(qte);
        }

        // RG-V4d : points de fidélité
        if (vente.getClient() != null) {
            int points = (int) (calculerTotal(vente) / 1000);
            ClientService.crediterPoints(vente.getClient(), points);
        }

        vente.setValidee(true);
        return true;
    }

    /**
     * RG-V5 : Vider le panier (annulation avant validation).
     */
    public static void viderPanier(Vente vente) {
        vente.getPanier().clear();
        vente.getQuantites().clear();
    }

    /**
     * RG-V6 : Retourner la liste des ventes validées seulement.
     */
    public static ArrayList<Vente> getVentesValidees(ArrayList<Vente> toutes) {
        ArrayList<Vente> validees = new ArrayList<>();
        for (Vente v : toutes) if (v.isValidee()) validees.add(v);
        return validees;
    }
}
