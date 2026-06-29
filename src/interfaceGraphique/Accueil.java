package interfaceGraphique;

import service.SupermarcheService;
import model.Utilisateur;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Menu principal — affiche uniquement les modules accessibles
 * selon le rôle de l'utilisateur connecté (diagramme des acteurs).
 */
public class Accueil extends JFrame {
    private JLabel lblDate;
    private JLabel lblVentes;
    private JLabel lblAlertes;
    private JLabel lblCaissiers;
    private Timer timer;
    private Utilisateur utilisateur;

    public Accueil() {
        this.utilisateur = SupermarcheService.getUtilisateurConnecte();
        initUI();
        startClock();
    }

    private void initUI() {
        setTitle("SUPERMARKET MANAGER - Accueil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 8));
        mainPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // ── HEADER ──────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ThemeTerminal.BG_SECONDARY);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JLabel titleLbl = new JLabel("≡ SUPERMARKET MANAGER");
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_WHITE);

        lblDate = new JLabel();
        lblDate.setFont(ThemeTerminal.FONT_MONO_BOLD);
        lblDate.setForeground(ThemeTerminal.FG_CYAN);
        updateDate();

        String roleText = utilisateur != null ? "  [" + utilisateur.getRole() + "]" : "";
        JLabel roleLbl = new JLabel(roleText);
        roleLbl.setFont(ThemeTerminal.FONT_MONO);
        roleLbl.setForeground(roleColor());

        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightHeader.setBackground(ThemeTerminal.BG_SECONDARY);
        rightHeader.add(roleLbl);
        rightHeader.add(lblDate);

        header.add(titleLbl, BorderLayout.WEST);
        header.add(rightHeader, BorderLayout.EAST);

        // ── CENTER ──────────────────────────────────────────────────────────
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // LEFT – Navigation avec contrôle d'accès par rôle
        JPanel navPanel = new JPanel();
        navPanel.setBackground(ThemeTerminal.BG_PANEL);
        navPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));

        // Titre du panneau de navigation
        JLabel navTitle = new JLabel("[ NAVIGATION ]");
        navTitle.setFont(ThemeTerminal.FONT_MONO_BOLD);
        navTitle.setForeground(ThemeTerminal.BORDER_ACCENT);
        navTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        navPanel.add(navTitle);
        navPanel.add(Box.createVerticalStrut(8));

        // ── Définition des boutons avec leurs modules associés ──
        // Chaque bouton est ajouté seulement si l'utilisateur a accès au module.
        // Les boutons non accessibles sont affichés grisés avec un cadenas.

        addNavEntry(navPanel, "📦 Produits",      ThemeTerminal.FG_YELLOW, Utilisateur.MODULE_PRODUITS,
                e -> openProduits());
        addNavEntry(navPanel, "📊 Stock",          ThemeTerminal.FG_GREEN,  Utilisateur.MODULE_STOCK,
                e -> openStock());
        addNavEntry(navPanel, "🚚 Fournisseurs",   ThemeTerminal.FG_CYAN,   Utilisateur.MODULE_FOURNISSEURS,
                e -> openFournisseurs());
        addNavEntry(navPanel, "💰 Caisse",         ThemeTerminal.FG_YELLOW, Utilisateur.MODULE_CAISSE,
                e -> openCaisse());
        addNavEntry(navPanel, "👥 Clients",        ThemeTerminal.FG_PURPLE, Utilisateur.MODULE_CLIENTS,
                e -> openClients());
        addNavEntry(navPanel, "👔 Personnel",      ThemeTerminal.FG_ORANGE, Utilisateur.MODULE_PERSONNEL,
                e -> openEmployes());
        addNavEntry(navPanel, "📡 Rayons",         ThemeTerminal.FG_GREEN,  Utilisateur.MODULE_RAYONS,
                e -> openRayons());
        addNavEntry(navPanel, "📈 Statistiques",   ThemeTerminal.FG_CYAN,   Utilisateur.MODULE_STATISTIQUES,
                e -> openDashboard());
        addNavEntry(navPanel, "🏢 Direction",      ThemeTerminal.FG_RED,    Utilisateur.MODULE_DIRECTION,
                e -> openDashboard());

        navPanel.add(Box.createVerticalGlue());
        navPanel.add(ThemeTerminal.createSeparator());
        navPanel.add(Box.createVerticalStrut(6));

        JButton btnQuitter = ThemeTerminal.createButton("🟥 Quitter", ThemeTerminal.FG_RED);
        btnQuitter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btnQuitter.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnQuitter.addActionListener(e -> quitter());
        navPanel.add(btnQuitter);

        // RIGHT – Info panel
        JPanel infoPanel = new JPanel(new BorderLayout(0, 8));
        infoPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Panneau de bienvenue
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(ThemeTerminal.BG_PANEL);
        welcomePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));

        String prenom = utilisateur != null && utilisateur.getEmploye() != null
                ? utilisateur.getEmploye().getPrenom() : "Utilisateur";
        JLabel lblBonj = ThemeTerminal.createLabel("🔥 Bonjour, " + prenom + " !");
        lblBonj.setForeground(ThemeTerminal.FG_YELLOW);

        JLabel lblRole2 = ThemeTerminal.createLabel("Rôle : " + (utilisateur != null ? utilisateur.getRole() : "-"));
        lblRole2.setForeground(roleColor());

        JLabel lblSel = ThemeTerminal.createLabel("Sélectionnez une option dans le menu");
        JLabel lblSel2 = ThemeTerminal.createLabel("de gauche pour commencer à travailler.");
        lblSel.setForeground(ThemeTerminal.FG_WHITE);
        lblSel2.setForeground(ThemeTerminal.FG_WHITE);

        welcomePanel.add(lblBonj);
        welcomePanel.add(Box.createVerticalStrut(4));
        welcomePanel.add(lblRole2);
        welcomePanel.add(Box.createVerticalStrut(10));
        welcomePanel.add(lblSel);
        welcomePanel.add(lblSel2);

        // Panneau statistiques rapides (visible pour tous)
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(ThemeTerminal.BG_PANEL);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));

        JLabel statsTitle = new JLabel("[ Aperçu du jour ]");
        statsTitle.setFont(ThemeTerminal.FONT_MONO_BOLD);
        statsTitle.setForeground(ThemeTerminal.BORDER_ACCENT);
        statsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsPanel.add(statsTitle);
        statsPanel.add(Box.createVerticalStrut(8));

        lblVentes = ThemeTerminal.createLabel("• CA aujourd'hui :    " +
                String.format("%.0f F CFA", SupermarcheService.getChiffreAffairesJour()));
        lblAlertes = ThemeTerminal.createLabel("• Alertes Stock :     " +
                SupermarcheService.getProduitsCritiques().size() + " produit(s) critique(s)");
        lblAlertes.setForeground(ThemeTerminal.FG_RED);
        lblCaissiers = ThemeTerminal.createLabel("• Caissiers actifs :  " +
                SupermarcheService.getNombreCaissiersActifs());

        statsPanel.add(lblVentes);
        statsPanel.add(Box.createVerticalStrut(4));
        statsPanel.add(lblAlertes);
        statsPanel.add(Box.createVerticalStrut(4));
        statsPanel.add(lblCaissiers);

        // Légende des accès
        JPanel legendPanel = buildLegendPanel();

        infoPanel.add(welcomePanel,  BorderLayout.NORTH);
        infoPanel.add(statsPanel,    BorderLayout.CENTER);
        infoPanel.add(legendPanel,   BorderLayout.SOUTH);

        center.add(navPanel);
        center.add(infoPanel);

        // ── BOTTOM BAR ──────────────────────────────────────────────────────
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBackground(ThemeTerminal.BG_SECONDARY);
        bottomBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        JLabel statusLbl = new JLabel("  Système prêt | " + SupermarcheService.getSupermarche().getNom()
                + "  |  Utilisateur : " + (utilisateur != null ? utilisateur.getLogin() : "?"));
        statusLbl.setFont(ThemeTerminal.FONT_MONO_SMALL);
        statusLbl.setForeground(ThemeTerminal.BORDER_ACCENT);

        JButton btnDeconnexion = ThemeTerminal.createButton("⎋ Déconnexion", ThemeTerminal.FG_RED);
        btnDeconnexion.setFont(ThemeTerminal.FONT_MONO_SMALL);
        btnDeconnexion.addActionListener(e -> seDeconnecter());
        bottomBar.add(statusLbl, BorderLayout.WEST);
        bottomBar.add(btnDeconnexion, BorderLayout.EAST);

        mainPanel.add(header,    BorderLayout.NORTH);
        mainPanel.add(center,    BorderLayout.CENTER);
        mainPanel.add(bottomBar, BorderLayout.SOUTH);
        add(mainPanel);
    }

    /**
     * Ajoute un bouton de navigation.
     * - Si l'utilisateur a accès → bouton actif coloré.
     * - Si l'utilisateur n'a pas accès → bouton grisé avec cadenas (non cliquable).
     */
    private void addNavEntry(JPanel panel, String label, Color color,
                             String module, ActionListener action) {
        boolean autorise = utilisateur != null && utilisateur.peutAcceder(module);

        JButton btn;
        if (autorise) {
            btn = ThemeTerminal.createButton(label, color);
            btn.addActionListener(action);
            btn.setToolTipText("Module " + module + " — Accès autorisé");
        } else {
            btn = ThemeTerminal.createButton("🔒 " + label.substring(label.indexOf(' ') + 1),
                    new Color(80, 80, 80));
            btn.setEnabled(false);
            btn.setToolTipText("Module " + module + " — Accès refusé pour le rôle : "
                    + (utilisateur != null ? utilisateur.getRole() : "?"));
        }

        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btn);
        panel.add(Box.createVerticalStrut(4));
    }

    /** Panneau de légende des accès par rôle */
    private JPanel buildLegendPanel() {
        JPanel p = new JPanel();
        p.setBackground(ThemeTerminal.BG_PANEL);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.BORDER_COLOR),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("[ Accès selon votre rôle ]");
        title.setFont(ThemeTerminal.FONT_MONO_BOLD);
        title.setForeground(ThemeTerminal.BORDER_ACCENT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(title);
        p.add(Box.createVerticalStrut(4));

        String[] modules = {
            Utilisateur.MODULE_CAISSE, Utilisateur.MODULE_STOCK,
            Utilisateur.MODULE_RAYONS, Utilisateur.MODULE_PERSONNEL,
            Utilisateur.MODULE_STATISTIQUES, Utilisateur.MODULE_DIRECTION
        };
        StringBuilder sb = new StringBuilder();
        for (String m : modules) {
            boolean ok = utilisateur != null && utilisateur.peutAcceder(m);
            sb.append(ok ? "✓ " : "✗ ").append(m).append("  ");
        }

        JLabel ligne = new JLabel(sb.toString().trim());
        ligne.setFont(ThemeTerminal.FONT_MONO_SMALL);
        ligne.setForeground(ThemeTerminal.FG_WHITE);
        ligne.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(ligne);
        return p;
    }

    /** Couleur selon le rôle de l'utilisateur connecté */
    private Color roleColor() {
        if (utilisateur == null) return ThemeTerminal.FG_WHITE;
        switch (utilisateur.getRole()) {
            case "Directeur":    return ThemeTerminal.FG_RED;
            case "Caissier":     return ThemeTerminal.FG_GREEN;
            case "Magasinier":   return ThemeTerminal.FG_CYAN;
            case "Chef de Rayon": return ThemeTerminal.FG_ORANGE;
            case "Comptable":    return ThemeTerminal.FG_PURPLE;
            default:             return ThemeTerminal.FG_YELLOW;
        }
    }

    private void startClock() {
        timer = new Timer(1000, e -> {
            updateDate();
            refreshStats();
        });
        timer.start();
    }

    private void updateDate() {
        lblDate.setText("🕐 " + new SimpleDateFormat("dd/MM/yyyy | HH:mm").format(new Date()));
    }

    private void refreshStats() {
        if (lblVentes != null) {
            lblVentes.setText("• CA aujourd'hui :    " +
                    String.format("%.0f F CFA", SupermarcheService.getChiffreAffairesJour()));
            lblAlertes.setText("• Alertes Stock :     " +
                    SupermarcheService.getProduitsCritiques().size() + " produit(s) critique(s)");
            lblCaissiers.setText("• Caissiers actifs :  " +
                    SupermarcheService.getNombreCaissiersActifs());
        }
    }

    // ── Ouverture des modules ────────────────────────────────────────────────
    private void openProduits()     { new FenetreProduit().setVisible(true); }
    private void openStock()        { new FenetreStock().setVisible(true); }
    private void openClients()      { new FenetreClient().setVisible(true); }
    private void openEmployes()     { new FenetreEmploye().setVisible(true); }
    private void openCaisse()       { new FenetreCaisse().setVisible(true); }
    private void openFournisseurs() { new FenetreFournisseur().setVisible(true); }
    private void openRayons()       { new FenetreRayon().setVisible(true); }
    private void openDashboard()    { new Dashboard().setVisible(true); }

    private void seDeconnecter() {
        if (ThemeTerminal.showConfirm(this, "Se déconnecter ?")) {
            timer.stop();
            SupermarcheService.deconnecter();
            dispose();
            main.Application.relancerConnexion(); // Retour à l'écran de connexion
        }
    }

    private void quitter() {
        if (ThemeTerminal.showConfirm(this, "Quitter l'application ?")) {
            timer.stop();
            System.exit(0);
        }
    }
}
