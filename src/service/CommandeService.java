package service;

import model.CommandeFournisseur;
import model.CommandeFournisseur.EtatCommande;
import model.Produit;

/**
 * Règles de gestion liées aux commandes fournisseurs.
 */
public class CommandeService {

    /**
     * RG-CF1 : Confirmer une commande fournisseur.
     * Seule une commande EN_ATTENTE peut être confirmée.
     *
     * @return true si la confirmation est acceptée
     */
    public static boolean confirmerCommande(CommandeFournisseur commande) {
        if (commande.getEtatCommande() != EtatCommande.EN_ATTENTE) return false;
        commande.setEtatCommande(EtatCommande.CONFIRMEE);
        return true;
    }

    /**
     * RG-CF2 : Réceptionner une commande fournisseur.
     * Règles appliquées :
     *   - RG-CF2a : Seule une commande CONFIRMEE peut être réceptionnée.
     *   - RG-CF2b : La quantité commandée de chaque produit est ajoutée au stock.
     *   - RG-CF2c : L'état passe à LIVREE.
     *
     * @return true si la réception est acceptée
     */
    public static boolean receptionnerCommande(CommandeFournisseur commande) {
        if (commande.getEtatCommande() != EtatCommande.CONFIRMEE) return false; // RG-CF2a

        // RG-CF2b : mise à jour du stock pour chaque produit de la commande
        for (Produit p : commande.getListeProduits()) {
            int qte = commande.getQuantitesCommandees().getOrDefault(p.getReference(), 0);
            StockService.entreeStock(p, qte);
        }

        commande.setEtatCommande(EtatCommande.LIVREE); // RG-CF2c
        return true;
    }

    /**
     * RG-CF3 : Annuler une commande.
     * Une commande LIVREE ne peut plus être annulée.
     *
     * @return true si l'annulation est acceptée
     */
    public static boolean annulerCommande(CommandeFournisseur commande) {
        if (commande.getEtatCommande() == EtatCommande.LIVREE) return false;
        commande.setEtatCommande(EtatCommande.ANNULEE);
        return true;
    }

    /**
     * RG-CF4 : Calculer le montant total d'une commande
     * (somme des prix d'achat × quantités commandées).
     */
    public static double calculerMontantTotal(CommandeFournisseur commande) {
        double total = 0;
        for (Produit p : commande.getListeProduits()) {
            int qte = commande.getQuantitesCommandees().getOrDefault(p.getReference(), 0);
            total += p.getPrixAchat() * qte;
        }
        return total;
    }
}
