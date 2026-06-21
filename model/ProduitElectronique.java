package model;

public class ProduitElectronique extends Produit{

	private String marque;
	private int garantie;
	
	ProduitElectronique(int pReference, String pDesignation, double pPrixAchat, double pPrixVente, int pQuantiteStock, String pMarque,int pGarantie ) {
		super(pReference, pDesignation, pPrixAchat, pPrixVente, pQuantiteStock);
		
		  garantie = pGarantie ;
		  marque = pMarque;
	
	}

	public String getMarque() {
		return marque;
	}

	public int getGarantie() {
		return garantie;
	}

	public void setMarque(String pMarque) {
		 marque = pMarque ;
	}

	public void setGarantie(int pGarantie) {
		if(pGarantie <= 0 ) {
			System.out.println("Saisie invalide! Veuillez saisir un nombre supérieur à zéro!");
		}else {garantie = pGarantie ;}
		
	}

	
		
}
