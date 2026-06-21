package model;

import java.util.ArrayList;

public class Supermarche {

	private String nom; 
	private ArrayList<Produit> produits; 
	private ArrayList<Client> clients; 
	private ArrayList<Employe> employes; 
	private ArrayList<Rayon> rayons; 
	private ArrayList<Vente> ventes; 
	
	Supermarche(String pNom,ArrayList<Produit> pProduits,ArrayList<Client> pClients,ArrayList<Employe> pEmployes,ArrayList<Rayon> pRayons,ArrayList<Vente> pVentes){
		nom = pNom;
		produits = pProduits;
		clients = pClients;
		employes = pEmployes;
		rayons = pRayons;
		ventes = pVentes;
	}

	public String getNom() {
		return nom;
	}

	public ArrayList<Produit> getProduits() {
		return produits;
	}

	public ArrayList<Client> getClients() {
		return clients;
	}

	public ArrayList<Employe> getEmployes() {
		return employes;
	}

	public ArrayList<Rayon> getRayons() {
		return rayons;
	}

	public ArrayList<Vente> getVentes() {
		return ventes;
	}

	public void setNom(String pNom) {
		nom = pNom;
	}

	public void setProduits(ArrayList<Produit> pProduits) {
		produits = pProduits;
	}

	public void setClients(ArrayList<Client> pClients) {
		clients = pClients;
	}

	public void setEmployes(ArrayList<Employe> pEmployes) {
		employes = pEmployes;
	}

	public void setRayons(ArrayList<Rayon> pRayons) {
		rayons = pRayons;
	}

	public void setVentes(ArrayList<Vente> pVentes) {
		ventes = pVentes;
	}
	
	
}
