package interfaceGraphique;

import service.SupermarcheService;
import model.Utilisateur;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Accueil extends JFrame {
    private JLabel lblDate;
    private JLabel lblVentes;
    private JLabel lblAlertes;
    private JLabel lblCaissiers;
    private Timer timer;

    public Accueil() {
        initUI();
        startClock();
    }

    private void initUI() {
        setTitle("SUPERMARKET MANAGER - Accueil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 540);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 8));
        mainPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // === HEADER ===
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ThemeTerminal.BG_SECONDARY);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JLabel titleLbl = new JLabel("\u2261 SUPERMARKET MANAGER");
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_WHITE);

        lblDate = new JLabel();
        lblDate.setFont(ThemeTerminal.FONT_MONO_BOLD);
        lblDate.setForeground(ThemeTerminal.FG_CYAN);
        updateDate();

        Utilisateur u = SupermarcheService.getUtilisateurConnecte();
        String roleText = u != null ? "  [" + u.getRole() + "]" : "";
        JLabel roleLbl = new JLabel(roleText);
        roleLbl.setFont(ThemeTerminal.FONT_MONO);
        roleLbl.setForeground(ThemeTerminal.FG_YELLOW);

        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightHeader.setBackground(ThemeTerminal.BG_SECONDARY);
        rightHeader.add(roleLbl);
        rightHeader.add(lblDate);

        header.add(titleLbl, BorderLayout.WEST);
        header.add(rightHeader, BorderLayout.EAST);

        // === CENTER ===
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // LEFT - Navigation
        JPanel navPanel = createDashedPanel("[ NAVIGATION ]");
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        navPanel.add(Box.createVerticalStrut(6));
        navPanel.add(makeNavButton("\uD83D\uDCE6 Produits", ThemeTerminal.FG_YELLOW, e -> openProduits()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDCCA Stock", ThemeTerminal.FG_GREEN, e -> openStock()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDE9A Fournisseurs", ThemeTerminal.FG_CYAN, e -> openFournisseurs()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDCB0 Caisse", ThemeTerminal.FG_YELLOW, e -> openCaisse()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDC65 Clients", ThemeTerminal.FG_PURPLE, e -> openClients()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDC54 Employés", ThemeTerminal.FG_ORANGE, e -> openEmployes()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDCF6 Rayons", ThemeTerminal.FG_GREEN, e -> openRayons()));
        navPanel.add(Box.createVerticalStrut(4));
        navPanel.add(makeNavButton("\uD83D\uDCE8 Statistiques", ThemeTerminal.FG_CYAN, e -> openDashboard()));
        navPanel.add(Box.createVerticalGlue());
        navPanel.add(ThemeTerminal.createSeparator());
        navPanel.add(Box.createVerticalStrut(6));
        navPanel.add(makeNavButton("\uD83D\uDFE7 Quitter", ThemeTerminal.FG_RED, e -> quitter()));

        // RIGHT - Info panel
        JPanel infoPanel = new JPanel(new BorderLayout(0, 8));
        infoPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Welcome
        JPanel welcomePanel = createDashedPanel("[ BIENVENUE DANS VOTRE ESPACE DE GESTION ]");
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        String prenom = u != null && u.getEmploye() != null ? u.getEmploye().getPrenom() : "Utilisateur";
        JLabel lblBonj = ThemeTerminal.createLabel("\uD83D\uDD25 Bonjour, " + prenom + " !");
        lblBonj.setForeground(ThemeTerminal.FG_YELLOW);
        JLabel lblSel = ThemeTerminal.createLabel("Sélectionnez une option dans le menu");
        JLabel lblSel2 = ThemeTerminal.createLabel("de gauche pour commencer à travailler.");
        welcomePanel.add(lblBonj);
        welcomePanel.add(Box.createVerticalStrut(8));
        welcomePanel.add(lblSel);
        welcomePanel.add(lblSel2);

        // Stats rapide
        JPanel statsPanel = createDashedPanel("[ Aperçu rapide (Aujourd'hui) ]");
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        lblVentes = ThemeTerminal.createLabel("• Ventes du jour :    " +
                String.format("%.0f F CFA", SupermarcheService.getChiffreAffairesJour()));
        lblAlertes = ThemeTerminal.createLabel("• Alertes Stock :     " +
                SupermarcheService.getProduitsCritiques().size() + " produits critiques");
        lblAlertes.setForeground(ThemeTerminal.FG_RED);
        lblCaissiers = ThemeTerminal.createLabel("• Caissiers actifs :  " +
                SupermarcheService.getNombreCaissiersActifs());
        statsPanel.add(lblVentes);
        statsPanel.add(Box.createVerticalStrut(4));
        statsPanel.add(lblAlertes);
        statsPanel.add(Box.createVerticalStrut(4));
        statsPanel.add(lblCaissiers);

        infoPanel.add(welcomePanel, BorderLayout.NORTH);
        infoPanel.add(statsPanel, BorderLayout.CENTER);

        center.add(navPanel);
        center.add(infoPanel);

        // === BOTTOM ===
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBackground(ThemeTerminal.BG_SECONDARY);
        bottomBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        JLabel statusLbl = new JLabel("  Système prêt | " + SupermarcheService.getSupermarche().getNom());
        statusLbl.setFont(ThemeTerminal.FONT_MONO_SMALL);
        statusLbl.setForeground(ThemeTerminal.BORDER_ACCENT);
        bottomBar.add(statusLbl, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(center, BorderLayout.CENTER);
        mainPanel.add(bottomBar, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private JPanel createDashedPanel(String title) {
        JPanel p = new JPanel();
        p.setBackground(ThemeTerminal.BG_PANEL);
        return p;
    }

    private JButton makeNavButton(String text, Color color, ActionListener action) {
        JButton btn = ThemeTerminal.createButton(text, color);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addActionListener(action);
        return btn;
    }

    private void startClock() {
        timer = new Timer(1000, e -> {
            updateDate();
            refreshStats();
        });
        timer.start();
    }

    private void updateDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy | HH:mm");
        lblDate.setText("\uD83D\uDD50 " + sdf.format(new Date()));
    }

    private void refreshStats() {
        if (lblVentes != null) {
            lblVentes.setText("• Ventes du jour :    " +
                    String.format("%.0f F CFA", SupermarcheService.getChiffreAffairesJour()));
            lblAlertes.setText("• Alertes Stock :     " +
                    SupermarcheService.getProduitsCritiques().size() + " produits critiques");
            lblCaissiers.setText("• Caissiers actifs :  " +
                    SupermarcheService.getNombreCaissiersActifs());
        }
    }

    private void openProduits() { new FenetreProduit().setVisible(true); }
    private void openStock() { new FenetreStock().setVisible(true); }
    private void openClients() { new FenetreClient().setVisible(true); }
    private void openEmployes() { new FenetreEmploye().setVisible(true); }
    private void openCaisse() { new FenetreCaisse().setVisible(true); }
    private void openFournisseurs() { new FenetreFournisseur().setVisible(true); }
    private void openRayons() { new FenetreRayon().setVisible(true); }
    private void openDashboard() { new Dashboard().setVisible(true); }

    private void quitter() {
        if (ThemeTerminal.showConfirm(this, "Quitter l'application ?")) {
            timer.stop();
            System.exit(0);
        }
    }
}
