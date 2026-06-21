package model;

import java.util.ArrayList;

public class Client {
	
	private int numeroClient; 
	private String nom; 
	private String telephone; 
	private int pointsFidelite; 
	private ArrayList<Vente> historiqueAchats; 
	
	Client(int pNumeroClient, String pNom, String pTelephone, int pPointsFidelite, ArrayList<Vente> pHistoriqueAchats){
		numeroClient = pNumeroClient;
		nom = pNom;
		telephone = pTelephone;
		pointsFidelite = pPointsFidelite;
		historiqueAchats = pHistoriqueAchats;
	}
	 

	public int getNumeroClient() {
		return numeroClient;
	}
	public String getNom() {
		return nom;
	}
	public String getTelephone() {
		return telephone;
	}
	public int getPointsFidelite() {
		return pointsFidelite;
	}
	public ArrayList<Vente> getHistoriqueAchats() {
		return historiqueAchats;
	}
	public void setNumeroClient(int pNumeroClient ) {
		if(pNumeroClient <=0) {System.out.println("Saisie invalide! Veuillez entrer un nombre strictement positif");
		} else {numeroClient = pNumeroClient;}
	}

	public void setNom(String pNom) {
		nom = pNom;
	}
	public void setTelephone(String  pTelephone) {
		telephone = pTelephone;
	}
	public void setPointsFidelite(int pPointsFidelite) {
		if(pPointsFidelite < 0) {System.out.println("Erreur de saisie! Veuilllez entrer un nombre supérieur ou égale à zéro:");
		} else {pointsFidelite = pPointsFidelite;}
	}
	public void setHistoriqueAchats(ArrayList<Vente> pHistoriqueAchats) {
		historiqueAchats = pHistoriqueAchats;
	} 
	
}
