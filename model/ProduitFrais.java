package model;

import java.util.Date;

public class ProduitFrais extends Produit{

	private Date datePeremption;
	private double temperatureConservation;
	
	ProduitFrais(int pReference, String pDesignation, double pPrixAchat, double pPrixVente, int pQuantiteStock, Date pDatePeremption, double pTemperatureConservation) {
		super(pReference, pDesignation, pPrixAchat, pPrixVente, pQuantiteStock);
		
		datePeremption = pDatePeremption;
		temperatureConservation = pTemperatureConservation;
	}

	public Date getDatePeremption() {
		return datePeremption;
	}

	public double getTemperatureConservation() {
		return temperatureConservation;
	}

	public void setDatePeremption(Date pDatePeremption) {
		datePeremption = pDatePeremption ;
	}

	public void setTemperatureConservation(double pTemperatureConservation ) {
		if (pTemperatureConservation <= 5 && pTemperatureConservation <= -10) {
		 temperatureConservation = pTemperatureConservation ;}
		 else{
			System.out.println("Erreur de saisie! Veuillez entrer une température entre -10 et 5!");
		}
	}
	
	 

}
