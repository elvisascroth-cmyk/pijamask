package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.CommandeService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FenetreFournisseur extends JFrame {
    private JTextField tfNom, tfTelephone, tfAdresse;
    private JTable tableF, tableC;
    private DefaultTableModel modelF, modelC;
    private Fournisseur fournisseurSelectionne;

    private static final String[] COLS_F = {"CODE", "NOM", "TÉLÉPHONE", "ADRESSE", "NB PRODUITS"};
    private static final String[] COLS_C = {"N° CMD", "DATE", "FOURNISSEUR", "ARTICLES", "MONTANT (F)", "ÉTAT"};

    public FenetreFournisseur() {
        initUI();
        chargerFournisseurs();
        chargerCommandes();
    }

    private void initUI() {
        setTitle("GESTION DES FOURNISSEURS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1050, 640);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel main = new JPanel(new BorderLayout(0, 8));
        main.setBackground(ThemeTerminal.BG_PRIMARY);
        main.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ThemeTerminal.BG_SECONDARY);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        JLabel t = new JLabel("\uD83D\uDE9A  GESTION DES FOURNISSEURS", SwingConstants.CENTER);
        t.setFont(ThemeTerminal.FONT_MONO_LARGE);
        t.setForeground(ThemeTerminal.FG_CYAN);
        header.add(t, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(ThemeTerminal.FONT_MONO_BOLD);
        tabs.setBackground(ThemeTerminal.BG_PRIMARY);
        tabs.setForeground(ThemeTerminal.FG_WHITE);

        // Tab 1 - Fournisseurs
        JPanel tabFourn = new JPanel(new GridLayout(1, 2, 10, 0));
        tabFourn.setBackground(ThemeTerminal.BG_PRIMARY);

        // Form
        JPanel formPanel = ThemeTerminal.createBorderedPanel("Nouveau Fournisseur");
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 2;

        g.gridy = 0; formPanel.add(ThemeTerminal.createLabel("Nom :"), g);
        g.gridy = 1; tfNom = ThemeTerminal.createTextField(); formPanel.add(tfNom, g);
        g.gridy = 2; formPanel.add(ThemeTerminal.createLabel("Téléphone :"), g);
        g.gridy = 3; tfTelephone = ThemeTerminal.createTextField(); formPanel.add(tfTelephone, g);
        g.gridy = 4; formPanel.add(ThemeTerminal.createLabel("Adresse :"), g);
        g.gridy = 5; tfAdresse = ThemeTerminal.createTextField(); formPanel.add(tfAdresse, g);

        g.gridy = 6; formPanel.add(ThemeTerminal.createSeparator(), g);

        g.gridy = 7; g.gridwidth = 1;
        JButton btnAjout = ThemeTerminal.createButton("+ Ajouter", ThemeTerminal.FG_GREEN);
        btnAjout.addActionListener(e -> ajouterFournisseur());
        formPanel.add(btnAjout, g);

        g.gridx = 1;
        JButton btnMod = ThemeTerminal.createButton("✎ Modifier", ThemeTerminal.FG_YELLOW);
        btnMod.addActionListener(e -> modifierFournisseur());
        formPanel.add(btnMod, g);

        g.gridy = 8; g.gridx = 0; g.gridwidth = 2;
        JButton btnSuppr = ThemeTerminal.createButton("✕ Supprimer", ThemeTerminal.FG_RED);
        btnSuppr.addActionListener(e -> supprimerFournisseur());
        formPanel.add(btnSuppr, g);

        // Table fournisseurs
        JPanel tablePanel = ThemeTerminal.createBorderedPanel("Liste des Fournisseurs");
        tablePanel.setLayout(new BorderLayout());
        modelF = new DefaultTableModel(COLS_F, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableF = ThemeTerminal.createTable(new Object[0][0], COLS_F);
        tableF.setModel(modelF);
        tableF.getSelectionModel().addListSelectionListener(e -> selectionnerFournisseur());
        tablePanel.add(ThemeTerminal.createScrollPane(tableF), BorderLayout.CENTER);

        tabFourn.add(formPanel);
        tabFourn.add(tablePanel);

        // Tab 2 - Commandes
        JPanel tabCmd = new JPanel(new BorderLayout(0, 8));
        tabCmd.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel cmdBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        cmdBar.setBackground(ThemeTerminal.BG_PRIMARY);
        JButton btnNouvelleCmd = ThemeTerminal.createButton("+ Nouvelle Commande", ThemeTerminal.FG_GREEN);
        btnNouvelleCmd.addActionListener(e -> nouvelleCommande());
        JButton btnReception = ThemeTerminal.createButton("✓ Réceptionner", ThemeTerminal.FG_CYAN);
        btnReception.addActionListener(e -> receptionnerCommande());
        cmdBar.add(btnNouvelleCmd);
        cmdBar.add(btnReception);

        modelC = new DefaultTableModel(COLS_C, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableC = ThemeTerminal.createTable(new Object[0][0], COLS_C);
        tableC.setModel(modelC);

        tabCmd.add(cmdBar, BorderLayout.NORTH);
        tabCmd.add(ThemeTerminal.createScrollPane(tableC), BorderLayout.CENTER);

        tabs.addTab("  Fournisseurs  ", tabFourn);
        tabs.addTab("  Commandes  ", tabCmd);

        main.add(tabs, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Gestion des fournisseurs et commandes"), BorderLayout.SOUTH);
        add(main);
    }

    private void chargerFournisseurs() {
        modelF.setRowCount(0);
        for (Fournisseur f : SupermarcheService.getFournisseurs()) {
            modelF.addRow(new Object[]{
                    f.getCode(), f.getNom(), f.getTelephone(), f.getAdresse(),
                    f.getProduitsFournis().size()
            });
        }
    }

    private void chargerCommandes() {
        modelC.setRowCount(0);
        for (CommandeFournisseur c : SupermarcheService.getCommandes()) {
            modelC.addRow(new Object[]{
                    c.getNumeroCommande(),
                    new java.text.SimpleDateFormat("dd/MM/yyyy").format(c.getDate()),
                    c.getFournisseur().getNom(),
                    c.getListeProduits().size(),
                    String.format("%.0f", SupermarcheService.calculerMontantCommande(c)), // RG-CF4
                    c.getEtatCommande().name()
            });
        }
    }

    private void selectionnerFournisseur() {
        int row = tableF.getSelectedRow();
        if (row < 0) return;
        int code = (int) modelF.getValueAt(row, 0);
        for (Fournisseur f : SupermarcheService.getFournisseurs()) {
            if (f.getCode() == code) {
                fournisseurSelectionne = f;
                tfNom.setText(f.getNom());
                tfTelephone.setText(f.getTelephone());
                tfAdresse.setText(f.getAdresse());
                break;
            }
        }
    }

    private void ajouterFournisseur() {
        String nom = tfNom.getText().trim();
        String tel = tfTelephone.getText().trim();
        String adr = tfAdresse.getText().trim();
        if (nom.isEmpty()) { ThemeTerminal.showError(this, "Nom obligatoire."); return; }
        Fournisseur f = new Fournisseur(nom, tel, adr);
        SupermarcheService.ajouterFournisseur(f);
        chargerFournisseurs();
        viderFormulaire();
        ThemeTerminal.showInfo(this, "Fournisseur ajouté !");
    }

    private void modifierFournisseur() {
        if (fournisseurSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un fournisseur."); return; }
        fournisseurSelectionne.setNom(tfNom.getText().trim());
        fournisseurSelectionne.setTelephone(tfTelephone.getText().trim());
        fournisseurSelectionne.setAdresse(tfAdresse.getText().trim());
        chargerFournisseurs();
        viderFormulaire();
    }

    private void nouvelleCommande() {
        if (SupermarcheService.getFournisseurs().isEmpty()) {
            ThemeTerminal.showError(this, "Aucun fournisseur disponible.");
            return;
        }
        String[] noms = SupermarcheService.getFournisseurs().stream()
                .map(Fournisseur::getNom).toArray(String[]::new);
        String choix = (String) JOptionPane.showInputDialog(this,
                "Sélectionner le fournisseur :", "Nouvelle commande",
                JOptionPane.PLAIN_MESSAGE, null, noms, noms[0]);
        if (choix == null) return;
        Fournisseur f = null;
        for (Fournisseur ff : SupermarcheService.getFournisseurs())
            if (ff.getNom().equals(choix)) { f = ff; break; }
        if (f == null) return;
        CommandeFournisseur cmd = new CommandeFournisseur(f);
        // Ajouter quelques produits si disponibles
        for (Produit p : SupermarcheService.getProduits()) {
            cmd.ajouterProduit(p, 10);
            if (cmd.getListeProduits().size() >= 3) break;
        }
        SupermarcheService.confirmerCommande(cmd); // RG-CF1
        SupermarcheService.ajouterCommande(cmd);
        chargerCommandes();
        ThemeTerminal.showInfo(this, "Commande créée : CMD#" + cmd.getNumeroCommande());
    }

    private void receptionnerCommande() {
        int row = tableC.getSelectedRow();
        if (row < 0) { ThemeTerminal.showError(this, "Sélectionnez une commande."); return; }
        int numCmd = (int) modelC.getValueAt(row, 0);
        for (CommandeFournisseur c : SupermarcheService.getCommandes()) {
            if (c.getNumeroCommande() == numCmd) {
                if (c.getEtatCommande() == CommandeFournisseur.EtatCommande.LIVREE) {
                    ThemeTerminal.showInfo(this, "Commande déjà réceptionnée.");
                    return;
                }
                if (SupermarcheService.receptionnerCommande(c)) { // RG-CF2
                    chargerCommandes();
                    ThemeTerminal.showInfo(this, "Commande CMD#" + numCmd + " réceptionnée ! Stock mis à jour.");
                } else {
                    ThemeTerminal.showError(this, "Impossible : la commande doit être CONFIRMÉE avant réception.");
                }
                return;
            }
        }
    }

    private void supprimerFournisseur() {
        if (fournisseurSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un fournisseur."); return; }
        if (ThemeTerminal.showConfirm(this, "Supprimer le fournisseur '" + fournisseurSelectionne.getNom() + "' ?")) {
            SupermarcheService.getFournisseurs().remove(fournisseurSelectionne);
            chargerFournisseurs();
            viderFormulaire();
            ThemeTerminal.showInfo(this, "Fournisseur supprimé.");
        }
    }

    private void viderFormulaire() {
        tfNom.setText(""); tfTelephone.setText(""); tfAdresse.setText("");
        fournisseurSelectionne = null; tableF.clearSelection();
    }
}
