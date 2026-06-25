package model;

import java.util.ArrayList;

public class Rayon {

	private int codeRayon; 
	private String nomRayon; 
	private ChefRayon responsable; 
	private ArrayList<Produit> listeProduits;  
	
	Rayon(int pCodeRayon, String pNomRayon, ChefRayon pResponsable,  ArrayList<Produit> pListeProduits){
		codeRayon = pCodeRayon;
		nomRayon = pNomRayon;
		responsable = pResponsable;
		listeProduits = pListeProduits;  
	}

	public int getCodeRayon() {
		return codeRayon;
	}
	
	public String getNomRayon() {
		return nomRayon;
	}

	public ChefRayon getResponsable() {
		return responsable;
	}

	public ArrayList<Produit> getListeProduits() {
		return listeProduits;
	}

	public void setCodeRayon(int pCodeRayon) {
		 if (pCodeRayon <= 0) {
			 System.out.println("Saisie invalide! Veuillez saisie un nombre positif");
		 }else {codeRayon = pCodeRayon;}
		
	}

	public void setNomRayon(String pNomRayon) {
		nomRayon = pNomRayon;
	}

	public void setResponsable(ChefRayon pResponsable) {
		responsable = pResponsable;
	}

	public void setListeProduits(ArrayList<Produit> pListeProduits) {
		listeProduits = pListeProduits;  
	}
	
	
}
