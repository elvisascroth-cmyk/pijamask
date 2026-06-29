package interfaceGraphique;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Thème terminal rétro sombre pour toutes les fenêtres
 */
public class ThemeTerminal {
    // Couleurs
    public static final Color BG_PRIMARY     = new Color(10, 10, 10);
    public static final Color BG_SECONDARY   = new Color(18, 18, 18);
    public static final Color BG_PANEL       = new Color(22, 22, 22);
    public static final Color FG_WHITE       = new Color(220, 220, 220);
    public static final Color FG_GREEN       = new Color(57, 255, 20);
    public static final Color FG_YELLOW      = new Color(255, 204, 0);
    public static final Color FG_CYAN        = new Color(0, 220, 220);
    public static final Color FG_PURPLE      = new Color(160, 100, 255);
    public static final Color FG_RED         = new Color(255, 60, 60);
    public static final Color FG_ORANGE      = new Color(255, 140, 0);
    public static final Color BORDER_COLOR   = new Color(60, 60, 60);
    public static final Color BORDER_ACCENT  = new Color(80, 80, 80);
    public static final Color BTN_BG         = new Color(30, 30, 30);
    public static final Color BTN_HOVER      = new Color(45, 45, 45);
    public static final Color SEL_BG         = new Color(40, 60, 40);

    // Polices
    public static final Font FONT_MONO_LARGE = new Font("Courier New", Font.BOLD, 16);
    public static final Font FONT_MONO       = new Font("Courier New", Font.PLAIN, 13);
    public static final Font FONT_MONO_BOLD  = new Font("Courier New", Font.BOLD, 13);
    public static final Font FONT_MONO_SMALL = new Font("Courier New", Font.PLAIN, 11);
    public static final Font FONT_TITLE      = new Font("Courier New", Font.BOLD, 18);
    public static final Font FONT_HEADER     = new Font("Courier New", Font.BOLD, 14);

    public static void applyToFrame(JFrame frame) {
        frame.getContentPane().setBackground(BG_PRIMARY);
    }

    public static JPanel createPanel() {
        JPanel p = new JPanel();
        p.setBackground(BG_PRIMARY);
        return p;
    }

    public static JPanel createBorderedPanel(String title) {
        JPanel p = new JPanel();
        p.setBackground(BG_PANEL);
        Border line = BorderFactory.createLineBorder(BORDER_COLOR, 1);
        TitledBorder titled = BorderFactory.createTitledBorder(line, "[ " + title + " ]");
        titled.setTitleFont(FONT_MONO_BOLD);
        titled.setTitleColor(FG_CYAN);
        p.setBorder(titled);
        return p;
    }

