package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import service.ClientService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FenetreClient extends JFrame {
    private JTextField tfNom, tfTelephone, tfSearch;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel lblPoints, lblNiveau;
    private Client clientSelectionne;

    private static final String[] COLS = {"N°", "NOM", "TÉLÉPHONE", "POINTS FIDÉLITÉ", "NIVEAU", "NB ACHATS"};

    public FenetreClient() {
        initUI();
        chargerClients();
    }

    private void initUI() {
        setTitle("GESTION DES CLIENTS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 580);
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
        JLabel titleLbl = new JLabel("\uD83D\uDC65  GESTION DES CLIENTS", SwingConstants.CENTER);
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_PURPLE);
        header.add(titleLbl, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // LEFT - Formulaire
        JPanel leftPanel = new JPanel(new BorderLayout(0, 8));
        leftPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        // Info client
        JPanel formPanel = ThemeTerminal.createBorderedPanel("Informations Client");
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 2;

        g.gridy = 0; g.gridx = 0;
        formPanel.add(ThemeTerminal.createLabel("Nom Complet :"), g);
        g.gridy = 1;
        tfNom = ThemeTerminal.createTextField();
        formPanel.add(tfNom, g);
        g.gridy = 2;
        formPanel.add(ThemeTerminal.createLabel("Numéro de Téléphone :"), g);
        g.gridy = 3;
        tfTelephone = ThemeTerminal.createTextField();
        formPanel.add(tfTelephone, g);

        // Statut fidélité
        JPanel fidelitePanel = ThemeTerminal.createBorderedPanel("Statut Fidélité");
        fidelitePanel.setLayout(new BoxLayout(fidelitePanel, BoxLayout.Y_AXIS));
        fidelitePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeTerminal.FG_YELLOW, 1),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        JLabel starLbl = new JLabel("\u2B50 Solde Actuel :");
        starLbl.setFont(ThemeTerminal.FONT_MONO_BOLD);
        starLbl.setForeground(ThemeTerminal.FG_YELLOW);

        lblPoints = new JLabel(">> 0 Points <<", SwingConstants.CENTER);
        lblPoints.setFont(ThemeTerminal.FONT_MONO_LARGE);
        lblPoints.setForeground(ThemeTerminal.FG_GREEN);

        lblNiveau = new JLabel("Niveau : Client Standard", SwingConstants.CENTER);
        lblNiveau.setFont(ThemeTerminal.FONT_MONO_BOLD);
        lblNiveau.setForeground(ThemeTerminal.FG_CYAN);

        fidelitePanel.add(starLbl);
        fidelitePanel.add(Box.createVerticalStrut(8));
        fidelitePanel.add(lblPoints);
        fidelitePanel.add(Box.createVerticalStrut(8));
        fidelitePanel.add(lblNiveau);

        // Boutons actions
        JPanel actionsPanel = ThemeTerminal.createBorderedPanel("Actions Client");
        actionsPanel.setLayout(new GridLayout(2, 2, 6, 6));

        JButton btnAjouter = ThemeTerminal.createButton("+ Ajouter", ThemeTerminal.FG_GREEN);
        btnAjouter.addActionListener(e -> ajouterClient());

        JButton btnModifier = ThemeTerminal.createButton("✎ Modifier", ThemeTerminal.FG_YELLOW);
        btnModifier.addActionListener(e -> modifierClient());

        JButton btnSupprimer = ThemeTerminal.createButton("✕ Supprimer", ThemeTerminal.FG_RED);
        btnSupprimer.addActionListener(e -> supprimerClient());

        JButton btnHistorique = ThemeTerminal.createButton("\uD83D\uDCC4 Historique Achats", ThemeTerminal.FG_ORANGE);
        btnHistorique.addActionListener(e -> voirHistorique());

        actionsPanel.add(btnAjouter);
        actionsPanel.add(btnModifier);
        actionsPanel.add(btnSupprimer);
        actionsPanel.add(btnHistorique);

        leftPanel.add(formPanel, BorderLayout.NORTH);
        leftPanel.add(fidelitePanel, BorderLayout.CENTER);
        leftPanel.add(actionsPanel, BorderLayout.SOUTH);

        // RIGHT - Table + Recherche
        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        rightPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel searchPanel = ThemeTerminal.createBorderedPanel("Recherche Client");
        searchPanel.setLayout(new BorderLayout(6, 0));
        tfSearch = ThemeTerminal.createTextField();
        JButton btnSearch = ThemeTerminal.createButton("🔍 Chercher", ThemeTerminal.FG_CYAN);
        btnSearch.addActionListener(e -> rechercherClient());
        JButton btnTous = ThemeTerminal.createButton("↺ Tous", ThemeTerminal.FG_WHITE);
        btnTous.addActionListener(e -> chargerClients());
        JPanel sbPanel = new JPanel(new GridLayout(1, 2, 4, 0));
        sbPanel.setBackground(ThemeTerminal.BG_PANEL);
        sbPanel.add(btnSearch); sbPanel.add(btnTous);
        searchPanel.add(ThemeTerminal.createLabel("Nom : "), BorderLayout.WEST);
        searchPanel.add(tfSearch, BorderLayout.CENTER);
        searchPanel.add(sbPanel, BorderLayout.EAST);

        tableModel = new DefaultTableModel(COLS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = ThemeTerminal.createTable(new Object[0][0], COLS);
        table.setModel(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> selectionnerClient());

        rightPanel.add(searchPanel, BorderLayout.NORTH);
        rightPanel.add(ThemeTerminal.createScrollPane(table), BorderLayout.CENTER);

        center.add(leftPanel);
        center.add(rightPanel);
        main.add(center, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Gestion des clients — programme de fidélité"), BorderLayout.SOUTH);
        add(main);
    }

    private void chargerClients() {
        tableModel.setRowCount(0);
        for (Client c : SupermarcheService.getClients()) {
            tableModel.addRow(new Object[]{
                    c.getNumeroClient(), c.getNom(), c.getTelephone(),
                    c.getPointsFidelite(), ClientService.getNiveauFidelite(c),
                    c.getHistoriqueAchats().size()
            });
        }
    }

    private void selectionnerClient() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String nom = (String) tableModel.getValueAt(row, 1);
        clientSelectionne = SupermarcheService.rechercherClientParNom(nom);
        if (clientSelectionne != null) {
            tfNom.setText(clientSelectionne.getNom());
            tfTelephone.setText(clientSelectionne.getTelephone());
            lblPoints.setText(">> " + clientSelectionne.getPointsFidelite() + " Points <<");
            lblNiveau.setText("Niveau : " + ClientService.getNiveauFidelite(clientSelectionne));
        }
    }

    private void ajouterClient() {
        String nom = tfNom.getText().trim();
        String tel = tfTelephone.getText().trim();
        if (nom.isEmpty()) { ThemeTerminal.showError(this, "Nom obligatoire."); return; }
        Client c = new Client(nom, tel);
        SupermarcheService.ajouterClient(c);
        chargerClients();
        viderFormulaire();
        ThemeTerminal.showInfo(this, "Client ajouté avec succès !");
    }

    private void modifierClient() {
        if (clientSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un client."); return; }
        clientSelectionne.setNom(tfNom.getText().trim());
        clientSelectionne.setTelephone(tfTelephone.getText().trim());
        chargerClients();
        viderFormulaire();
        ThemeTerminal.showInfo(this, "Client modifié !");
    }

    private void supprimerClient() {
        if (clientSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un client."); return; }
        if (ThemeTerminal.showConfirm(this, "Supprimer " + clientSelectionne.getNom() + " ?")) {
            SupermarcheService.supprimerClient(clientSelectionne);
            chargerClients();
            viderFormulaire();
        }
    }

    private void rechercherClient() {
        String terme = tfSearch.getText().trim();
        if (terme.isEmpty()) { chargerClients(); return; }
        tableModel.setRowCount(0);
        for (Client c : SupermarcheService.getClients()) {
            if (c.getNom().toLowerCase().contains(terme.toLowerCase()) ||
                    c.getTelephone().contains(terme)) {
                tableModel.addRow(new Object[]{
                        c.getNumeroClient(), c.getNom(), c.getTelephone(),
                        c.getPointsFidelite(), ClientService.getNiveauFidelite(c),
                        c.getHistoriqueAchats().size()
                });
            }
        }
    }

    private void voirHistorique() {
        if (clientSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un client."); return; }
        JDialog dlg = new JDialog(this, "Historique - " + clientSelectionne.getNom(), true);
        dlg.setSize(600, 400);
        dlg.setLocationRelativeTo(this);
        dlg.getContentPane().setBackground(ThemeTerminal.BG_PRIMARY);
        JTextArea ta = ThemeTerminal.createTextArea();
        ta.setEditable(false);
        StringBuilder sb = new StringBuilder();
        sb.append("=== Historique des achats de ").append(clientSelectionne.getNom()).append(" ===\n\n");
        if (clientSelectionne.getHistoriqueAchats().isEmpty()) {
            sb.append("Aucun achat enregistré.");
        } else {
            for (Vente v : clientSelectionne.getHistoriqueAchats()) {
                sb.append(v.toString()).append("\n");
            }
        }
        ta.setText(sb.toString());
        dlg.add(ThemeTerminal.createScrollPane(ta));
        dlg.setVisible(true);
    }

    private void viderFormulaire() {
        tfNom.setText(""); tfTelephone.setText(""); tfSearch.setText("");
        lblPoints.setText(">> 0 Points <<");
        lblNiveau.setText("Niveau : Client Standard");
        clientSelectionne = null;
        table.clearSelection();
    }
}
