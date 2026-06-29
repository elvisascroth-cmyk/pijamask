package interfaceGraphique;

import model.*;
import service.SupermarcheService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FenetreEmploye extends JFrame {
    private JTextField tfMatricule, tfNom, tfPrenom, tfSalaire, tfExtra, tfSearch;
    private JComboBox<String> cbRole;
    private JTable table;
    private DefaultTableModel tableModel;
    private Employe employeSelectionne;

    private static final String[] COLS = {"MATRICULE", "PRÉNOM", "NOM", "RÔLE", "SALAIRE (F CFA)", "PRIME (F CFA)"};

    public FenetreEmploye() {
        initUI();
        chargerEmployes();
    }

    private void initUI() {
        setTitle("GESTION DU PERSONNEL");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 600);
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
        JLabel titleLbl = new JLabel("\uD83D\uDC54  GESTION DU PERSONNEL", SwingConstants.CENTER);
        titleLbl.setFont(ThemeTerminal.FONT_MONO_LARGE);
        titleLbl.setForeground(ThemeTerminal.FG_ORANGE);
        header.add(titleLbl, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(ThemeTerminal.BG_PRIMARY);

        // LEFT - Formulaire
        JPanel formPanel = ThemeTerminal.createBorderedPanel("Informations Employé");
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 8, 4, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridwidth = 2;

        g.gridy = 0; g.gridx = 0;
        formPanel.add(ThemeTerminal.createLabel("Matricule :"), g);
        g.gridy = 1; tfMatricule = ThemeTerminal.createTextField();
        formPanel.add(tfMatricule, g);

        g.gridy = 2; formPanel.add(ThemeTerminal.createLabel("Prénom :"), g);
        g.gridy = 3; tfPrenom = ThemeTerminal.createTextField();
        formPanel.add(tfPrenom, g);

        g.gridy = 4; formPanel.add(ThemeTerminal.createLabel("Nom :"), g);
        g.gridy = 5; tfNom = ThemeTerminal.createTextField();
        formPanel.add(tfNom, g);

        g.gridy = 6; formPanel.add(ThemeTerminal.createLabel("Salaire (F CFA) :"), g);
        g.gridy = 7; tfSalaire = ThemeTerminal.createTextField();
        formPanel.add(tfSalaire, g);

        g.gridy = 8; formPanel.add(ThemeTerminal.createLabel("Rôle :"), g);
        g.gridy = 9;
        cbRole = ThemeTerminal.createComboBox(new String[]{"Caissier", "Magasinier", "Chef de Rayon", "Comptable", "Directeur"});
        cbRole.addActionListener(e -> updateExtraLabel());
        formPanel.add(cbRole, g);

        g.gridy = 10; formPanel.add(ThemeTerminal.createLabel("Info. spécifique (caisse/rayon) :"), g);
        g.gridy = 11; tfExtra = ThemeTerminal.createTextField();
        formPanel.add(tfExtra, g);

        g.gridy = 12; formPanel.add(ThemeTerminal.createSeparator(), g);

        g.gridy = 13; g.gridwidth = 1;
        JButton btnAjouter = ThemeTerminal.createButton("+ Enregistrer", ThemeTerminal.FG_GREEN);
        btnAjouter.addActionListener(e -> ajouterEmploye());
        formPanel.add(btnAjouter, g);

        g.gridx = 1;
        JButton btnModifier = ThemeTerminal.createButton("✎ Modifier", ThemeTerminal.FG_YELLOW);
        btnModifier.addActionListener(e -> modifierEmploye());
        formPanel.add(btnModifier, g);

        g.gridy = 14; g.gridx = 0;
        JButton btnSupprimer = ThemeTerminal.createButton("✕ Supprimer", ThemeTerminal.FG_RED);
        btnSupprimer.addActionListener(e -> supprimerEmploye());
        formPanel.add(btnSupprimer, g);

        g.gridx = 1;
        JButton btnVider = ThemeTerminal.createButton("↺ Vider", ThemeTerminal.FG_CYAN);
        btnVider.addActionListener(e -> viderFormulaire());
        formPanel.add(btnVider, g);

        // RIGHT - Table
        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        rightPanel.setBackground(ThemeTerminal.BG_PRIMARY);

        JPanel searchPanel = ThemeTerminal.createBorderedPanel("Recherche");
        searchPanel.setLayout(new BorderLayout(6, 0));
        tfSearch = ThemeTerminal.createTextField();
        JButton btnSearch = ThemeTerminal.createButton("🔍 Chercher", ThemeTerminal.FG_CYAN);
        btnSearch.addActionListener(e -> rechercherEmploye());
        JButton btnTous = ThemeTerminal.createButton("↺ Tous", ThemeTerminal.FG_WHITE);
        btnTous.addActionListener(e -> chargerEmployes());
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
        table.getSelectionModel().addListSelectionListener(e -> selectionnerEmploye());

        rightPanel.add(searchPanel, BorderLayout.NORTH);
        rightPanel.add(ThemeTerminal.createScrollPane(table), BorderLayout.CENTER);

        center.add(formPanel);
        center.add(rightPanel);
        main.add(center, BorderLayout.CENTER);
        main.add(ThemeTerminal.buildNavBar(this, "Gestion du personnel"), BorderLayout.SOUTH);
        add(main);
    }

    private void updateExtraLabel() { /* could update extra field hint based on role */ }

    private void chargerEmployes() {
        tableModel.setRowCount(0);
        for (Employe e : SupermarcheService.getEmployes()) {
            tableModel.addRow(new Object[]{
                    e.getMatricule(), e.getPrenom(), e.getNom(),
                    e.afficherRole(),
                    String.format("%.0f", e.getSalaire()),
                    String.format("%.0f", e.calculerPrime())
            });
        }
    }

    private void selectionnerEmploye() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int mat = (int) tableModel.getValueAt(row, 0);
        employeSelectionne = SupermarcheService.rechercherEmploye(mat);
        if (employeSelectionne != null) {
            tfMatricule.setText(String.valueOf(employeSelectionne.getMatricule()));
            tfPrenom.setText(employeSelectionne.getPrenom());
            tfNom.setText(employeSelectionne.getNom());
            tfSalaire.setText(String.valueOf((int) employeSelectionne.getSalaire()));
            cbRole.setSelectedItem(employeSelectionne.afficherRole());
        }
    }

    private void ajouterEmploye() {
        try {
            int mat = Integer.parseInt(tfMatricule.getText().trim());
            String prenom = tfPrenom.getText().trim();
            String nom = tfNom.getText().trim();
            double salaire = Double.parseDouble(tfSalaire.getText().trim());
            String role = (String) cbRole.getSelectedItem();
            String extra = tfExtra.getText().trim();
            if (nom.isEmpty()) { ThemeTerminal.showError(this, "Nom obligatoire."); return; }
            Employe emp;
            switch (role) {
                case "Caissier":
                    int nc = extra.isEmpty() ? 1 : Integer.parseInt(extra);
                    emp = new Caissier(mat, nom, prenom, salaire, nc);
                    break;
                case "Magasinier": emp = new Magasinier(mat, nom, prenom, salaire); break;
                case "Chef de Rayon": emp = new ChefRayon(mat, nom, prenom, salaire, extra); break;
                case "Comptable": emp = new Comptable(mat, nom, prenom, salaire); break;
                default: emp = new Directeur(mat, nom, prenom, salaire); break;
            }
            SupermarcheService.ajouterEmploye(emp);
            chargerEmployes();
            viderFormulaire();
            ThemeTerminal.showInfo(this, "Employé enregistré !");
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Valeurs invalides.");
        }
    }

    private void modifierEmploye() {
        if (employeSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un employé."); return; }
        try {
            employeSelectionne.setPrenom(tfPrenom.getText().trim());
            employeSelectionne.setNom(tfNom.getText().trim());
            employeSelectionne.setSalaire(Double.parseDouble(tfSalaire.getText().trim()));
            chargerEmployes();
            viderFormulaire();
            ThemeTerminal.showInfo(this, "Employé modifié !");
        } catch (NumberFormatException ex) {
            ThemeTerminal.showError(this, "Salaire invalide.");
        }
    }

    private void supprimerEmploye() {
        if (employeSelectionne == null) { ThemeTerminal.showError(this, "Sélectionnez un employé."); return; }
        if (ThemeTerminal.showConfirm(this, "Supprimer " + employeSelectionne.getPrenom() + " " + employeSelectionne.getNom() + " ?")) {
            SupermarcheService.supprimerEmploye(employeSelectionne);
            chargerEmployes();
            viderFormulaire();
        }
    }

    private void rechercherEmploye() {
        String terme = tfSearch.getText().trim().toLowerCase();
        if (terme.isEmpty()) { chargerEmployes(); return; }
        tableModel.setRowCount(0);
        for (Employe e : SupermarcheService.getEmployes()) {
            if (e.getNom().toLowerCase().contains(terme) || e.getPrenom().toLowerCase().contains(terme)
                    || e.afficherRole().toLowerCase().contains(terme)) {
                tableModel.addRow(new Object[]{
                        e.getMatricule(), e.getPrenom(), e.getNom(),
                        e.afficherRole(),
                        String.format("%.0f", e.getSalaire()),
                        String.format("%.0f", e.calculerPrime())
                });
            }
        }
    }

    private void viderFormulaire() {
        tfMatricule.setText(""); tfNom.setText(""); tfPrenom.setText("");
        tfSalaire.setText(""); tfExtra.setText(""); tfSearch.setText("");
        employeSelectionne = null; table.clearSelection();
    }
}