    public static JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_MONO);
        l.setForeground(FG_WHITE);
        return l;
    }

    public static JLabel createTitleLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(FONT_TITLE);
        l.setForeground(FG_CYAN);
        return l;
    }

    public static JLabel createHeaderLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(FONT_HEADER);
        l.setForeground(FG_YELLOW);
        return l;
    }

    public static JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(FONT_MONO);
        tf.setBackground(BG_SECONDARY);
        tf.setForeground(FG_GREEN);
        tf.setCaretColor(FG_GREEN);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return tf;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(FONT_MONO);
        pf.setBackground(BG_SECONDARY);
        pf.setForeground(FG_GREEN);
        pf.setCaretColor(FG_GREEN);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        pf.setEchoChar('•');
        return pf;
    }

    public static JTextArea createTextArea() {
        JTextArea ta = new JTextArea();
        ta.setFont(FONT_MONO_SMALL);
        ta.setBackground(BG_SECONDARY);
        ta.setForeground(FG_WHITE);
        ta.setCaretColor(FG_GREEN);
        ta.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        return ta;
    }

    public static JButton createButton(String text, Color accent) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(accent.darker().darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(BTN_HOVER);
                } else {
                    g2.setColor(BTN_BG);
                }
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(accent);
                g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                g2.setColor(accent);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setFont(FONT_MONO_BOLD);
        btn.setForeground(accent);
        btn.setBackground(BTN_BG);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 36));
        return btn;
    }

    public static JTable createTable(Object[][] data, String[] cols) {
        JTable table = new JTable(data, cols) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table.setFont(FONT_MONO_SMALL);
        table.setBackground(BG_SECONDARY);
        table.setForeground(FG_WHITE);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionBackground(SEL_BG);
        table.setSelectionForeground(FG_GREEN);
        table.setRowHeight(24);
        table.setShowGrid(true);
        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_MONO_BOLD);
        header.setBackground(BG_PANEL);
        header.setForeground(FG_CYAN);
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.LEFT);
        renderer.setBackground(BG_SECONDARY);
        renderer.setForeground(FG_WHITE);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
        return table;
    }

    public static JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(FONT_MONO);
        cb.setBackground(BG_SECONDARY);
        cb.setForeground(FG_GREEN);
        cb.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return cb;
    }

    public static JScrollPane createScrollPane(Component comp) {
        JScrollPane sp = new JScrollPane(comp);
        sp.setBackground(BG_SECONDARY);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        sp.getViewport().setBackground(BG_SECONDARY);
        sp.getVerticalScrollBar().setBackground(BG_PANEL);
        sp.getHorizontalScrollBar().setBackground(BG_PANEL);
        return sp;
    }

    public static JSpinner createSpinner(int val, int min, int max) {
        JSpinner sp = new JSpinner(new SpinnerNumberModel(val, min, max, 1));
        sp.setFont(FONT_MONO);
        sp.setBackground(BG_SECONDARY);
        sp.setForeground(FG_GREEN);
        ((JSpinner.DefaultEditor) sp.getEditor()).getTextField().setBackground(BG_SECONDARY);
        ((JSpinner.DefaultEditor) sp.getEditor()).getTextField().setForeground(FG_GREEN);
        ((JSpinner.DefaultEditor) sp.getEditor()).getTextField().setFont(FONT_MONO);
        return sp;
    }

    public static JSeparator createSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_COLOR);
        sep.setBackground(BG_PRIMARY);
        return sep;
    }

    /**
     * Lie la touche Echap à la fermeture (dispose) de la fenêtre donnée.
     * À appeler dans initUI() de chaque fenêtre secondaire.
     */
    public static void bindEscapeKey(JFrame frame) {
        frame.getRootPane()
             .getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
             .put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0), "_close");
        frame.getRootPane()
             .getActionMap()
             .put("_close", new javax.swing.AbstractAction() {
                 @Override public void actionPerformed(java.awt.event.ActionEvent e) {
                     frame.dispose();
                 }
             });
    }

    /**
     * Crée une barre de navigation inférieure standard avec :
     *   - un libellé d'information (gauche)
     *   - un bouton "← Retour" (droite) qui ferme la fenêtre
     * Lie également la touche Echap à la fermeture.
     *
     * @param frame  La fenêtre parente (dispose() appelé au clic ou Echap)
     * @param info   Texte d'aide affiché à gauche (null = vide)
     */
    public static JPanel buildNavBar(JFrame frame, String info) {
        bindEscapeKey(frame);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_SECONDARY);
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 10, 4, 8)));

        JLabel infoLbl = new JLabel(info != null ? "  " + info : "  ");
        infoLbl.setFont(FONT_MONO_SMALL);
        infoLbl.setForeground(BORDER_ACCENT);

        JButton btnRetour = new JButton("← Retour  [Echap]") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? BTN_HOVER : BTN_BG);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(FG_CYAN);
                g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btnRetour.setFont(FONT_MONO_BOLD);
        btnRetour.setForeground(FG_CYAN);
        btnRetour.setBackground(BTN_BG);
        btnRetour.setFocusPainted(false);
        btnRetour.setBorderPainted(false);
        btnRetour.setContentAreaFilled(false);
        btnRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRetour.setPreferredSize(new Dimension(180, 28));
        btnRetour.setToolTipText("Fermer cette fenêtre (Echap)");
        btnRetour.addActionListener(e -> frame.dispose());

        bar.add(infoLbl,   BorderLayout.WEST);
        bar.add(btnRetour, BorderLayout.EAST);
        return bar;
    }

    public static void showInfo(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean showConfirm(Component parent, String msg) {
        return JOptionPane.showConfirmDialog(parent, msg, "Confirmation",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
