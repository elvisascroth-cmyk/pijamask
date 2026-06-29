package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.RapportService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FenetreRayon extends JFrame {
    private JTextField tfNomRayon;
    private JTable tableR, tableP;
    private DefaultTableModel modelR, modelP;
    private Rayon rayonSelectionne;

    private static final String[] COLS_R = {"CODE", "NOM DU RAYON", "RESPONSABLE", "NB PRODUITS", "VALEUR STOCK (F)"};
    private static final String[] COLS_P = {"REF", "DÉSIGNATION", "CATÉGORIE", "STOCK", "P.VENTE (F)"};

    public FenetreRayon() {
        initUI();
        chargerRayons();
    }

    private void initUI() {
        setTitle("GESTION DES RAYONS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 620);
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
        JLabel t = new JLabel("\uD83C\uDFAA  GESTION DES RAYONS", SwingConstants.CENTER);
        t.setFont(ThemeTerminal.FONT_MONO_LARGE);
        t.setForeground(ThemeTerminal.FG_GREEN);
        header.add(t, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        // Main split
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        split.setResizeWeight(0.5);
        split.setBackground(ThemeTerminal.BG_PRIMARY);
        split.setBorder(BorderFactory.createEmptyBorder());
        split.setDividerSize(4);

        // TOP - Rayons list + actions
        JPanel topPanel = new JPanel(new BorderLayout(0, 6));
        topPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel actionsBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actionsBar.setBackground(ThemeTerminal.BG_PRIMARY);
        JLabel nomLbl = ThemeTerminal.createLabel("Nom du rayon :");
        tfNomRayon = ThemeTerminal.createTextField();
        tfNomRayon.setPreferredSize(new Dimension(180, 28));
        JButton btnCreer = ThemeTerminal.createButton("+ Créer Rayon", ThemeTerminal.FG_GREEN);
        btnCreer.addActionListener(e -> creerRayon());
        JButton btnAffecterProduit = ThemeTerminal.createButton("+ Affecter Produit", ThemeTerminal.FG_YELLOW);
        btnAffecterProduit.addActionListener(e -> affecterProduit());
        JButton btnChangerResp = ThemeTerminal.createButton("↔ Changer Responsable", ThemeTerminal.FG_CYAN);
        btnChangerResp.addActionListener(e -> changerResponsable());
        JButton btnConsulter = ThemeTerminal.createButton("👁 Consulter", ThemeTerminal.FG_WHITE);
        btnConsulter.addActionListener(e -> consulterProduits());
        JButton btnSupprimerRayon = ThemeTerminal.createButton("✕ Supprimer Rayon", ThemeTerminal.FG_RED);
        btnSupprimerRayon.addActionListener(e -> supprimerRayon());
        actionsBar.add(nomLbl);
        actionsBar.add(tfNomRayon);
        actionsBar.add(btnCreer);
        actionsBar.add(btnAffecterProduit);
        actionsBar.add(btnChangerResp);
        actionsBar.add(btnConsulter);
        actionsBar.add(btnSupprimerRayon);

        modelR = new DefaultTableModel(COLS_R, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableR = ThemeTerminal.createTable(new Object[0][0], COLS_R);
        tableR.setModel(modelR);
        tableR.getSelectionModel().addListSelectionListener(e -> selectionnerRayon());

        JPanel rayonPanel = ThemeTerminal.createBorderedPanel("Liste des Rayons");
        rayonPanel.setLayout(new BorderLayout(0, 6));
        rayonPanel.add(actionsBar, BorderLayout.NORTH);
        rayonPanel.add(ThemeTerminal.createScrollPane(tableR), BorderLayout.CENTER);
        topPanel.add(rayonPanel, BorderLayout.CENTER);

        // BOTTOM - Produits du rayon
        JPanel botPanel = ThemeTerminal.createBorderedPanel("Produits du Rayon Sélectionné");
        botPanel.setLayout(new BorderLayout());
        modelP = new DefaultTableModel(COLS_P, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableP = ThemeTerminal.createTable(new Object[0][0], COLS_P);
        tableP.setModel(modelP);

        JPanel prodActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        prodActions.setBackground(ThemeTerminal.BG_PANEL);
        JButton btnRetirer = ThemeTerminal.createButton("✕ Retirer du Rayon", ThemeTerminal.FG_RED);
        btnRetirer.addActionListener(e -> retirerProduitRayon());
        prodActions.add(btnRetirer);

        botPanel.add(prodActions, BorderLayout.NORTH);
        botPanel.add(ThemeTerminal.createScrollPane(tableP), BorderLayout.CENTER);

        split.setTopComponent(topPanel);
        split.setBottomComponent(botPanel);
        main.add(split, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Organisation des rayons et produits"), BorderLayout.SOUTH);
        add(main);
    }

    private void chargerRayons() {
        modelR.setRowCount(0);
        for (Rayon r : SupermarcheService.getRayons()) {
            String resp = r.getResponsable() != null ?
                    r.getResponsable().getPrenom() + " " + r.getResponsable().getNom() : "Aucun";
            modelR.addRow(new Object[]{
                    r.getCodeRayon(), r.getNomRayon(), resp,
                    r.getListeProduits().size(),
                    String.format("%.0f", RapportService.calculerValeurRayon(r))
            });
        }
    }

    private void selectionnerRayon() {
        int row = tableR.getSelectedRow();
        if (row < 0) return;
        int code = (int) modelR.getValueAt(row, 0);
        for (Rayon r : SupermarcheService.getRayons()) {
            if (r.getCodeRayon() == code) {
                rayonSelectionne = r;
                chargerProduitsRayon(r);
                break;
            }
        }
    }

    private void chargerProduitsRayon(Rayon r) {
        modelP.setRowCount(0);
        for (Produit p : r.getListeProduits()) {
            modelP.addRow(new Object[]{
                    p.getReference(), p.getDesignation(), p.getCategorie(),
                    p.getQuantiteStock(), String.format("%.0f", p.getPrixVente())
            });
        }
    }

    private void creerRayon() {
        String nom = tfNomRayon.getText().trim();
        if (nom.isEmpty()) { ThemeTerminal.showError(this, "Saisissez un nom de rayon."); return; }
        ChefRayon chef = null;
        for (Employe e : SupermarcheService.getEmployes()) {
            if (e instanceof ChefRayon) { chef = (ChefRayon) e; break; }
        }
        Rayon r = new Rayon(nom, chef);
        SupermarcheService.ajouterRayon(r);
        chargerRayons();
        tfNomRayon.setText("");
        ThemeTerminal.showInfo(this, "Rayon '" + nom + "' créé !");
    }

    private void affecterProduit() {
        if (rayonSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un rayon."); return; }
        String refStr = JOptionPane.showInputDialog(this, "Référence du produit à affecter :");
        if (refStr == null) return;
        try {
            Produit p = SupermarcheService.rechercherProduit(Integer.parseInt(refStr.trim()));
            if (p == null) { ThemeTerminal.showError(this, "Produit introuvable."); return; }
            rayonSelectionne.ajouterProduit(p);
            chargerProduitsRayon(rayonSelectionne);
            chargerRayons();
            ThemeTerminal.showInfo(this, p.getDesignation() + " affecté au rayon " + rayonSelectionne.getNomRayon());
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Référence invalide.");
        }
    }

    private void changerResponsable() {
        if (rayonSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un rayon."); return; }
        java.util.List<ChefRayon> chefs = new java.util.ArrayList<>();
        for (Employe e : SupermarcheService.getEmployes())
            if (e instanceof ChefRayon) chefs.add((ChefRayon) e);
        if (chefs.isEmpty()) { ThemeTerminal.showError(this, "Aucun chef de rayon disponible."); return; }
        String[] noms = chefs.stream().map(c -> c.getPrenom() + " " + c.getNom()).toArray(String[]::new);
        String choix = (String) JOptionPane.showInputDialog(this, "Nouveau responsable :",
                "Changer Responsable", JOptionPane.PLAIN_MESSAGE, null, noms, noms[0]);
        if (choix == null) return;
        for (ChefRayon cr : chefs) {
            if ((cr.getPrenom() + " " + cr.getNom()).equals(choix)) {
                rayonSelectionne.setResponsable(cr);
                chargerRayons();
                ThemeTerminal.showInfo(this, "Responsable mis à jour !");
                return;
            }
        }
    }

    private void consulterProduits() {
        if (rayonSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un rayon."); return; }
        chargerProduitsRayon(rayonSelectionne);
    }

    private void supprimerRayon() {
        if (rayonSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un rayon."); return; }
        if (ThemeTerminal.showConfirm(this, "Supprimer le rayon '" + rayonSelectionne.getNomRayon() + "' ?\nSes produits seront désaffectés.")) {
            for (Produit p : new java.util.ArrayList<>(rayonSelectionne.getListeProduits())) {
                p.setRayon("Non affecte");
            }
            SupermarcheService.getRayons().remove(rayonSelectionne);
            rayonSelectionne = null;
            modelP.setRowCount(0);
            chargerRayons();
            ThemeTerminal.showInfo(this, "Rayon supprimé.");
        }
    }

    private void retirerProduitRayon() {
        if (rayonSelectionne == null) return;
        int row = tableP.getSelectedRow();
        if (row < 0) { ThemeTerminal.showError(this, "Sélectionnez un produit."); return; }
        int ref = (int) modelP.getValueAt(row, 0);
        Produit p = SupermarcheService.rechercherProduit(ref);
        if (p != null) {
            rayonSelectionne.retirerProduit(p);
            chargerProduitsRayon(rayonSelectionne);
            chargerRayons();
        }
    }
}
