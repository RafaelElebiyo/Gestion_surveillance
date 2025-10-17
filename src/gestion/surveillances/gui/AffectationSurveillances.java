package gestion.surveillances.gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import gestion.surveillances.Test;
import gestion.surveillances.Examen;

public class AffectationSurveillances {

    private JFrame frame;
    private JTable table;
    private JComboBox<String>[] profComboBoxes;
    private String utilisateur;
    private String matiere;
    private String filiere;
    private String session;
    private String date;
    private String duration;
    private Test test;

    public AffectationSurveillances(String utilisateur, String matiere, String filiere, String session, String date, String duration) throws SQLException {
        this.utilisateur = utilisateur;
        this.matiere = matiere;
        this.filiere = filiere;
        this.session = session;
        this.date = date;
        this.duration = duration;
        this.test = new Test();
        initialize();
    }

    private void initialize() throws SQLException {
        frame = new JFrame("Affectation des Surveillances");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(128, 128, 128));

        JMenu menuActions = new JMenu("Actions");
        menuActions.setForeground(Color.WHITE);
        menuActions.setBackground(new Color(128, 128, 128));

        JMenuItem menuItemDeconnecter = new JMenuItem("Se déconnecter");
        menuItemDeconnecter.setForeground(Color.WHITE);
        menuItemDeconnecter.setBackground(new Color(128, 128, 128));
        menuItemDeconnecter.addActionListener(e -> {
            AuthentificationGUI authGUI = new AuthentificationGUI();
            authGUI.setVisible(true);
            frame.dispose();
        });

        JMenuItem menuItemRetourner = new JMenuItem("Retourner");
        menuItemRetourner.setForeground(Color.WHITE);
        menuItemRetourner.setBackground(new Color(128, 128, 128));
        menuItemRetourner.addActionListener(e -> {
            try {
                GestionSurveillances gest = new GestionSurveillances(utilisateur);
                gest.setVisible(true);
                frame.dispose();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        menuActions.add(menuItemDeconnecter);
        menuActions.add(menuItemRetourner);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel headerPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        headerPanel.add(new JLabel("FILIERE:"));
        JLabel filiereLabel = new JLabel(filiere);
        headerPanel.add(filiereLabel);

        headerPanel.add(new JLabel("MODULE:"));
        JLabel moduleLabel = new JLabel(matiere);
        headerPanel.add(moduleLabel);

        headerPanel.add(new JLabel("DATE:"));
        JLabel dateLabel = new JLabel(date);
        headerPanel.add(dateLabel);

        headerPanel.add(new JLabel("DURATION:"));
        JLabel durationLabel = new JLabel(duration);
        headerPanel.add(durationLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Affectation des Surveillants par Local",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                Color.BLACK
        ));

        ArrayList<String> locaux = new ArrayList<>();
        try {
            locaux = test.getAllLocauxByModule(matiere);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (locaux.isEmpty()) {
            JOptionPane.showMessageDialog(frame,"Erreur", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] columnNames = {"Local", "Surveillant 1", "Surveillant 2", "Surveillant 3", "Surveillant 4", "Surveillant 5", "Total"};
        Object[][] data = new Object[locaux.size()][7];

        for (int i = 0; i < locaux.size(); i++) {
            data[i][0] = locaux.get(i);
            for (int j = 1; j < 6; j++) {
                data[i][j] = ""; 
            }

            String[] parts = locaux.get(i).split(" ", 2);
            String type = parts[0];
            String nomLocal = parts.length > 1 ? parts[1] : "";
            String surveillants = test.getAllSurveillantsByModuleLocal(matiere, nomLocal);

            if (!surveillants.isEmpty()) {
                String[] surveillantsArray = surveillants.split(", ");
                for (int j = 0; j < surveillantsArray.length && j < 5; j++) {
                    data[i][j + 1] = surveillantsArray[j]; 
                }
            }

            data[i][6] = test.getAllSurveillancesByModuleLocal(matiere, nomLocal);
        }

        table = new JTable(data, columnNames);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setGridColor(Color.LIGHT_GRAY);

        String[] parts = utilisateur.split("_", 2);
        String prenomChef = parts[0];
        String nomChef = parts.length > 1 ? parts[1] : "";

        ArrayList<String> membres = test.getMembresDepartement(nomChef, prenomChef);

        String[] membresArray = membres.toArray(new String[0]);

        profComboBoxes = new JComboBox[locaux.size() * 5];
        for (int i = 0; i < locaux.size(); i++) {
            for (int j = 1; j < 6; j++) {

                JComboBox<String> comboBox = new JComboBox<>(membresArray);
                comboBox.setFont(new Font("Arial", Font.PLAIN, 12));

                table.getColumnModel().getColumn(j).setCellEditor(new DefaultCellEditor(comboBox));

                profComboBoxes[(i * 5) + (j - 1)] = comboBox;
            }
        }

        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton btnEnregistrerLesAffectations = new JButton("Enregistrer les affectations");
        btnEnregistrerLesAffectations.setForeground(Color.WHITE);
        btnEnregistrerLesAffectations.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEnregistrerLesAffectations.setBackground(new Color(120, 205, 233));
        btnEnregistrerLesAffectations.addActionListener(e -> {
            try {
                String[] heures = duration.split("-");
                if (heures.length != 2) {
                    throw new IllegalArgumentException("Formato de duración no válido. Se esperaba 'HH:MM-HH:MM'.");
                }
                String heureDebut = heures[0].strip(); 
                String heureFin = heures[1].strip();  

                for (int i = 0; i < table.getRowCount(); i++) {
                    String local = (String) table.getValueAt(i, 0);
                    String [] part = local.split(" ", 2);
                    String type = part[0];
                    local = part.length > 1 ? part[1] : "";

                    String[] surveillants = new String[5];

                    for (int j = 1; j <= 5; j++) {
                        surveillants[j - 1] = (String) table.getValueAt(i, j);
                    }

                    test.modifierOuAffecterSurveillance(local, surveillants, matiere, date, heureDebut, heureFin, session);
                }

                JOptionPane.showMessageDialog(frame, "Affectations enregistrées avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException | IllegalArgumentException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Erreur lors de l'enregistrement des affectations: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(btnEnregistrerLesAffectations);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.getContentPane().add(mainPanel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}