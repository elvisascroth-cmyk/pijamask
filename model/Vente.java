package model;

import java.util.ArrayList;
import java.util.Date;

public class Vente {
	
	private int numeroVente; 
	private Date date; 
	private Client client; 
	private Caissier caissier; 
	private ArrayList<Produit> panier; 
	
	Vente(int pNumeroVente, Date pDate, Client pClient, Caissier pCaissier, ArrayList<Produit> pPanier){
		numeroVente = pNumeroVente;
		date = pDate;
		client = pClient;
		caissier = pCaissier;
		panier = pPanier;
	}
	
	public int getNumeroVente() {
		return numeroVente;
	}


	public Date getDate() {
		return date;
	}


	public Client getClient() {
		return client;
	}


	public Caissier getCaissier() {
		return caissier;
	}


	public ArrayList<Produit> getPanier() {
		return panier;
	}


	public void setNumeroVente(int pNumeroVente) {
		if (pNumeroVente <= 0) {
			System.out.println("Entrée invalide! Veuillez saisir un nombre supérieur à zéro!");
		} else {numeroVente = pNumeroVente;}
	}


	public void setDate(Date pDate) {
		date = pDate;
	}


	public void setClient(Client pClient) {
		client = pClient;
	}


	public void setCaissier(Caissier pCaissier) {
		caissier = pCaissier;
	}


	public void setPanier(ArrayList<Produit> pPanier) {
		panier = pPanier;
	} 
	

}
