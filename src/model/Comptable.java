package model;

import java.util.ArrayList;
import service.VenteService;

public class Comptable extends Employe {

    public Comptable(int matricule, String nom, String prenom, double salaire) {
        super(matricule, nom, prenom, salaire);
    }

    /**
     * Délègue à VenteService (RG-R1) pour calculer la recette totale.
     */
    public double calculerRecette(ArrayList<Vente> ventes) {
        double total = 0;
        for (Vente v : ventes) total += VenteService.calculerTotal(v);
        System.out.println("Recette totale : " + total + " F CFA");
        return total;
    }

    public void genererRapport(ArrayList<Vente> ventes) {
        System.out.println("=== RAPPORT COMPTABLE ===");
        System.out.println("Nombre de ventes : " + ventes.size());
        System.out.println("Recette totale   : " + calculerRecette(ventes) + " F CFA");
        System.out.println("=========================");
    }

    @Override
    public String afficherRole() { return "Comptable"; }
}
