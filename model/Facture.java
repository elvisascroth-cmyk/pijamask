package model;

import java.util.Date;

public class Facture {

	private int numeroFacture; 
	private Date dateFacture; 
	private Vente vente; 
	private Paiement paiement; 
	
	Facture(int pNumeroFacture,Date pDateFacture,Vente pVente,Paiement pPaiement){
		numeroFacture = pNumeroFacture;
		dateFacture = pDateFacture;
		vente = pVente;
		paiement = pPaiement;
	}

	public int getNumeroFacture() {
		return numeroFacture;
	}

	public Date getDateFacture() {
		return dateFacture;
	}

	public Vente getVente() {
		return vente;
	}

	public Paiement getPaiement() {
		return paiement;
	}

	public void setNumeroFacture(int pNumeroFacture) {
		if (pNumeroFacture <= 0) {
			System.out.println("Entrée invalide! Veuillez saisir un nombre supérieur à zéro!");
		} else {numeroFacture = pNumeroFacture;}
	}

	public void setDateFacture(Date pDateFacture) {
		dateFacture = pDateFacture;
	}

	public void setVente(Vente pVente) {
		vente = pVente;
	}

	public void setPaiement(Paiement pPaiement) {
		paiement = pPaiement;
	}
	
	
}
