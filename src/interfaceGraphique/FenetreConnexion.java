package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FenetreConnexion extends JFrame {
    private JTextField tfLogin;
    private JPasswordField pfPassword;
    private JButton btnConnecter;
    private ArrayList<Utilisateur> utilisateurs;

    public FenetreConnexion(ArrayList<Utilisateur> utilisateurs) {
        this.utilisateurs = utilisateurs;
        initUI();
    }

    private void initUI() {
        setTitle("SUPERMARKET MANAGER - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        headerPanel.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, ThemeTerminal.BORDER_COLOR));
        JLabel titleLabel = new JLabel("  \u2261 SUPERMARKET MANAGER", SwingConstants.CENTER);
        titleLabel.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLabel.setForeground(ThemeTerminal.FG_WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Séparateurs haut et bas du header
        JPanel topBar = new JPanel();
        topBar.setBackground(ThemeTerminal.BG_PRIMARY);
        topBar.setPreferredSize(new Dimension(1, 8));
        JPanel botBar = new JPanel();
        botBar.setBackground(ThemeTerminal.BG_PRIMARY);
        botBar.setPreferredSize(new Dimension(1, 8));

        // Center panel - formulaire connexion
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Panneau connexion avec bordure en tirets
        JPanel loginPanel = createDashedPanel();
        loginPanel.setLayout(new GridBagLayout());
        GridBagConstraints lbc = new GridBagConstraints();
        lbc.insets = new Insets(6, 12, 6, 12);
        lbc.fill = GridBagConstraints.HORIZONTAL;
        lbc.gridwidth = 2;

        // Titre CONNEXION
        JLabel connLabel = ThemeTerminal.createLabel("          CONNEXION");
        connLabel.setFont(ThemeTerminal.FONT_MONO_BOLD);
        connLabel.setForeground(ThemeTerminal.FG_WHITE);
        lbc.gridy = 0; lbc.gridx = 0;
        loginPanel.add(connLabel, lbc);

        lbc.gridy = 1;
        loginPanel.add(createSepLine(), lbc);

        // Login
        lbc.gridy = 2;
        JLabel lblLogin = ThemeTerminal.createLabel("Identifiant / Login :");
        loginPanel.add(lblLogin, lbc);

        lbc.gridy = 3;
        tfLogin = ThemeTerminal.createTextField();
        tfLogin.setColumns(20);
        JPanel loginRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        loginRow.setBackground(ThemeTerminal.BG_PANEL);
        JLabel iconLogin = new JLabel("[ \uD83D\uDC64 ");
        iconLogin.setFont(ThemeTerminal.FONT_MONO);
        iconLogin.setForeground(ThemeTerminal.FG_PURPLE);
        loginRow.add(iconLogin);
        loginRow.add(tfLogin);
        JLabel closeLogin = new JLabel("    ]");
        closeLogin.setFont(ThemeTerminal.FONT_MONO);
        closeLogin.setForeground(ThemeTerminal.FG_WHITE);
        loginRow.add(closeLogin);
        loginPanel.add(loginRow, lbc);

        // Password
        lbc.gridy = 4;
        JLabel lblPwd = ThemeTerminal.createLabel("Mot de passe :");
        loginPanel.add(lblPwd, lbc);

        lbc.gridy = 5;
        pfPassword = ThemeTerminal.createPasswordField();
        pfPassword.setColumns(20);
        JPanel pwdRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pwdRow.setBackground(ThemeTerminal.BG_PANEL);
        JLabel iconPwd = new JLabel("[ \uD83D\uDD12 ");
        iconPwd.setFont(ThemeTerminal.FONT_MONO);
        iconPwd.setForeground(ThemeTerminal.FG_YELLOW);
        pwdRow.add(iconPwd);
        pwdRow.add(pfPassword);
        JLabel closePwd = new JLabel("    ]");
        closePwd.setFont(ThemeTerminal.FONT_MONO);
        closePwd.setForeground(ThemeTerminal.FG_WHITE);
        pwdRow.add(closePwd);
        loginPanel.add(pwdRow, lbc);

        lbc.gridy = 6;
        loginPanel.add(createSepLine(), lbc);

        // Bouton connexion
        lbc.gridy = 7;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBackground(ThemeTerminal.BG_PANEL);
        btnConnecter = ThemeTerminal.createButton("\uD83D\uDD11  SE CONNECTER", ThemeTerminal.FG_YELLOW);
        btnConnecter.setPreferredSize(new Dimension(220, 38));
        btnPanel.add(btnConnecter);
        loginPanel.add(btnPanel, lbc);

        gbc.gridy = 0; gbc.gridx = 0;
        centerPanel.add(loginPanel, gbc);

        // Bottom
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(ThemeTerminal.BG_PRIMARY);
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, ThemeTerminal.BORDER_COLOR));
        JLabel versionLabel = new JLabel("  Supermarket Manager v1.0  |  © 2026", SwingConstants.CENTER);
        versionLabel.setFont(ThemeTerminal.FONT_MONO_SMALL);
        versionLabel.setForeground(ThemeTerminal.BORDER_ACCENT);
        versionLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        bottomPanel.add(versionLabel, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // Actions
        btnConnecter.addActionListener(e -> tenterConnexion());
        pfPassword.addActionListener(e -> tenterConnexion());
        tfLogin.addActionListener(e -> pfPassword.requestFocus());
    }

    private JPanel createDashedPanel() {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(ThemeTerminal.BORDER_COLOR);
                float[] dash = {4, 4};
                g2.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, dash, 0));
                g2.drawRect(1, 1, getWidth() - 2, getHeight() - 2);
            }
        };
        p.setBackground(ThemeTerminal.BG_PANEL);
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return p;
    }

    private JLabel createSepLine() {
        JLabel sep = new JLabel("+".repeat(40).replace("", "-").substring(1));
        sep.setFont(ThemeTerminal.FONT_MONO_SMALL);
        sep.setForeground(ThemeTerminal.BORDER_COLOR);
        return sep;
    }

    private void tenterConnexion() {
        String login = tfLogin.getText().trim();
        String mdp = new String(pfPassword.getPassword());
        if (login.isEmpty() || mdp.isEmpty()) {
            ThemeTerminal.showError(this, "Veuillez saisir votre identifiant et mot de passe.");
            return;
        }
        for (Utilisateur u : utilisateurs) {
            if (u.seConnecter(login, mdp)) {
                SupermarcheService.setUtilisateurConnecte(u);
                dispose();
                SwingUtilities.invokeLater(() -> {
                    Accueil accueil = new Accueil();
                    accueil.setVisible(true);
                });
                return;
            }
        }
        ThemeTerminal.showError(this, "Identifiant ou mot de passe incorrect.");
        pfPassword.setText("");
    }
}
