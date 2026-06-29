package main;

import interfaceGraphique.*;
import model.*;
import service.SupermarcheService;
import service.ClientService;
import service.CommandeService;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/**
 * Classe principale de lancement de l'application Supermarket Manager
 * Package: main
 */
public class Application {

    /** Liste des utilisateurs conservée pour la reconnexion après déconnexion. */
    private static ArrayList<Utilisateur> utilisateursGlobaux;

    /**
     * Rouvre l'écran de connexion (appelé après une déconnexion depuis Accueil).
     */
    public static void relancerConnexion() {
        SwingUtilities.invokeLater(() -> {
            new FenetreConnexion(utilisateursGlobaux).setVisible(true);
        });
    }

    public static void main(String[] args) {
        // Appliquer le look and feel système
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("OptionPane.background", ThemeTerminal.BG_PRIMARY);
            UIManager.put("Panel.background", ThemeTerminal.BG_PRIMARY);
            UIManager.put("OptionPane.messageForeground", ThemeTerminal.FG_WHITE);
            UIManager.put("Button.background", ThemeTerminal.BTN_BG);
            UIManager.put("Button.foreground", ThemeTerminal.FG_WHITE);
            UIManager.put("Button.font", ThemeTerminal.FONT_MONO_BOLD);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // === 1. Initialiser le supermarché ===
        Supermarche supermarche = new Supermarche("SUPERMARKET MANAGER");
        SupermarcheService.initialiser(supermarche);

        // === 2. Créer des produits de test ===
        creerProduitsTest(supermarche);

        // === 3. Créer des employés ===
        creerEmployesTest(supermarche);

        // === 4. Créer des rayons ===
        creerRayonsTest(supermarche);

        // === 5. Créer des clients ===
        creerClientsTest(supermarche);

        // === 6. Créer des fournisseurs ===
        creerFournisseursTest(supermarche);

        // === 7. Préparer les utilisateurs ===
        utilisateursGlobaux = creerUtilisateurs(supermarche);

        // === 8. Ouvrir la fenêtre de connexion ===
        SwingUtilities.invokeLater(() -> {
            new FenetreConnexion(utilisateursGlobaux).setVisible(true);
        });
    }

    private static void creerProduitsTest(Supermarche sm) {
        // Produits généraux
        sm.ajouterProduit(new Produit(1001, "Riz Parfumé 5kg", 3500, 4500, 120));
        sm.ajouterProduit(new Produit(1002, "Huile de Tournesol 1L", 800, 1200, 85));
        sm.ajouterProduit(new Produit(1003, "Sucre Cristallisé 1kg", 500, 750, 200));
        sm.ajouterProduit(new Produit(1004, "Farine de Blé 2kg", 900, 1300, 60));
        sm.ajouterProduit(new Produit(1005, "Sel Iodé 500g", 150, 250, 300));
        sm.ajouterProduit(new Produit(1006, "Savon de Ménage", 200, 350, 150));
        sm.ajouterProduit(new Produit(1007, "Lessive Omo 1kg", 1200, 1800, 75));
        sm.ajouterProduit(new Produit(1008, "Eau Minérale 1.5L", 300, 500, 200));

        // Boissons
        Produit biere = new Produit(2001, "Bière Kronenbourg 65cl", 600, 900, 144);
        biere.setCategorie("Boissons");
        sm.ajouterProduit(biere);
        Produit sodaCola = new Produit(2002, "Coca-Cola 1L", 700, 1000, 96);
        sodaCola.setCategorie("Boissons");
        sm.ajouterProduit(sodaCola);
        Produit jus = new Produit(2003, "Jus de Goyave 1L", 500, 800, 3); // stock faible
        jus.setCategorie("Boissons");
        sm.ajouterProduit(jus);

        // Produits frais
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 10);
        Date dateOk = cal.getTime();
        cal = Calendar.getInstance();
        cal.add(Calendar.DATE, -2); // Déjà périmé
        Date datePerimee = cal.getTime();

