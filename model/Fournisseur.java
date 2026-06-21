package model;

public class Fournisseur {

	private String code ;
	private String nom ;
	private String telephone ;
	private String adresse;
	
	Fournisseur(String pCode, String pNom, String pTelephone, String pAdresse){
		code = pCode;
		nom = pNom;
		telephone = pTelephone;
		adresse = pAdresse;
	}

	public String getCode() {
		return code;
	}

	public String getNom() {
		return nom;
	}

	public String getTelephone() {
		return telephone;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setCode(String pCode) {
		code = pCode;
	}

	public void setNom(String pNom) {
		nom = pNom;
	}

	public void setTelephone(String pTelephone) {
		telephone = pTelephone;
	}

	public void setAdresse(String pAdresse) {
		adresse = pAdresse;
	}
	
	
}
