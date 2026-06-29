package service;

import model.Paiement;
import model.Vente;

/**
 * Règles de gestion liées au paiement.
 */
public class PaiementService {

    /**
     * RG-P1 : Valider un paiement.
     * Le montant reçu doit être supérieur ou égal au total de la vente.
     *
     * @return true si le paiement est accepté, false si le montant est insuffisant
     */
    public static boolean validerPaiement(Paiement paiement) {
        double total = VenteService.calculerTotal(paiement.getVente());
        if (paiement.getMontant() >= total) {
            paiement.setValide(true);
            return true;
        }
        return false;
    }

    /**
     * RG-P2 : Calculer la monnaie à rendre.
     * Monnaie = montant reçu - total de la vente (minimum 0).
     */
    public static double calculerMonnaie(Paiement paiement) {
        double total = VenteService.calculerTotal(paiement.getVente());
        return Math.max(0, paiement.getMontant() - total);
    }

    /**
     * RG-P3 : Vérifier si un montant donné couvre le total d'une vente.
     * Utilisé pour la prévisualisation en caisse avant la création du paiement.
     */
    public static boolean montantSuffisant(Vente vente, double montantRecu) {
        return montantRecu >= VenteService.calculerTotal(vente);
    }

    /**
     * RG-P4 : Calculer la monnaie prévisionnelle sans créer un paiement.
     */
    public static double calculerMonnaiePrevisionnelle(Vente vente, double montantRecu) {
        return Math.max(0, montantRecu - VenteService.calculerTotal(vente));
    }
}
