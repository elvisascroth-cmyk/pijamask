package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.StockService;
import service.VenteService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {
    private JLabel lblCA, lblVentes, lblStock, lblClients, lblEmployes;
    private JTable tableProdFaible, tableTopProd;
    private DefaultTableModel modelFaible, modelTop;
    private Timer refreshTimer;

    public Dashboard() {
        initUI();
        chargerDonnees();
        startRefresh();
    }

    private void initUI() {
        setTitle("TABLEAU DE BORD - DIRECTION");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1150, 720);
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
                BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        JLabel titleLbl = new JLabel("\uD83D\uDCCA  TABLEAU DE BORD DIRECTION", SwingConstants.CENTER);
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_CYAN);
        JButton btnRefresh = ThemeTerminal.createButton("↺ Actualiser", ThemeTerminal.FG_GREEN);
        btnRefresh.addActionListener(e -> chargerDonnees());
        header.add(titleLbl, BorderLayout.CENTER);
        header.add(btnRefresh, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        // === KPIS CARDS ===
        JPanel kpiPanel = new JPanel(new GridLayout(1, 5, 8, 0));
        kpiPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        lblCA = makeKpiCard("CHIFFRE D'AFFAIRES", "0 F CFA", ThemeTerminal.FG_YELLOW, kpiPanel);
        lblVentes = makeKpiCard("VENTES TOTALES", "0", ThemeTerminal.FG_GREEN, kpiPanel);
        lblStock = makeKpiCard("VALEUR STOCK", "0 F CFA", ThemeTerminal.FG_CYAN, kpiPanel);
        lblClients = makeKpiCard("CLIENTS", "0", ThemeTerminal.FG_PURPLE, kpiPanel);
        lblEmployes = makeKpiCard("EMPLOYÉS", "0", ThemeTerminal.FG_ORANGE, kpiPanel);

        // === CENTER - Tables ===
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 8, 0));
        centerPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Produits en stock faible
        JPanel panelFaible = ThemeTerminal.createBorderedPanel("⚠ Stock Faible / Alertes");
        panelFaible.setLayout(new BorderLayout());
        panelFaible.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.FG_RED, 1),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)));
        modelFaible = new DefaultTableModel(new String[]{"PRODUIT", "STOCK", "SEUIL"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableProdFaible = ThemeTerminal.createTable(new Object[0][0], new String[]{"PRODUIT", "STOCK", "SEUIL"});
        tableProdFaible.setModel(modelFaible);
        panelFaible.add(ThemeTerminal.createScrollPane(tableProdFaible), BorderLayout.CENTER);

        // Top produits vendus
        JPanel panelTop = ThemeTerminal.createBorderedPanel("🏆 Top Produits");
        panelTop.setLayout(new BorderLayout());
        panelTop.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.FG_YELLOW, 1),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)));
        modelTop = new DefaultTableModel(new String[]{"PRODUIT", "P.VENTE (F)", "STOCK", "VALEUR (F)"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableTopProd = ThemeTerminal.createTable(new Object[0][0], new String[]{"PRODUIT", "P.VENTE (F)", "STOCK", "VALEUR (F)"});
        tableTopProd.setModel(modelTop);
        panelTop.add(ThemeTerminal.createScrollPane(tableTopProd), BorderLayout.CENTER);

        // Résumé des ventes récentes
        JPanel panelVentes = ThemeTerminal.createBorderedPanel("📈 Ventes Récentes");
        panelVentes.setLayout(new BorderLayout());
        panelVentes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.FG_GREEN, 1),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)));
        DefaultTableModel modelVentes = new DefaultTableModel(
                new String[]{"N° VENTE", "DATE", "TOTAL (F)", "VALIDÉE"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tableVentes = ThemeTerminal.createTable(new Object[0][0],
                new String[]{"N° VENTE", "DATE", "TOTAL (F)", "VALIDÉE"});
        tableVentes.setModel(modelVentes);

        // Remplir les ventes
        ArrayList<Vente> ventes = SupermarcheService.getVentes();
        int startIdx = Math.max(0, ventes.size() - 15);
        for (int i = ventes.size() - 1; i >= startIdx; i--) {
            Vente v = ventes.get(i);
            modelVentes.addRow(new Object[]{
                    String.format("%04d", v.getNumeroVente()),
                    new java.text.SimpleDateFormat("dd/MM HH:mm").format(v.getDate()),
                    String.format("%.0f", VenteService.calculerTotal(v)),
                    v.isValidee() ? "✓ OUI" : "✗ NON"
            });
        }
        panelVentes.add(ThemeTerminal.createScrollPane(tableVentes), BorderLayout.CENTER);

        centerPanel.add(panelFaible);
        centerPanel.add(panelTop);
        centerPanel.add(panelVentes);

        // === BOTTOM - Statistiques texte ===
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        bottomPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Stats employés
        JPanel empPanel = ThemeTerminal.createBorderedPanel("👤 Répartition du Personnel");
        empPanel.setLayout(new BorderLayout());
        JTextArea taEmployes = ThemeTerminal.createTextArea();
        taEmployes.setEditable(false);
        StringBuilder sbEmp = new StringBuilder();
        int caissiers = 0, mag = 0, chefs = 0, compt = 0, dir = 0;
        for (Employe e : SupermarcheService.getEmployes()) {
            if (e instanceof Caissier) caissiers++;
            else if (e instanceof Magasinier) mag++;
            else if (e instanceof ChefRayon) chefs++;
            else if (e instanceof Comptable) compt++;
            else if (e instanceof Directeur) dir++;
        }
        sbEmp.append(String.format("  Caissiers    : %3d\n", caissiers));
        sbEmp.append(String.format("  Magasiniers  : %3d\n", mag));
        sbEmp.append(String.format("  Chefs Rayon  : %3d\n", chefs));
        sbEmp.append(String.format("  Comptables   : %3d\n", compt));
        sbEmp.append(String.format("  Directeurs   : %3d\n", dir));
        sbEmp.append("-".repeat(30)).append("\n");
        sbEmp.append(String.format("  TOTAL        : %3d\n", SupermarcheService.getEmployes().size()));
        taEmployes.setText(sbEmp.toString());
        empPanel.add(ThemeTerminal.createScrollPane(taEmployes), BorderLayout.CENTER);

        // Produits par catégorie
        JPanel catPanel = ThemeTerminal.createBorderedPanel("📦 Stock par Catégorie");
        catPanel.setLayout(new BorderLayout());
        JTextArea taCat = ThemeTerminal.createTextArea();
        taCat.setEditable(false);
        java.util.Map<String, Integer> catCounts = new java.util.LinkedHashMap<>();
        java.util.Map<String, Double> catValeurs = new java.util.LinkedHashMap<>();
        for (Produit p : SupermarcheService.getProduits()) {
            String cat = p.getCategorie();
            catCounts.merge(cat, 1, Integer::sum);
            catValeurs.merge(cat, p.getPrixVente() * p.getQuantiteStock(), Double::sum);
        }
        StringBuilder sbCat = new StringBuilder();
        for (String cat : catCounts.keySet()) {
            sbCat.append(String.format("  %-14s : %3d produits | %.0f F CFA\n",
                    cat, catCounts.get(cat), catValeurs.getOrDefault(cat, 0.0)));
        }
        if (sbCat.length() == 0) sbCat.append("  Aucun produit enregistré.");
        taCat.setText(sbCat.toString());
        catPanel.add(ThemeTerminal.createScrollPane(taCat), BorderLayout.CENTER);

        bottomPanel.add(empPanel);
        bottomPanel.add(catPanel);

        // Assemblage vertical
        JPanel contentPanel = new JPanel(new GridLayout(3, 1, 0, 8));
        contentPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        contentPanel.add(kpiPanel);
        contentPanel.add(centerPanel);
        contentPanel.add(bottomPanel);

        main.add(contentPanel, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Tableau de bord — données en temps réel (actualisation auto)"), BorderLayout.SOUTH);
        add(main);
    }

    private JLabel makeKpiCard(String titre, String valeur, Color accent, JPanel parent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(ThemeTerminal.BG_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        JLabel tLbl = new JLabel(titre, SwingConstants.CENTER);
        tLbl.setFont(ThemeTerminal.FONT_MONO_SMALL);
        tLbl.setForeground(ThemeTerminal.FG_WHITE);

        JLabel vLbl = new JLabel(valeur, SwingConstants.CENTER);
        vLbl.setFont(ThemeTerminal.FONT_MONO_BOLD);
        vLbl.setForeground(accent);

        card.add(tLbl, BorderLayout.NORTH);
        card.add(vLbl, BorderLayout.CENTER);
        parent.add(card);
        return vLbl;
    }

    private void chargerDonnees() {
        lblCA.setText(String.format("%.0f F CFA", SupermarcheService.getChiffreAffaires()));
        lblVentes.setText(String.valueOf(SupermarcheService.getVentes().size()));
        lblStock.setText(String.format("%.0f F CFA", SupermarcheService.getValeurTotaleStock()));
        lblClients.setText(String.valueOf(SupermarcheService.getClients().size()));
        lblEmployes.setText(String.valueOf(SupermarcheService.getEmployes().size()));

        // Stock faible
        modelFaible.setRowCount(0);
        int seuil = StockService.SEUIL_STOCK_MINIMUM; // RG-S0
        for (Produit p : SupermarcheService.getProduitsCritiques()) {
            modelFaible.addRow(new Object[]{p.getDesignation(), p.getQuantiteStock(), seuil});
        }
        // Produits expirés
        for (Produit p : SupermarcheService.getProduitsExpires()) {
            modelFaible.addRow(new Object[]{p.getDesignation() + " [EXPIRÉ]", p.getQuantiteStock(), "!"});
        }

        // Top produits
        modelTop.setRowCount(0);
        for (Produit p : SupermarcheService.getTopProduits(10)) {
            double valeur = p.getPrixVente() * p.getQuantiteStock();
            modelTop.addRow(new Object[]{
                    p.getDesignation(),
                    String.format("%.0f", p.getPrixVente()),
                    p.getQuantiteStock(),
                    String.format("%.0f", valeur)
            });
        }
    }

    private void startRefresh() {
        refreshTimer = new Timer(10000, e -> chargerDonnees());
        refreshTimer.start();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosed(java.awt.event.WindowEvent e) {
                refreshTimer.stop();
            }
        });
    }
}
