package model;

public class Produit {
	
	private int reference;
	private String designation;
	private double prixAchat;
	private double prixVente;
	private int quantiteStock ;
	
	Produit(int pReference,String pDesignation,double pPrixAchat,double pPrixVente,int pQuantiteStock ){
		reference = pReference;
		designation = pDesignation;
		prixAchat = pPrixAchat;
	    prixVente = 	pPrixVente;
		quantiteStock = pQuantiteStock;
		
	}

	public int getReference() {
		return reference;
	}

	public String getDesignation() {
		return designation;
	}

	public double getPrixAchat() {
		return prixAchat;
	}

	public double getPrixVente() {
		return prixVente;
	}

	public int getQuantiteStock() {
		return quantiteStock;
	}

	public void setReference(int pReference) {
		if ( pReference<= 0) {
			System.out.println("Saisie invalide! Veuillez saisie un nombre positif");
		}else {reference = pReference;}
	}

	public void setDesignation(String pDesignation) {
		designation = pDesignation ;
	}

	public void setPrixAchat(double pPrixAchat) {
		if ( pPrixAchat <= 0) {
			System.out.println("Saisie invalide! Veuillez saisie un nombre positif");
		}else {prixAchat = pPrixAchat ;}
	}
		

	public void setPrixVente(double pPrixVente) {
		if ( pPrixVente <= 0) {
			System.out.println("Saisie invalide! Veuillez saisie un nombre positif");
		}else {prixVente = pPrixVente ;}
		
	}

	public void setQuantiteStock(int pQuantiteStock) {
		if ( pQuantiteStock <= 0) {
			System.out.println("Saisie invalide! Veuillez saisie un nombre positif");
		}else {quantiteStock = pQuantiteStock;}
		
	}

	
}
