package model;

public class Employe {

	private int matricule; 
	private String nom; 
	private String prenom; 
	private double salaire; 
	
	Employe(int pMatricule,String pNom,String pPrenom,double pSalaire){
		matricule = pMatricule;
		nom = pNom;
		prenom = pPrenom;
		salaire = pSalaire;
	}

	public int getMatricule() {
		return matricule;
	}

	public String getNom() {
		return nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public double getSalaire() {
		return salaire;
	}

	public void setMatricule(int pMatricule) {
		if(pMatricule <=0) {
			System.out.println("Saisie invalide! Veuillez entrer un nombre supérieur à zéro.");
		}else {matricule = pMatricule;}
		
	}

	public void setNom(String pNom) {
		nom = pNom;
	}

	public void setPrenom(String pPrenom) {
		prenom = pPrenom;
	}

	public void setSalaire(double pSalaire) {
		if (pSalaire <= 0 ) {
			System.out.println("Erreur du système! Un salaire est toujours supérieur à zéro.");
		} else {salaire = pSalaire;}
		
	}
	
	
}
