package model;

/**
 * Modèle représentant un utilisateur du système.
 * La méthode peutAcceder() implémente la règle de gestion d'accès
 * aux modules selon le rôle (diagramme des cas d'utilisation).
 *
 * Matrice d'accès (diagramme) :
 * ┌──────────────┬──────────┬──────────┬────────────┬────────────┬──────────┐
 * │   Module     │Directeur │ Caissier │Magasinier  │Chef Rayon  │Comptable │
 * ├──────────────┼──────────┼──────────┼────────────┼────────────┼──────────┤
 * │ CAISSE       │    ✓     │    ✓     │     ✗      │     ✗      │    ✗     │
 * │ CLIENTS      │    ✓     │    ✓     │     ✗      │     ✗      │    ✗     │
 * │ STOCK        │    ✓     │    ✓     │     ✓      │     ✗      │    ✗     │
 * │ FOURNISSEURS │    ✓     │    ✗     │     ✓      │     ✗      │    ✗     │
 * │ PRODUITS     │    ✓     │    ✗     │     ✓      │     ✓      │    ✗     │
 * │ RAYONS       │    ✓     │    ✗     │     ✓      │     ✓      │    ✗     │
 * │ PERSONNEL    │    ✓     │    ✗     │     ✗      │     ✓      │    ✗     │
 * │ DIRECTION    │    ✓     │    ✗     │     ✗      │     ✗      │    ✗     │
 * │ STATISTIQUES │    ✓     │    ✗     │     ✗      │     ✗      │    ✓     │
 * └──────────────┴──────────┴──────────┴────────────┴────────────┴──────────┘
 */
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

    /**
     * Règle de gestion d'accès aux modules selon le diagramme des acteurs.
     *
     * @param module Nom du module (constantes définies dans cette classe)
     * @return true si le rôle courant autorise l'accès au module
     */
    public boolean peutAcceder(String module) {
        switch (role) {

            case "Directeur":
                // Le Directeur a accès à TOUS les modules
                return true;

            case "Caissier":
                // Module Caisse + Module Stock (consultation)
                return module.equals(MODULE_CAISSE)
                        || module.equals(MODULE_CLIENTS)
                        || module.equals(MODULE_STOCK);

            case "Magasinier":
                // Module Stock (gestion complète) + Module Rayons + Fournisseurs
                return module.equals(MODULE_STOCK)
                        || module.equals(MODULE_FOURNISSEURS)
                        || module.equals(MODULE_PRODUITS)
                        || module.equals(MODULE_RAYONS);

            case "Chef de Rayon":
                // Module Rayons + Module Personnel
                return module.equals(MODULE_RAYONS)
                        || module.equals(MODULE_PRODUITS)
                        || module.equals(MODULE_PERSONNEL);

            case "Comptable":
                // Statistiques uniquement
                return module.equals(MODULE_STATISTIQUES);

            default:
                return false;
        }
    }

    // --- Constantes des modules (utilisées dans Accueil et peutAcceder) ---
    public static final String MODULE_CAISSE        = "CAISSE";
    public static final String MODULE_CLIENTS       = "CLIENTS";
    public static final String MODULE_STOCK         = "STOCK";
    public static final String MODULE_PRODUITS      = "PRODUITS";
    public static final String MODULE_FOURNISSEURS  = "FOURNISSEURS";
    public static final String MODULE_RAYONS        = "RAYONS";
    public static final String MODULE_PERSONNEL     = "PERSONNEL";
    public static final String MODULE_DIRECTION     = "DIRECTION";
    public static final String MODULE_STATISTIQUES  = "STATISTIQUES";

    // --- Getters / Setters ---
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
