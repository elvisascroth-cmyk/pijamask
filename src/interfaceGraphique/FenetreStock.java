package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.StockService;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class FenetreStock extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel lblTotal;
    private static final String[] COLS = {"REF", "DÉSIGNATION", "CATÉGORIE", "QTÉ DISPO", "SEUIL MIN", "P.VENTE (F)", "VALEUR STOCK", "ÉTAT"};

    public FenetreStock() {
        initUI();
        chargerStock();
    }

    private void initUI() {
        setTitle("GESTION DU STOCK");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1050, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel main = new JPanel(new BorderLayout(0, 8));
        main.setBackground(ThemeTerminal.BG_PRIMARY);
        main.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Boutons d'action stock
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actionsPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JButton btnEntree = ThemeTerminal.createButton("↑ Entrée Stock", ThemeTerminal.FG_GREEN);
        btnEntree.addActionListener(e -> entreeStock());

        JButton btnSortie = ThemeTerminal.createButton("↓ Sortie Stock", ThemeTerminal.FG_RED);
        btnSortie.addActionListener(e -> sortieStock());

        JButton btnAlertes = ThemeTerminal.createButton("⚠ Stock Faible", ThemeTerminal.FG_YELLOW);
        btnAlertes.addActionListener(e -> afficherStockFaible());

        JButton btnExpires = ThemeTerminal.createButton("⌛ Produits Expirés", ThemeTerminal.FG_RED);
        btnExpires.addActionListener(e -> afficherExpires());

        JButton btnActualiser = ThemeTerminal.createButton("↺ Actualiser", ThemeTerminal.FG_CYAN);
        btnActualiser.addActionListener(e -> chargerStock());

        actionsPanel.add(btnEntree);
        actionsPanel.add(btnSortie);
        actionsPanel.add(btnAlertes);
        actionsPanel.add(btnExpires);
        actionsPanel.add(btnActualiser);

        // Table
        tableModel = new DefaultTableModel(COLS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
            @Override public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component c = super.prepareRenderer(renderer, row, col);
                String etat = (String) tableModel.getValueAt(row, 7);
                if ("STOCK FAIBLE".equals(etat)) {
                    c.setBackground(new Color(60, 30, 0));
                    c.setForeground(ThemeTerminal.FG_ORANGE);
                } else if ("PRODUIT EXPIRÉ".equals(etat)) {
                    c.setBackground(new Color(60, 0, 0));
                    c.setForeground(ThemeTerminal.FG_RED);
                } else {
                    c.setBackground(isRowSelected(row) ? ThemeTerminal.SEL_BG : ThemeTerminal.BG_SECONDARY);
                    c.setForeground(ThemeTerminal.FG_WHITE);
                }
                return c;
            }
        };
        table.setFont(ThemeTerminal.FONT_MONO_SMALL);
        table.setBackground(ThemeTerminal.BG_SECONDARY);
        table.setForeground(ThemeTerminal.FG_WHITE);
        table.setGridColor(ThemeTerminal.BORDER_COLOR);
        table.setRowHeight(24);
        JTableHeader th = table.getTableHeader();
        th.setFont(ThemeTerminal.FONT_MONO_BOLD);
        th.setBackground(ThemeTerminal.BG_PANEL);
        th.setForeground(ThemeTerminal.FG_CYAN);

        JScrollPane sp = ThemeTerminal.createScrollPane(table);

        // Footer stats
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(ThemeTerminal.BG_SECONDARY);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        lblTotal = new JLabel();
        lblTotal.setFont(ThemeTerminal.FONT_MONO_BOLD);
        lblTotal.setForeground(ThemeTerminal.FG_YELLOW);

        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        legendPanel.setBackground(ThemeTerminal.BG_SECONDARY);
        JLabel lgOk = new JLabel("■ OK");
        lgOk.setFont(ThemeTerminal.FONT_MONO_SMALL);
        lgOk.setForeground(ThemeTerminal.FG_GREEN);
        JLabel lgFaible = new JLabel("■ STOCK FAIBLE");
        lgFaible.setFont(ThemeTerminal.FONT_MONO_SMALL);
        lgFaible.setForeground(ThemeTerminal.FG_ORANGE);
        JLabel lgExpire = new JLabel("■ EXPIRÉ");
        lgExpire.setFont(ThemeTerminal.FONT_MONO_SMALL);
        lgExpire.setForeground(ThemeTerminal.FG_RED);
        legendPanel.add(lgOk); legendPanel.add(lgFaible); legendPanel.add(lgExpire);

        JButton btnRetourStock = ThemeTerminal.createButton("← Retour  [Echap]", ThemeTerminal.FG_CYAN);
        btnRetourStock.setPreferredSize(new java.awt.Dimension(180, 26));
        btnRetourStock.addActionListener(e -> dispose());
        legendPanel.add(btnRetourStock);

        footer.add(lblTotal, BorderLayout.WEST);
        footer.add(legendPanel, BorderLayout.EAST);
        ThemeTerminal.bindEscapeKey(this);

        JPanel topSection = new JPanel(new BorderLayout(0, 4));
        topSection.setBackground(ThemeTerminal.BG_PRIMARY);
        topSection.add(buildHeader(), BorderLayout.NORTH);
        topSection.add(actionsPanel, BorderLayout.SOUTH);
        main.add(topSection, BorderLayout.NORTH);
        main.add(sp, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
    }

    private JPanel buildHeader() {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(ThemeTerminal.BG_SECONDARY);
        h.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        JLabel lbl = new JLabel("\uD83D\uDCCA  GESTION DU STOCK", SwingConstants.CENTER);
        lbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        lbl.setForeground(ThemeTerminal.FG_GREEN);
        h.add(lbl, BorderLayout.CENTER);
        return h;
    }

    private void chargerStock() {
        chargerStockFiltré(SupermarcheService.getProduits());
    }

    private void chargerStockFiltré(ArrayList<Produit> produits) {
        tableModel.setRowCount(0);
        double valeurTotale = 0;
        int seuil = StockService.SEUIL_STOCK_MINIMUM; // RG-S0 : seuil défini dans StockService
        for (Produit p : produits) {
            String etat = SupermarcheService.getEtatProduit(p); // RG-S5
            double valeur = p.getPrixVente() * p.getQuantiteStock();
            valeurTotale += valeur;
            tableModel.addRow(new Object[]{
                    p.getReference(), p.getDesignation(), p.getCategorie(),
                    p.getQuantiteStock(), seuil,
                    String.format("%.0f", p.getPrixVente()),
                    String.format("%.0f", valeur),
                    etat
            });
        }
        lblTotal.setText("  Valeur totale stock : " + String.format("%.0f F CFA", valeurTotale) +
                " | " + produits.size() + " produits");
    }

    private void entreeStock() {
        String refStr = JOptionPane.showInputDialog(this, "Référence du produit :");
        if (refStr == null || refStr.trim().isEmpty()) return;
        try {
            int ref = Integer.parseInt(refStr.trim());
            Produit p = SupermarcheService.rechercherProduit(ref);
            if (p == null) { ThemeTerminal.showError(this, "Produit introuvable."); return; }
            String qteStr = JOptionPane.showInputDialog(this, "Quantité à ajouter pour :\n" + p.getDesignation());
            if (qteStr == null) return;
            int qte = Integer.parseInt(qteStr.trim());
            SupermarcheService.entreeStock(p, qte); // RG-S3
            chargerStock();
            ThemeTerminal.showInfo(this, "Stock mis à jour : +" + qte + " pour " + p.getDesignation());
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Valeur invalide.");
        }
    }

    private void sortieStock() {
        String refStr = JOptionPane.showInputDialog(this, "Référence du produit :");
        if (refStr == null || refStr.trim().isEmpty()) return;
        try {
            int ref = Integer.parseInt(refStr.trim());
            Produit p = SupermarcheService.rechercherProduit(ref);
            if (p == null) { ThemeTerminal.showError(this, "Produit introuvable."); return; }
            String qteStr = JOptionPane.showInputDialog(this, "Quantité à retirer pour :\n" + p.getDesignation());
            if (qteStr == null) return;
            int qte = Integer.parseInt(qteStr.trim());
            if (SupermarcheService.sortieStock(p, qte)) { // RG-S4
                chargerStock();
                ThemeTerminal.showInfo(this, "Stock mis à jour : -" + qte + " pour " + p.getDesignation());
            } else {
                ThemeTerminal.showError(this, "Stock insuffisant ! Disponible : " + p.getQuantiteStock());
            }
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Valeur invalide.");
        }
    }

    private void afficherStockFaible() {
        chargerStockFiltré(SupermarcheService.getProduitsCritiques());
        ThemeTerminal.showInfo(this, SupermarcheService.getProduitsCritiques().size() + " produit(s) en stock faible.");
    }

    private void afficherExpires() {
        chargerStockFiltré(SupermarcheService.getProduitsExpires());
        ThemeTerminal.showInfo(this, SupermarcheService.getProduitsExpires().size() + " produit(s) expiré(s).");
    }
}
