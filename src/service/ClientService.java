package service;

import model.Client;
import model.Vente;

/**
 * Règles de gestion liées aux clients et à la fidélité.
 */
public class ClientService {

    /**
     * RG-C1 : Déterminer le niveau de fidélité d'un client.
     * Barème :
     *   - < 50 pts      → Client Standard
     *   - 50 à 199 pts  → Client Fidèle
     *   - 200 à 499 pts → Client Privilège
     *   - ≥ 500 pts     → Client VIP
     */
    public static String getNiveauFidelite(Client client) {
        int pts = client.getPointsFidelite();
        if (pts >= 500) return "Client VIP";
        if (pts >= 200) return "Client Privilège";
        if (pts >= 50)  return "Client Fidèle";
        return "Client Standard";
    }

    /**
     * RG-C2 : Calculer les points à attribuer pour un achat.
     * Règle : 1 point par tranche de 1 000 F CFA dépensés.
     */
    public static int calculerPointsGagnes(double montantAchat) {
        return (int) (montantAchat / 1000);
    }

    /**
     * RG-C3 : Créditer des points de fidélité au client.
     * Les points négatifs ou nuls sont ignorés.
     */
    public static void crediterPoints(Client client, int points) {
        if (points > 0) client.setPointsFidelite(client.getPointsFidelite() + points);
    }

    /**
     * RG-C4 : Enregistrer un achat dans l'historique du client.
     * Seules les ventes validées sont enregistrées.
     */
    public static void enregistrerAchat(Client client, Vente vente) {
        if (vente != null && vente.isValidee()) {
            client.getHistoriqueAchats().add(vente);
        }
    }

    /**
     * RG-C5 : Calculer le montant total dépensé par un client
     * sur l'ensemble de son historique d'achats validés.
     */
    public static double calculerTotalDepenses(Client client) {
        double total = 0;
        for (Vente v : client.getHistoriqueAchats())
            if (v.isValidee()) total += VenteService.calculerTotal(v);
        return total;
    }
}
