package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.VenteService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.print.*;
import java.util.ArrayList;

public class FenetreFacture extends JFrame {
    private JTextArea taFacture;
    private Facture facture;

    public FenetreFacture(Facture facture) {
        this.facture = facture;
        initUI();
    }

    // Constructeur pour voir une facture depuis l'historique
    public FenetreFacture() {
        initUI();
    }

    private void initUI() {
        setTitle("FACTURE DE VENTE");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(680, 700);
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
        JLabel titleLbl = new JLabel("\uD83D\uDCDC  FACTURE DE VENTE", SwingConstants.CENTER);
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_YELLOW);
        header.add(titleLbl, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        // Zone affichage facture
        JPanel facturePanel = ThemeTerminal.createBorderedPanel("Reçu Client");
        facturePanel.setLayout(new BorderLayout());
        taFacture = new JTextArea();
        taFacture.setFont(new Font("Courier New", Font.PLAIN, 14));
        taFacture.setBackground(ThemeTerminal.BG_SECONDARY);
        taFacture.setForeground(ThemeTerminal.FG_WHITE);
        taFacture.setEditable(false);
        taFacture.setMargin(new Insets(12, 16, 12, 16));
        taFacture.setLineWrap(false);
        facturePanel.add(ThemeTerminal.createScrollPane(taFacture), BorderLayout.CENTER);

        if (facture != null) {
            taFacture.setText(facture.genererFacture());
        } else {
            taFacture.setText("Aucune facture sélectionnée.\n\nUtilisez le module Caisse pour générer une facture.");
        }

        // Boutons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        btnPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 0, 4, 0)));

        JButton btnImprimer = ThemeTerminal.createButton("\uD83D\uDDA8 IMPRIMER", ThemeTerminal.FG_GREEN);
        btnImprimer.setPreferredSize(new Dimension(180, 40));
        btnImprimer.addActionListener(e -> imprimerFacture());

        JButton btnCopier = ThemeTerminal.createButton("\uD83D\uDCCB COPIER", ThemeTerminal.FG_CYAN);
        btnCopier.setPreferredSize(new Dimension(140, 40));
        btnCopier.addActionListener(e -> {
            taFacture.selectAll();
            taFacture.copy();
            ThemeTerminal.showInfo(this, "Facture copiée dans le presse-papiers.");
        });

        JButton btnFermer = ThemeTerminal.createButton("✕ FERMER", ThemeTerminal.FG_RED);
        btnFermer.setPreferredSize(new Dimension(140, 40));
        btnFermer.addActionListener(e -> dispose());

        btnPanel.add(btnImprimer);
        btnPanel.add(btnCopier);
        btnPanel.add(btnFermer);

        // Selector de vente (si pas de facture précise)
        if (facture == null) {
            JPanel selectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
            selectPanel.setBackground(ThemeTerminal.BG_PRIMARY);
            JLabel lbl = ThemeTerminal.createLabel("Vente N° :");
            JTextField tfVente = ThemeTerminal.createTextField();
            tfVente.setPreferredSize(new Dimension(80, 28));
            JButton btnVoir = ThemeTerminal.createButton("Voir Facture", ThemeTerminal.FG_YELLOW);
            btnVoir.addActionListener(e -> {
                try {
                    int num = Integer.parseInt(tfVente.getText().trim());
                    Vente v = null;
                    for (Vente vente : SupermarcheService.getVentes()) {
                        if (vente.getNumeroVente() == num) { v = vente; break; }
                    }
                    if (v == null) { ThemeTerminal.showError(this, "Vente #" + num + " introuvable."); return; }
                    // Générer une facture "fictive" pour l'affichage
                    StringBuilder sb = new StringBuilder();
                    sb.append("=".repeat(52)).append("\n");
                    sb.append("         SUPERMARKET MANAGER\n");
                    sb.append("         FACTURE DE VENTE\n");
                    sb.append("=".repeat(52)).append("\n");
                    sb.append(String.format("Vente N°   : %04d\n", v.getNumeroVente()));
                    sb.append(String.format("Date       : %s\n",
                            new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(v.getDate())));
                    sb.append("-".repeat(52)).append("\n");
                    for (Produit p : v.getPanier()) {
                        int qte = v.getQuantites().getOrDefault(p.getReference(), 1);
                        sb.append(String.format("%-24s x%3d  %10.0f F\n",
                                p.getDesignation(), qte, p.getPrixVente() * qte));
                    }
                    sb.append("-".repeat(52)).append("\n");
                    sb.append(String.format("TOTAL : %.0f F CFA\n", VenteService.calculerTotal(v)));
                    sb.append("=".repeat(52)).append("\n");
                    taFacture.setText(sb.toString());
                } catch (NumberFormatException ex) {
                    ThemeTerminal.showError(this, "Numéro invalide.");
                }
            });
            selectPanel.add(lbl);
            selectPanel.add(tfVente);
            selectPanel.add(btnVoir);
            main.add(selectPanel, BorderLayout.AFTER_LINE_ENDS);
            JPanel southWrap = new JPanel(new BorderLayout());
            southWrap.setBackground(ThemeTerminal.BG_PRIMARY);
            southWrap.add(selectPanel, BorderLayout.NORTH);
            southWrap.add(btnPanel, BorderLayout.SOUTH);
            main.add(facturePanel, BorderLayout.CENTER);
            main.add(southWrap, BorderLayout.SOUTH);
        } else {
            main.add(facturePanel, BorderLayout.CENTER);
            main.add(btnPanel, BorderLayout.SOUTH);
        }

        ThemeTerminal.bindEscapeKey(this); // Echap = fermer (le bouton ✕ FERMER existe déjà)
        add(main);
        taFacture.setCaretPosition(0);
    }

    private void imprimerFacture() {
        if (taFacture.getText().trim().isEmpty()) {
            ThemeTerminal.showError(this, "Aucune facture à imprimer.");
            return;
        }
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;
            Graphics2D g2d = (Graphics2D) graphics;
            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            Font printFont = new Font("Courier New", Font.PLAIN, 11);
            g2d.setFont(printFont);
            g2d.setColor(Color.BLACK);
            FontMetrics fm = g2d.getFontMetrics(printFont);
            int lineHeight = fm.getHeight();
            String[] lines = taFacture.getText().split("\n");
            int y = lineHeight;
            for (String line : lines) {
                g2d.drawString(line, 0, y);
                y += lineHeight;
                if (y > pageFormat.getImageableHeight()) break;
            }
            return Printable.PAGE_EXISTS;
        });
        if (job.printDialog()) {
            try {
                job.print();
                ThemeTerminal.showInfo(this, "Impression lancée avec succès !");
            } catch (PrinterException ex) {
                // Affichage console comme fallback
                System.out.println("[IMPRESSION CONSOLE]\n" + taFacture.getText());
                ThemeTerminal.showInfo(this, "Impression simulée dans la console.\nFacture N° affichée.");
            }
        }
    }
}
