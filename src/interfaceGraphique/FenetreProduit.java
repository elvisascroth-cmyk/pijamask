package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FenetreProduit extends JFrame {
    private JTextField tfRef, tfDesignation, tfPrixAchat, tfPrixVente, tfQuantite, tfSearch;
    private JComboBox<String> cbCategorie;
    private JTable table;
    private DefaultTableModel tableModel;
    private Produit produitSelectionne;

    private static final String[] COLS = {"REF", "DÉSIGNATION", "CATÉGORIE", "P.ACHAT (F)", "P.VENTE (F)", "STOCK", "RAYON"};

    public FenetreProduit() {
        initUI();
        chargerProduits();
    }

    private void initUI() {
        setTitle("GESTION DES PRODUITS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 620);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel main = new JPanel(new BorderLayout(0, 8));
        main.setBackground(ThemeTerminal.BG_PRIMARY);
        main.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Header
        JPanel header = buildHeader("GESTION DES PRODUITS", "\uD83D\uDCE6");
        main.add(header, BorderLayout.NORTH);

        // Split: left form, right table
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // Left - Formulaire
        JPanel formPanel = ThemeTerminal.createBorderedPanel("Informations Produit");
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 2;

        g.gridy = 0; g.gridx = 0;
        formPanel.add(ThemeTerminal.createLabel("Référence :"), g);
        g.gridy = 1;
        tfRef = ThemeTerminal.createTextField();
        formPanel.add(tfRef, g);

        g.gridy = 2;
        formPanel.add(ThemeTerminal.createLabel("Désignation :"), g);
        g.gridy = 3;
        tfDesignation = ThemeTerminal.createTextField();
        formPanel.add(tfDesignation, g);

        g.gridy = 4;
        formPanel.add(ThemeTerminal.createLabel("Catégorie :"), g);
        g.gridy = 5;
        cbCategorie = ThemeTerminal.createComboBox(new String[]{"General", "Frais", "Electronique", "Artisanal", "Boissons", "Hygiene"});
        formPanel.add(cbCategorie, g);

        g.gridy = 6;
        formPanel.add(ThemeTerminal.createLabel("Prix d'Achat (F CFA) :"), g);
        g.gridy = 7;
        tfPrixAchat = ThemeTerminal.createTextField();
        formPanel.add(tfPrixAchat, g);

        g.gridy = 8;
        formPanel.add(ThemeTerminal.createLabel("Prix de Vente (F CFA) :"), g);
        g.gridy = 9;
        tfPrixVente = ThemeTerminal.createTextField();
        formPanel.add(tfPrixVente, g);

        g.gridy = 10;
        formPanel.add(ThemeTerminal.createLabel("Quantité en Stock :"), g);
        g.gridy = 11;
        tfQuantite = ThemeTerminal.createTextField();
        formPanel.add(tfQuantite, g);

        g.gridy = 12;
        formPanel.add(ThemeTerminal.createSeparator(), g);

        // Boutons actions
        g.gridy = 13; g.gridwidth = 1;
        JButton btnAjouter = ThemeTerminal.createButton("+ Ajouter", ThemeTerminal.FG_GREEN);
        btnAjouter.addActionListener(e -> ajouterProduit());
        formPanel.add(btnAjouter, g);

        g.gridx = 1;
        JButton btnModifier = ThemeTerminal.createButton("✎ Modifier", ThemeTerminal.FG_YELLOW);
        btnModifier.addActionListener(e -> modifierProduit());
        formPanel.add(btnModifier, g);

        g.gridy = 14; g.gridx = 0;
        JButton btnSupprimer = ThemeTerminal.createButton("✕ Supprimer", ThemeTerminal.FG_RED);
        btnSupprimer.addActionListener(e -> supprimerProduit());
        formPanel.add(btnSupprimer, g);

        g.gridx = 1;
        JButton btnVider = ThemeTerminal.createButton("↺ Vider", ThemeTerminal.FG_CYAN);
        btnVider.addActionListener(e -> viderFormulaire());
        formPanel.add(btnVider, g);

        // Right - Table + Recherche
        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        rightPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Search bar
        JPanel searchPanel = ThemeTerminal.createBorderedPanel("Recherche");
        searchPanel.setLayout(new BorderLayout(6, 0));
        tfSearch = ThemeTerminal.createTextField();
        JButton btnSearch = ThemeTerminal.createButton("🔍 Chercher", ThemeTerminal.FG_CYAN);
        btnSearch.addActionListener(e -> rechercherProduit());
        JButton btnReset = ThemeTerminal.createButton("↺ Tous", ThemeTerminal.FG_WHITE);
        btnReset.addActionListener(e -> chargerProduits());
        JPanel searchBtns = new JPanel(new GridLayout(1, 2, 4, 0));
        searchBtns.setBackground(ThemeTerminal.BG_PANEL);
        searchBtns.add(btnSearch);
        searchBtns.add(btnReset);
        searchPanel.add(ThemeTerminal.createLabel("Désignation : "), BorderLayout.WEST);
        searchPanel.add(tfSearch, BorderLayout.CENTER);
        searchPanel.add(searchBtns, BorderLayout.EAST);

        // Table
        tableModel = new DefaultTableModel(COLS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = ThemeTerminal.createTable(new Object[0][0], COLS);
        table.setModel(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> selectionnerProduit());

        JScrollPane scrollPane = ThemeTerminal.createScrollPane(table);

        rightPanel.add(searchPanel, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        center.add(formPanel);
        center.add(rightPanel);
        main.add(center, BorderLayout.CENTER);

        // Bottom info
        JLabel infoLabel = new JLabel("  Cliquez sur un produit dans le tableau pour le sélectionner");
        infoLabel.setFont(ThemeTerminal.FONT_MONO_SMALL);
        infoLabel.setForeground(ThemeTerminal.BORDER_ACCENT);
        main.add(infoLabel, BorderLayout.SOUTH);

        add(main);
    }

    private JPanel buildHeader(String title, String icon) {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(ThemeTerminal.BG_SECONDARY);
        h.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        JLabel lbl = new JLabel(icon + "  " + title, SwingConstants.CENTER);
        lbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        lbl.setForeground(ThemeTerminal.FG_CYAN);
        h.add(lbl, BorderLayout.CENTER);
        return h;
    }

    private void chargerProduits() {
        tableModel.setRowCount(0);
        for (Produit p : SupermarcheService.getProduits()) {
            tableModel.addRow(new Object[]{
                    p.getReference(), p.getDesignation(), p.getCategorie(),
                    String.format("%.0f", p.getPrixAchat()),
                    String.format("%.0f", p.getPrixVente()),
                    p.getQuantiteStock(), p.getRayon()
            });
        }
    }

    private void selectionnerProduit() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int ref = (int) tableModel.getValueAt(row, 0);
        produitSelectionne = SupermarcheService.rechercherProduit(ref);
        if (produitSelectionne != null) {
            tfRef.setText(String.valueOf(produitSelectionne.getReference()));
            tfDesignation.setText(produitSelectionne.getDesignation());
            tfPrixAchat.setText(String.valueOf((int) produitSelectionne.getPrixAchat()));
            tfPrixVente.setText(String.valueOf((int) produitSelectionne.getPrixVente()));
            tfQuantite.setText(String.valueOf(produitSelectionne.getQuantiteStock()));
            cbCategorie.setSelectedItem(produitSelectionne.getCategorie());
        }
    }

    private void ajouterProduit() {
        try {
            int ref = Integer.parseInt(tfRef.getText().trim());
            String des = tfDesignation.getText().trim();
            double pa = Double.parseDouble(tfPrixAchat.getText().trim());
            double pv = Double.parseDouble(tfPrixVente.getText().trim());
            int qte = Integer.parseInt(tfQuantite.getText().trim());
            if (des.isEmpty()) { ThemeTerminal.showError(this, "Désignation obligatoire."); return; }
            Produit p = new Produit(ref, des, pa, pv, qte);
            p.setCategorie((String) cbCategorie.getSelectedItem());
            SupermarcheService.ajouterProduit(p);
            chargerProduits();
            viderFormulaire();
            ThemeTerminal.showInfo(this, "Produit ajouté avec succès !");
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Valeurs numériques invalides.");
        }
    }

    private void modifierProduit() {
        if (produitSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un produit."); return; }
        try {
            String des = tfDesignation.getText().trim();
            double pa = Double.parseDouble(tfPrixAchat.getText().trim());
            double pv = Double.parseDouble(tfPrixVente.getText().trim());
            int qte = Integer.parseInt(tfQuantite.getText().trim());
            produitSelectionne.setDesignation(des);
            produitSelectionne.modifierPrix(pa, pv);
            produitSelectionne.setQuantiteStock(qte);
            produitSelectionne.setCategorie((String) cbCategorie.getSelectedItem());
            chargerProduits();
            viderFormulaire();
            ThemeTerminal.showInfo(this, "Produit modifié avec succès !");
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Valeurs numériques invalides.");
        }
    }

    private void supprimerProduit() {
        if (produitSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un produit."); return; }
        if (ThemeTerminal.showConfirm(this, "Supprimer " + produitSelectionne.getDesignation() + " ?")) {
            SupermarcheService.supprimerProduit(produitSelectionne.getReference());
            chargerProduits();
            viderFormulaire();
        }
    }

    private void rechercherProduit() {
        String terme = tfSearch.getText().trim();
        if (terme.isEmpty()) { chargerProduits(); return; }
        tableModel.setRowCount(0);
        for (Produit p : SupermarcheService.getProduits()) {
            if (p.getDesignation().toLowerCase().contains(terme.toLowerCase())
                    || String.valueOf(p.getReference()).contains(terme)) {
                tableModel.addRow(new Object[]{
                        p.getReference(), p.getDesignation(), p.getCategorie(),
                        String.format("%.0f", p.getPrixAchat()),
                        String.format("%.0f", p.getPrixVente()),
                        p.getQuantiteStock(), p.getRayon()
                });
            }
        }
    }

    private void viderFormulaire() {
        tfRef.setText(""); tfDesignation.setText(""); tfPrixAchat.setText("");
        tfPrixVente.setText(""); tfQuantite.setText(""); tfSearch.setText("");
        produitSelectionne = null;
        table.clearSelection();
    }
}
