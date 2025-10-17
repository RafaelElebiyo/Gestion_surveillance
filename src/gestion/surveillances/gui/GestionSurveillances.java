package gestion.surveillances.gui;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import gestion.surveillances.Test;
import gestion.surveillances.Examen;
import java.util.ArrayList;

public class GestionSurveillances {

    private JFrame frame;
    private JPanel contentPane;
    private String utilisateur;
    private JTable table;
    private DefaultTableModel tableModel;

    public GestionSurveillances(String utilisateur) throws SQLException {
        this.utilisateur = utilisateur;
        initialize();
        loadExamens();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Surveillances");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 800, 500);
        frame.setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(128, 128, 128));

        JMenu menuActions = new JMenu("Actions");
        menuActions.setForeground(new Color(255, 255, 255));
        menuActions.setBackground(new Color(128, 128, 128));

        JMenuItem menuItemDeconnecter = new JMenuItem("Se déconnecter");
        menuItemDeconnecter.setForeground(new Color(255, 255, 255));
        menuItemDeconnecter.setBackground(new Color(128, 128, 128));
        menuItemDeconnecter.addActionListener(e -> {
            AuthentificationGUI authGUI = new AuthentificationGUI();
            authGUI.setVisible(true);
            frame.dispose();
        });

        JMenuItem menuItemRetourner = new JMenuItem("Retourner");
        menuItemRetourner.setForeground(new Color(255, 255, 255));
        menuItemRetourner.setBackground(new Color(128, 128, 128));
        menuItemRetourner.addActionListener(e -> {
            MenuChefDepartement authGUI = new MenuChefDepartement(utilisateur);
            authGUI.setVisible(true);
            frame.dispose();
        });

        menuActions.add(menuItemDeconnecter);
        menuActions.add(menuItemRetourner);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitre = new JLabel("Gestion des Surveillances");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitre.setBounds(300, 10, 250, 30);
        contentPane.add(lblTitre);

        String[] columnNames = {"Module", "Filiere", "Session", "Date", "Duration", "Locales", "Total Surveillants"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 50, 760, 300);
        contentPane.add(scrollPane);

        JButton btnModifierAffectations = new JButton("Gerer Affectations");
        btnModifierAffectations.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifierAffectations.setBackground(new Color(120, 205, 233));
        btnModifierAffectations.setForeground(Color.WHITE);
        btnModifierAffectations.setBounds(293, 371, 280, 40);
        btnModifierAffectations.addActionListener(e -> {
            if (table.getSelectedRow() != -1) {
            	String module = table.getValueAt(table.getSelectedRow(), 0).toString();
                String filiere = table.getValueAt(table.getSelectedRow(), 1).toString();
                String session = table.getValueAt(table.getSelectedRow(), 2).toString();
                String date = table.getValueAt(table.getSelectedRow(), 3).toString();
                String duration = table.getValueAt(table.getSelectedRow(), 4).toString();

                AffectationSurveillances affect = null;
				try {
					affect = new AffectationSurveillances(utilisateur, module, filiere,session, date, duration);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                affect.setVisible(true);
                frame.dispose();
            }
        });
        contentPane.add(btnModifierAffectations);
    }

    private void loadExamens() throws SQLException {
        Test test = new Test();
        String[] parts = utilisateur.split("_", 2);
        String prenomChef = parts[0];
        String nomChef = parts.length > 1 ? parts[1] : "";
        ArrayList<Examen> examens = test.getAllExamensByDepartement(nomChef,prenomChef);

        tableModel.setRowCount(0);

        for (Examen examen : examens) {
            int totalSurveillants = test.getAllSurveillancesByModule(examen.getModule());

            Object[] rowData = {
                examen.getModule(),
                examen.getFiliere() + "_S" + examen.getSemestre(),
                examen.getSession(),
                examen.getDate(),
                examen.getHeureDebut() + " - " + examen.getHeureFin(),
                String.join(", ", examen.getLocales()),
                totalSurveillants
            };
            tableModel.addRow(rowData);
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}