package model;

public class Caissier extends Employe{

	private int numeroCaisse ;
	
	Caissier(int pMatricule, String pNom, String pPrenom, double pSalaire, int pNumeroCaisse) {
		super(pMatricule, pNom, pPrenom, pSalaire);
		
		 numeroCaisse = pNumeroCaisse;
	}

	public int getNumeroCaisse() {
		return numeroCaisse;
	}

	public void setNumeroCaisse(int pNumeroCaisse) {
		if (pNumeroCaisse <= 0) {
			System.out.println("Erreur! Veuillez saisir un chiffre strictement positif.");
		} else {numeroCaisse = pNumeroCaisse;}
		
	}

	
}
