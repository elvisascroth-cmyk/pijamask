package model;

import java.util.Date;

public class Paiement {

	private int numeroPaiement; 
	private double montant; 
	private String modePaiement; 
	private Date datePaiement; 
	private Vente vente; 
	
	Paiement(int pNumeroPaiement,double pMontant,String pModePaiement,Date pDatePaiement,Vente pVente){
		numeroPaiement = pNumeroPaiement;
		montant = pMontant;
		modePaiement = pModePaiement;
		datePaiement = pDatePaiement;
		vente = pVente;
	}

	public int getNumeroPaiement() {
		return numeroPaiement;
	}

	public double getMontant() {
		return montant;
	}

	public String getModePaiement() {
		return modePaiement;
	}

	public Date getDatePaiement() {
		return datePaiement;
	}

	public Vente getVente() {
		return vente;
	}

	public void setNumeroPaiement(int pNumeroPaiement) {
		if (pNumeroPaiement <= 0) {
			System.out.println("Entrée invalide! Veuillez saisir un nombre supérieur à zéro!");
		} else {numeroPaiement = pNumeroPaiement;}
	}

	public void setMontant(double pMontant) {
		if (pMontant <= 0) {
			System.out.println("Entrée invalide! Veuillez saisir un nombre supérieur à zéro!");
		} else {montant = pMontant;}
	}

	public void setModePaiement(String pModePaiement) {
		modePaiement = pModePaiement;
	}

	public void setDatePaiement(Date pDatePaiement) {
		datePaiement = pDatePaiement;
	}

	public void setVente(Vente pVente) {
		vente = pVente;
	}
	
	
	
}
