package model;

import java.util.Date;

public class CommandeFournisseur {
 
	private int numeroCommande;
	private Date date;
	private String fournisseur;
	private String listeProduits;
	private String etatCommande;
	
	CommandeFournisseur(int pNumeroCommande,Date pDate,String pFournisseur,String pListeProduits,String pEtatCommande){
		numeroCommande = pNumeroCommande;
		date = pDate;
		fournisseur = pFournisseur;
		listeProduits = pListeProduits;
		etatCommande = pEtatCommande;
	}

	public int getNumeroCommande() {
		return numeroCommande;
	}

	public Date getDate() {
		return date;
	}

	public String getFournisseur() {
		return fournisseur;
	}

	public String getListeProduits() {
		return listeProduits;
	}

	public String getEtatCommande() {
		return etatCommande;
	}

	public void setNumeroCommande(int pNumeroCommande) {
		if (pNumeroCommande <= 0) {
			System.out.println("Saisie invalide! Veuillez saisir un nombre positif");
		} else {numeroCommande = pNumeroCommande;}
		
	}

	public void setDate(Date pDate) {
		date = pDate;
	}

	public void setFournisseur(String pFournisseur) {
		pFournisseur = fournisseur;
	}

	public void setListeProduits(String pListeProduits) {
		listeProduits = pListeProduits;
	}

	public void setEtatCommande(String pEtatCommande) {
		etatCommande = pEtatCommande;
	}
	
	
}

