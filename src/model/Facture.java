package model;

import java.util.Date;
import java.util.Map;
import service.VenteService;
import service.PaiementService;

public class Facture {
    private static int compteur = 1;
    private int numeroFacture;
    private Date dateFacture;
    private Vente vente;
    private Paiement paiement;

    public Facture(Vente vente, Paiement paiement) {
        this.numeroFacture = compteur++;
        this.dateFacture = new Date();
        this.vente = vente;
        this.paiement = paiement;
    }

    public String genererFacture() {
        StringBuilder sb = new StringBuilder();
        String ligne = "=".repeat(52);
        String tiret = "-".repeat(52);
        sb.append(ligne).append("\n");
        sb.append("         SUPERMARKET MANAGER\n");
        sb.append("         FACTURE DE VENTE\n");
        sb.append(ligne).append("\n");
        sb.append(String.format("Facture N° : %04d\n", numeroFacture));
        sb.append(String.format("Date       : %s\n",
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(dateFacture)));
        sb.append(String.format("Vente N°   : %04d\n", vente.getNumeroVente()));
        if (vente.getCaissier() != null) {
            sb.append(String.format("Caissier   : %s %s\n",
                    vente.getCaissier().getPrenom(), vente.getCaissier().getNom()));
        }
        if (vente.getClient() != null) {
            sb.append(String.format("Client     : %s\n", vente.getClient().getNom()));
        } else {
            sb.append("Client     : Client anonyme\n");
        }
        sb.append(tiret).append("\n");
        sb.append(String.format("%-22s %6s %10s %10s\n", "ARTICLE", "QTE", "P.UNIT", "TOTAL"));
        sb.append(tiret).append("\n");

        Map<Integer, Integer> quantites = vente.getQuantites();
        for (Produit p : vente.getPanier()) {
            int qte = quantites.getOrDefault(p.getReference(), 1);
            double total = p.getPrixVente() * qte;
            sb.append(String.format("%-22s %6d %10.0f %10.0f\n",
                    p.getDesignation().length() > 22 ? p.getDesignation().substring(0, 19) + "..." : p.getDesignation(),
                    qte, p.getPrixVente(), total));
        }
        sb.append(tiret).append("\n");
        // Délégation aux services pour les calculs (RG-V3, RG-P2)
        sb.append(String.format("%-36s %14.0f\n", "TOTAL :", VenteService.calculerTotal(vente)));
        sb.append(String.format("%-36s %14s\n", "MODE PAIEMENT :", paiement.getModePaiementString()));
        sb.append(String.format("%-36s %14.0f\n", "MONTANT REÇU :", paiement.getMontant()));
        sb.append(String.format("%-36s %14.0f\n", "MONNAIE :", PaiementService.calculerMonnaie(paiement)));
        sb.append(ligne).append("\n");
        sb.append("   Merci de votre visite ! A bientot !\n");
        sb.append(ligne).append("\n");
        return sb.toString();
    }

    public void afficherFacture() { System.out.println(genererFacture()); }

    public void imprimerFacture() {
        System.out.println("[IMPRESSION] " + genererFacture());
    }

    public int getNumeroFacture() { return numeroFacture; }
    public Date getDateFacture() { return dateFacture; }
    public Vente getVente() { return vente; }
    public Paiement getPaiement() { return paiement; }

    public static void resetCompteur() { compteur = 1; }
}
