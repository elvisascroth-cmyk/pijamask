package model;

public class Utilisateur {
    private String login;
    private String motDePasse;
    private Employe employe;
    private String role;

    public Utilisateur(String login, String motDePasse, Employe employe) {
        this.login = login;
        this.motDePasse = motDePasse;
        this.employe = employe;
        this.role = employe != null ? employe.afficherRole() : "Inconnu";
    }

    public boolean seConnecter(String login, String motDePasse) {
        return this.login.equals(login) && this.motDePasse.equals(motDePasse);
    }

    public boolean verifierRole(String roleRequis) {
        return this.role.equalsIgnoreCase(roleRequis);
    }

    public boolean peutAcceder(String module) {
        switch (role) {
            case "Directeur":
                return true;
            case "Caissier":
                return module.equals("Caisse") || module.equals("Clients");
            case "Magasinier":
                return module.equals("Stock") || module.equals("Fournisseurs");
            case "Chef de Rayon":
                return module.equals("Rayons") || module.equals("Produits") || module.equals("Stock");
            case "Comptable":
                return module.equals("Ventes") || module.equals("Statistiques");
            default:
                return false;
        }
    }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
