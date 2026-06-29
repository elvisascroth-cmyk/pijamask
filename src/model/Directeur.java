package model;

import java.util.ArrayList;
import service.VenteService;

public class Directeur extends Employe {

    public Directeur(int matricule, String nom, String prenom, double salaire) {
        super(matricule, nom, prenom, salaire);
    }

    /**
     * Délègue à VenteService (RG-R1) pour le chiffre d'affaires.
     */
    public void voirStatistiques(ArrayList<Vente> ventes, ArrayList<Produit> produits) {
        double ca = 0;
        for (Vente v : ventes) ca += VenteService.calculerTotal(v);
        System.out.println("=== STATISTIQUES DIRECTION ===");
        System.out.println("Chiffre d'affaires : " + ca + " F CFA");
        System.out.println("Nombre de ventes   : " + ventes.size());
        System.out.println("Nombre de produits : " + produits.size());
        System.out.println("==============================");
    }

    public void consulterEmployes(ArrayList<Employe> employes) {
        System.out.println("=== LISTE DU PERSONNEL ===");
        for (Employe e : employes) e.afficherInformations();
    }

    @Override
    public String afficherRole() { return "Directeur"; }
}
