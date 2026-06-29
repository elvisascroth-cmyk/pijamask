package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.VenteService;
import service.PaiementService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FenetreCaisse extends JFrame {
    private JTextField tfRefProduit, tfQuantite, tfMontantRecu;
    private JLabel lblTotal, lblClient, lblCaissier, lblMonnaie;
    private JTextArea taRecap;
    private JTable tablePanier;
    private DefaultTableModel modelPanier;
    private JRadioButton rbEspeces, rbCarte, rbMobile;
    private JComboBox<String> cbClient;
    private Vente venteEnCours;
    private Caissier caissier;

    private static final String[] COLS_PANIER = {"REF", "DÉSIGNATION", "P.UNIT (F)", "QTÉ", "TOTAL (F)"};

    public FenetreCaisse() {
        initCaissier();
        initUI();
        nouvelleVente();
    }

    private void initCaissier() {
        ArrayList<Caissier> caissiers = SupermarcheService.getSupermarche().getCaissiers();
        if (!caissiers.isEmpty()) {
            caissier = caissiers.get(0);
        } else {
            // Créer un caissier par défaut
            caissier = new Caissier(999, "CAISSE", "Operateur", 150000, 1);
        }
        caissier.ouvrirCaisse();
    }

    private void initUI() {
        setTitle("MODULE CAISSE - VENTE");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel main = new JPanel(new BorderLayout(0, 8));
        main.setBackground(ThemeTerminal.BG_PRIMARY);
        main.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // === HEADER ===
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ThemeTerminal.BG_SECONDARY);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        JLabel titleLbl = new JLabel("\uD83D\uDCB0  CAISSE - MODULE DE VENTE", SwingConstants.CENTER);
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_YELLOW);
        lblCaissier = new JLabel("Caissier : " + caissier.getPrenom() + " " + caissier.getNom()
                + " | Caisse #" + caissier.getNumeroCaisse());
        lblCaissier.setFont(ThemeTerminal.FONT_MONO);
        lblCaissier.setForeground(ThemeTerminal.FG_GREEN);
        header.add(titleLbl, BorderLayout.CENTER);
        header.add(lblCaissier, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        // === CENTER ===
        JPanel center = new JPanel(new GridLayout(1, 3, 8, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // --- LEFT: Scan produit + Panier ---
        JPanel leftPanel = new JPanel(new BorderLayout(0, 8));
        leftPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Scan panel
        JPanel scanPanel = ThemeTerminal.createBorderedPanel("Scanner Produit");
        scanPanel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 2;

        g.gridy = 0; scanPanel.add(ThemeTerminal.createLabel("Référence produit :"), g);
        g.gridy = 1;
        JPanel refRow = new JPanel(new BorderLayout(4, 0));
        refRow.setBackground(ThemeTerminal.BG_PANEL);
        tfRefProduit = ThemeTerminal.createTextField();
        JButton btnScan = ThemeTerminal.createButton("AJOUTER", ThemeTerminal.FG_GREEN);
        btnScan.setPreferredSize(new Dimension(90, 28));
        btnScan.addActionListener(e -> ajouterProduitPanier());
        tfRefProduit.addActionListener(e -> ajouterProduitPanier());
        refRow.add(tfRefProduit, BorderLayout.CENTER);
        refRow.add(btnScan, BorderLayout.EAST);
        scanPanel.add(refRow, g);

        g.gridy = 2; scanPanel.add(ThemeTerminal.createLabel("Quantité :"), g);
        g.gridy = 3;
        tfQuantite = ThemeTerminal.createTextField();
        tfQuantite.setText("1");
        scanPanel.add(tfQuantite, g);

        g.gridy = 4; g.gridwidth = 2;
        JButton btnRetirer = ThemeTerminal.createButton("✕ Retirer du panier", ThemeTerminal.FG_RED);
        btnRetirer.addActionListener(e -> retirerDuPanier());
        scanPanel.add(btnRetirer, g);

        g.gridy = 5;
        JButton btnNouvVente = ThemeTerminal.createButton("↺ Nouvelle Vente", ThemeTerminal.FG_CYAN);
        btnNouvVente.addActionListener(e -> nouvelleVente());
        scanPanel.add(btnNouvVente, g);

        // Client panel
        JPanel clientPanel = ThemeTerminal.createBorderedPanel("Client (optionnel)");
        clientPanel.setLayout(new BorderLayout(4, 0));
        String[] clientNoms = buildClientsList();
        cbClient = ThemeTerminal.createComboBox(clientNoms);
        lblClient = ThemeTerminal.createLabel("Client anonyme");
        lblClient.setForeground(ThemeTerminal.FG_CYAN);
        clientPanel.add(ThemeTerminal.createLabel("Client : "), BorderLayout.WEST);
        clientPanel.add(cbClient, BorderLayout.CENTER);

        // Panier table
        JPanel panierPanel = ThemeTerminal.createBorderedPanel("Panier");
        panierPanel.setLayout(new BorderLayout());
        modelPanier = new DefaultTableModel(COLS_PANIER, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablePanier = ThemeTerminal.createTable(new Object[0][0], COLS_PANIER);
        tablePanier.setModel(modelPanier);
        panierPanel.add(ThemeTerminal.createScrollPane(tablePanier), BorderLayout.CENTER);

        leftPanel.add(scanPanel, BorderLayout.NORTH);
        leftPanel.add(panierPanel, BorderLayout.CENTER);
        leftPanel.add(clientPanel, BorderLayout.SOUTH);

        // --- CENTER-MIDDLE: Récap + Total ---
        JPanel midPanel = new JPanel(new BorderLayout(0, 8));
        midPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel totalPanel = ThemeTerminal.createBorderedPanel("Montant Total");
        totalPanel.setLayout(new BoxLayout(totalPanel, BoxLayout.Y_AXIS));
        totalPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.FG_YELLOW, 2),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));

        JLabel totalTitre = new JLabel("TOTAL À PAYER", SwingConstants.CENTER);
        totalTitre.setFont(ThemeTerminal.FONT_MONO_BOLD);
        totalTitre.setForeground(ThemeTerminal.FG_WHITE);
        totalTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblTotal = new JLabel("0 F CFA", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Courier New", Font.BOLD, 28));
        lblTotal.setForeground(ThemeTerminal.FG_YELLOW);
        lblTotal.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel separateur = new JLabel("─".repeat(30), SwingConstants.CENTER);
        separateur.setFont(ThemeTerminal.FONT_MONO_SMALL);
        separateur.setForeground(ThemeTerminal.BORDER_COLOR);
        separateur.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelMonnaie = new JLabel("Monnaie à rendre :", SwingConstants.CENTER);
        labelMonnaie.setFont(ThemeTerminal.FONT_MONO);
        labelMonnaie.setForeground(ThemeTerminal.FG_WHITE);
        labelMonnaie.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblMonnaie = new JLabel("0 F CFA", SwingConstants.CENTER);
        lblMonnaie.setFont(ThemeTerminal.FONT_MONO_LARGE);
        lblMonnaie.setForeground(ThemeTerminal.FG_GREEN);
        lblMonnaie.setAlignmentX(Component.CENTER_ALIGNMENT);

        totalPanel.add(totalTitre);
        totalPanel.add(Box.createVerticalStrut(8));
        totalPanel.add(lblTotal);
        totalPanel.add(Box.createVerticalStrut(12));
        totalPanel.add(separateur);
        totalPanel.add(Box.createVerticalStrut(12));
        totalPanel.add(labelMonnaie);
        totalPanel.add(Box.createVerticalStrut(4));
        totalPanel.add(lblMonnaie);

        // Recap produits
        JPanel recapPanel = ThemeTerminal.createBorderedPanel("Récapitulatif Vente");
        recapPanel.setLayout(new BorderLayout());
        taRecap = ThemeTerminal.createTextArea();
        taRecap.setEditable(false);
        recapPanel.add(ThemeTerminal.createScrollPane(taRecap), BorderLayout.CENTER);

        midPanel.add(totalPanel, BorderLayout.NORTH);
        midPanel.add(recapPanel, BorderLayout.CENTER);

        // --- RIGHT: Paiement ---
        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        rightPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel paiementPanel = ThemeTerminal.createBorderedPanel("Mode de Paiement");
        paiementPanel.setLayout(new BoxLayout(paiementPanel, BoxLayout.Y_AXIS));
        paiementPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        JLabel modeLbl = new JLabel("Sélectionner le mode :");
        modeLbl.setFont(ThemeTerminal.FONT_MONO_BOLD);
        modeLbl.setForeground(ThemeTerminal.FG_WHITE);
        modeLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        ButtonGroup bg = new ButtonGroup();
        rbEspeces = createRadio("( ) Espèces", ThemeTerminal.FG_GREEN);
        rbCarte = createRadio("( ) Carte bancaire", ThemeTerminal.FG_CYAN);
        rbMobile = createRadio("( ) Mobile Money", ThemeTerminal.FG_YELLOW);
        rbEspeces.setSelected(true);
        bg.add(rbEspeces); bg.add(rbCarte); bg.add(rbMobile);

        JLabel montantLbl = new JLabel("Montant reçu (F CFA) :");
        montantLbl.setFont(ThemeTerminal.FONT_MONO_BOLD);
        montantLbl.setForeground(ThemeTerminal.FG_WHITE);
        montantLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        tfMontantRecu = ThemeTerminal.createTextField();
        tfMontantRecu.setAlignmentX(Component.LEFT_ALIGNMENT);
        tfMontantRecu.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        tfMontantRecu.addCaretListener(e -> calculerMonnaiePreview());

        JButton btnValider = ThemeTerminal.createButton("✓ VALIDER PAIEMENT", ThemeTerminal.FG_GREEN);
        btnValider.setFont(ThemeTerminal.FONT_MONO_LARGE);
        btnValider.setPreferredSize(new Dimension(240, 48));
        btnValider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnValider.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnValider.addActionListener(e -> validerPaiement());

        paiementPanel.add(modeLbl);
        paiementPanel.add(Box.createVerticalStrut(10));
        paiementPanel.add(rbEspeces);
        paiementPanel.add(Box.createVerticalStrut(6));
        paiementPanel.add(rbCarte);
        paiementPanel.add(Box.createVerticalStrut(6));
        paiementPanel.add(rbMobile);
        paiementPanel.add(Box.createVerticalStrut(16));
        paiementPanel.add(montantLbl);
        paiementPanel.add(Box.createVerticalStrut(6));
        paiementPanel.add(tfMontantRecu);
        paiementPanel.add(Box.createVerticalStrut(20));
        paiementPanel.add(btnValider);

        // Num vente
        JPanel numPanel = ThemeTerminal.createBorderedPanel("Infos Vente");
        numPanel.setLayout(new BoxLayout(numPanel, BoxLayout.Y_AXIS));
        numPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        JLabel nbVentesLbl = ThemeTerminal.createLabel("Ventes du jour :");
        nbVentesLbl.setForeground(ThemeTerminal.FG_CYAN);
        JLabel nbVal = ThemeTerminal.createLabel("  " + SupermarcheService.getNombreVentesJour());
        nbVal.setForeground(ThemeTerminal.FG_YELLOW);
        JLabel caLbl = ThemeTerminal.createLabel("CA aujourd'hui :");
        caLbl.setForeground(ThemeTerminal.FG_CYAN);
        JLabel caVal = ThemeTerminal.createLabel("  " + String.format("%.0f F CFA",
                SupermarcheService.getChiffreAffairesJour()));
        caVal.setForeground(ThemeTerminal.FG_YELLOW);

        numPanel.add(nbVentesLbl);
        numPanel.add(nbVal);
        numPanel.add(Box.createVerticalStrut(6));
        numPanel.add(caLbl);
        numPanel.add(caVal);

        rightPanel.add(paiementPanel, BorderLayout.CENTER);
        rightPanel.add(numPanel, BorderLayout.SOUTH);

        center.add(leftPanel);
        center.add(midPanel);
        center.add(rightPanel);
        main.add(center, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Module Caisse — scanner ou saisir la référence produit"), BorderLayout.SOUTH);
        add(main);
    }

    private JRadioButton createRadio(String text, Color color) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(ThemeTerminal.FONT_MONO_BOLD);
        rb.setForeground(color);
        rb.setBackground(ThemeTerminal.BG_PANEL);
        rb.setAlignmentX(Component.LEFT_ALIGNMENT);
        return rb;
    }

    private String[] buildClientsList() {
        java.util.List<String> noms = new java.util.ArrayList<>();
        noms.add("-- Client Anonyme --");
        for (Client c : SupermarcheService.getClients()) noms.add(c.getNom());
        return noms.toArray(new String[0]);
    }

    private void nouvelleVente() {
        venteEnCours = new Vente(null, caissier);
        modelPanier.setRowCount(0);
        taRecap.setText("Vente démarrée. Scannez les produits...\n");
        lblTotal.setText("0 F CFA");
        lblMonnaie.setText("0 F CFA");
        tfRefProduit.setText("");
        tfQuantite.setText("1");
        tfMontantRecu.setText("");
        cbClient.setSelectedIndex(0);
        tfRefProduit.requestFocus();
    }

    private void ajouterProduitPanier() {
        String refStr = tfRefProduit.getText().trim();
        if (refStr.isEmpty()) return;
        try {
            int ref = Integer.parseInt(refStr);
            Produit p = SupermarcheService.rechercherProduit(ref);
            if (p == null) { ThemeTerminal.showError(this, "Produit REF#" + ref + " introuvable."); return; }
            int qte = 1;
            try { qte = Integer.parseInt(tfQuantite.getText().trim()); } catch (Exception e) {}
            if (qte <= 0) qte = 1;
            if (p.getQuantiteStock() < qte) {
                ThemeTerminal.showError(this, "Stock insuffisant ! Disponible : " + p.getQuantiteStock());
                return;
            }
            if (!VenteService.ajouterProduitAuPanier(venteEnCours, p, qte)) {
                ThemeTerminal.showError(this, "Stock insuffisant ! Disponible : " + p.getQuantiteStock());
                return;
            }
            rafraichirPanier();
            tfRefProduit.setText("");
            tfQuantite.setText("1");
            tfRefProduit.requestFocus();
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Référence invalide.");
        }
    }

    private void rafraichirPanier() {
        modelPanier.setRowCount(0);
        StringBuilder recapSb = new StringBuilder();
        recapSb.append(String.format("%-24s %6s %10s %10s\n", "ARTICLE", "QTE", "P.UNIT", "TOTAL"));
        recapSb.append("-".repeat(52)).append("\n");
        for (Produit p : venteEnCours.getPanier()) {
            int qte = venteEnCours.getQuantites().getOrDefault(p.getReference(), 1);
            double total = p.getPrixVente() * qte;
            modelPanier.addRow(new Object[]{
                    p.getReference(), p.getDesignation(),
                    String.format("%.0f", p.getPrixVente()), qte, String.format("%.0f", total)
            });
            recapSb.append(String.format("%-24s %6d %10.0f %10.0f\n",
                    p.getDesignation().length() > 24 ? p.getDesignation().substring(0, 21) + "..." : p.getDesignation(),
                    qte, p.getPrixVente(), total));
        }
        double total = VenteService.calculerTotal(venteEnCours);
        recapSb.append("=".repeat(52)).append("\n");
        recapSb.append(String.format("%-36s %14.0f\n", "TOTAL :", total));
        taRecap.setText(recapSb.toString());
        lblTotal.setText(String.format("%.0f F CFA", total));
        calculerMonnaiePreview();
    }

    private void calculerMonnaiePreview() {
        try {
            double montant = Double.parseDouble(tfMontantRecu.getText().trim());
            double total = venteEnCours != null ? VenteService.calculerTotal(venteEnCours) : 0;
            double monnaie = PaiementService.calculerMonnaiePrevisionnelle(venteEnCours, montant);
            lblMonnaie.setText(String.format("%.0f F CFA", monnaie));
            lblMonnaie.setForeground(monnaie >= 0 ? ThemeTerminal.FG_GREEN : ThemeTerminal.FG_RED);
        } catch (NumberFormatException ex) {
            lblMonnaie.setText("0 F CFA");
        }
    }

    private void retirerDuPanier() {
        int row = tablePanier.getSelectedRow();
        if (row < 0) { ThemeTerminal.showError(this, "Sélectionnez un produit dans le panier."); return; }
        int ref = (int) modelPanier.getValueAt(row, 0);
        Produit p = SupermarcheService.rechercherProduit(ref);
        if (p != null) {
            VenteService.retirerProduitDuPanier(venteEnCours, p);
            rafraichirPanier();
        }
    }

    private void validerPaiement() {
        if (venteEnCours == null || venteEnCours.getPanier().isEmpty()) {
            ThemeTerminal.showError(this, "Le panier est vide !");
            return;
        }
        double total = VenteService.calculerTotal(venteEnCours);
        String montantStr = tfMontantRecu.getText().trim();
        if (montantStr.isEmpty()) {
            ThemeTerminal.showError(this, "Saisissez le montant reçu.");
            return;
        }
        double montant;
        try { montant = Double.parseDouble(montantStr); }
        catch (NumberFormatException ex) { ThemeTerminal.showError(this, "Montant invalide."); return; }

        if (montant < total) {
            ThemeTerminal.showError(this, "Montant insuffisant !\nTotal : " + String.format("%.0f", total)
                    + " F CFA\nReçu : " + String.format("%.0f", montant) + " F CFA");
            return;
        }

        // Déterminer le client sélectionné
        int clientIdx = cbClient.getSelectedIndex();
        if (clientIdx > 0) {
            String clientNom = (String) cbClient.getSelectedItem();
            venteEnCours.setClient(SupermarcheService.rechercherClientParNom(clientNom));
        }

        // Valider la vente via VenteService (RG-V4 : retire le stock, attribue les points)
        if (!VenteService.validerVente(venteEnCours)) {
            ThemeTerminal.showError(this, "Erreur : stock insuffisant pour certains articles.");
            return;
        }

        // Déterminer le mode de paiement
        Paiement.ModePaiement mode = Paiement.ModePaiement.ESPECES;
        if (rbCarte.isSelected()) mode = Paiement.ModePaiement.CARTE_BANCAIRE;
        else if (rbMobile.isSelected()) mode = Paiement.ModePaiement.MOBILE_MONEY;

        Paiement paiement = new Paiement(montant, mode, venteEnCours);
        PaiementService.validerPaiement(paiement); // RG-P1 : valider le montant reçu

        // Enregistrer la vente
        SupermarcheService.enregistrerVente(venteEnCours);

        // Générer la facture
        Facture facture = new Facture(venteEnCours, paiement);

        // Message succès
        double monnaie = PaiementService.calculerMonnaie(paiement); // RG-P2
        String msg = "✓ Paiement validé avec succès.\n" +
                "─────────────────────────────\n" +
                "Total       : " + String.format("%.0f F CFA", total) + "\n" +
                "Reçu        : " + String.format("%.0f F CFA", montant) + "\n" +
                "Monnaie     : " + String.format("%.0f F CFA", monnaie) + "\n" +
                "─────────────────────────────\n" +
                "Facture prête à être imprimée.";
        ThemeTerminal.showInfo(this, msg);

        // Ouvrir la fenêtre de facture
        Vente venteFinale = venteEnCours;
        Paiement paiementFinal = paiement;
        Facture factureFinale = facture;
        SwingUtilities.invokeLater(() -> {
            new FenetreFacture(factureFinale).setVisible(true);
        });

        nouvelleVente();
    }
}
