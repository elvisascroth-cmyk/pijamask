package model;

public class Utilisateur {

	private String login; 
	private String motDePasse; 
	private Employe employe; 
	private String role;
	
	Utilisateur(String pLogin, String pMotDePasse, Employe pEmploye, String pRole){
		 login = pLogin;
		 motDePasse = pMotDePasse;
		 employe = pEmploye;
		 role = pRole;
	}

	public String getLogin() {
		return login;
	}

	public String getMotDePasse() {
		return motDePasse;
	}

	public Employe getEmploye() {
		return employe;
	}

	public String getRole() {
		return role;
	}

	public void setLogin(String pLogin) {
		login = pLogin;
	}

	public void setMotDePasse(String pMotDePasse) {
		motDePasse = pMotDePasse;
	}

	public void setEmploye(Employe pEmploye) {
		 employe = pEmploye;
	}

	public void setRole(String pRole) {
		 role = pRole;
	}
	
	
}