        sm.ajouterProduit(new ProduitFrais(3001, "Lait Frais 1L", 600, 900, 50, dateOk, 4.0));
        sm.ajouterProduit(new ProduitFrais(3002, "Yaourt Nature 500g", 400, 650, 30, dateOk, 4.0));
        sm.ajouterProduit(new ProduitFrais(3003, "Fromage Gouda 200g", 1800, 2500, 2, datePerimee, 6.0)); // périmé + stock faible

        // Produits électroniques
        sm.ajouterProduit(new ProduitElectronique(4001, "Ventilateur 45cm", 8000, 12000, 20, "BINATONE", 12));
        sm.ajouterProduit(new ProduitElectronique(4002, "Chargeur USB-C", 1500, 2500, 45, "SAMSUNG", 6));
        sm.ajouterProduit(new ProduitElectronique(4003, "Multiprise 4 prises", 3000, 5000, 15, "PHILIPS", 12));

        // Produits artisanaux
        sm.ajouterProduit(new ProduitArtisanal(5001, "Pain de Mie 400g",
                150, 300, 40, ProduitArtisanal.TypeArtisanal.BOULANGERIE, "Boulangerie Centrale"));
        sm.ajouterProduit(new ProduitArtisanal(5002, "Baguette Tradition",
                100, 200, 60, ProduitArtisanal.TypeArtisanal.BOULANGERIE, "Boulangerie Centrale"));
        sm.ajouterProduit(new ProduitArtisanal(5003, "Filet de Poulet 1kg",
                2500, 3800, 4, ProduitArtisanal.TypeArtisanal.BOUCHERIE, "Boucherie Premium")); // stock faible
        sm.ajouterProduit(new ProduitArtisanal(5004, "Crevettes Fraîches 500g",
                3000, 4500, 8, ProduitArtisanal.TypeArtisanal.POISSONNERIE, "Poissonnerie Côtière"));
    }

    private static void creerEmployesTest(Supermarche sm) {
        // Directeur
        Directeur dir = new Directeur(1, "MENSAH", "Kofi", 450000);
        sm.ajouterEmploye(dir);

        // Caissiers
        Caissier caissier1 = new Caissier(2, "AGBEKO", "Ama", 180000, 1);
        Caissier caissier2 = new Caissier(3, "KOFFI", "Yao", 180000, 2);
        sm.ajouterEmploye(caissier1);
        sm.ajouterEmploye(caissier2);

        // Magasiniers
        Magasinier mag1 = new Magasinier(4, "DOSSOU", "Remi", 200000);
        sm.ajouterEmploye(mag1);

        // Chefs de rayon
        ChefRayon chef1 = new ChefRayon(5, "ATIKPO", "Sena", 250000, "Alimentaire");
        ChefRayon chef2 = new ChefRayon(6, "NYAVOR", "Kafui", 250000, "Electronique");
        sm.ajouterEmploye(chef1);
        sm.ajouterEmploye(chef2);

        // Comptable
        Comptable compt = new Comptable(7, "AZIANU", "Mawuena", 300000);
        sm.ajouterEmploye(compt);
    }

    private static void creerRayonsTest(Supermarche sm) {
        ChefRayon chef1 = null, chef2 = null;
        for (Employe e : sm.getEmployes()) {
            if (e instanceof ChefRayon) {
                if (chef1 == null) chef1 = (ChefRayon) e;
                else if (chef2 == null) chef2 = (ChefRayon) e;
            }
        }

        Rayon rayonAlim = new Rayon("Alimentaire", chef1);
        Rayon rayonBoissons = new Rayon("Boissons", chef1);
        Rayon rayonElec = new Rayon("Electronique", chef2);
        Rayon rayonBoulangerie = new Rayon("Boulangerie", chef2);

        // Affecter les produits aux rayons
        for (Produit p : sm.getProduits()) {
            switch (p.getCategorie()) {
                case "General": rayonAlim.ajouterProduit(p); break;
                case "Boissons": rayonBoissons.ajouterProduit(p); break;
                case "Electronique": rayonElec.ajouterProduit(p); break;
                case "Artisanal": rayonBoulangerie.ajouterProduit(p); break;
                case "Frais": rayonAlim.ajouterProduit(p); break;
            }
        }

        sm.ajouterRayon(rayonAlim);
        sm.ajouterRayon(rayonBoissons);
        sm.ajouterRayon(rayonElec);
        sm.ajouterRayon(rayonBoulangerie);
    }

    private static void creerClientsTest(Supermarche sm) {
        Client c1 = new Client("KOFFI Mensah", "+228 90 00 00 00");
        ClientService.crediterPoints(c1, 150); // RG-C3
        sm.ajouterClient(c1);

        Client c2 = new Client("AMEWOWO Célestine", "+228 91 11 22 33");
        ClientService.crediterPoints(c2, 520); // RG-C3
        sm.ajouterClient(c2);

        Client c3 = new Client("ABALO Pierre", "+228 96 45 67 89");
        ClientService.crediterPoints(c3, 75); // RG-C3
        sm.ajouterClient(c3);

        Client c4 = new Client("GNASSINGBE Ruth", "+228 99 87 65 43");
        sm.ajouterClient(c4);
    }

    private static void creerFournisseursTest(Supermarche sm) {
        Fournisseur f1 = new Fournisseur("SODACOM Négoce", "+228 22 10 00 01", "Zone Industrielle, Lomé");
        Fournisseur f2 = new Fournisseur("AGRI PLUS Distribution", "+228 22 30 40 50", "Avenue du Port, Lomé");
        Fournisseur f3 = new Fournisseur("ELECTRO SAHEL", "+228 22 55 66 77", "Rue du Commerce, Atakpamé");

        // Associer quelques produits
        for (Produit p : sm.getProduits()) {
            if (p.getCategorie().equals("General")) f1.ajouterProduit(p);
            if (p.getCategorie().equals("Electronique")) f3.ajouterProduit(p);
        }

        sm.ajouterFournisseur(f1);
        sm.ajouterFournisseur(f2);
        sm.ajouterFournisseur(f3);

        // Créer une commande de test
        CommandeFournisseur cmd = new CommandeFournisseur(f1);
        for (Produit p : sm.getProduits()) {
            if (p.getCategorie().equals("General")) {
                cmd.ajouterProduit(p, 20);
                if (cmd.getListeProduits().size() >= 3) break;
            }
        }
        CommandeService.confirmerCommande(cmd); // RG-CF1
        sm.ajouterCommande(cmd);
    }

    private static ArrayList<Utilisateur> creerUtilisateurs(Supermarche sm) {
        ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
        for (Employe e : sm.getEmployes()) {
            String login = e.getPrenom().toLowerCase().replaceAll("[^a-z]", "");
            Utilisateur u = new Utilisateur(login, "1234", e);
            utilisateurs.add(u);
        }
        // Compte admin universel
        Directeur adminEmp = new Directeur(999, "ADMIN", "Admin", 0);
        Utilisateur admin = new Utilisateur("admin", "admin", adminEmp);
        utilisateurs.add(admin);

        // Afficher les comptes uniquement en mode développement
        if (System.getProperty("dev.mode", "true").equals("true")) {
            System.out.println("=== COMPTES DE CONNEXION (DEV) ===");
            for (Utilisateur u : utilisateurs) {
                System.out.println("  Login: " + u.getLogin() + " | MDP: 1234 | Rôle: " + u.getRole());
            }
            System.out.println("  Login: admin | MDP: admin | Rôle: Directeur");
            System.out.println("===================================");
        }
        return utilisateurs;
    }
}
