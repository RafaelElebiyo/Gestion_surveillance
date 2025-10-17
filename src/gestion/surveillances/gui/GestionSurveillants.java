package gestion.surveillances.gui;

import gestion.surveillances.Test;
import gestion.surveillances.Departement;
import gestion.surveillances.Surveillant;

import java.awt.Color;
import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import javax.swing.JComboBox;

public class GestionSurveillants {

    private JFrame frame;
    private JPanel contentPane;
    private JTextField textFieldNom;
    private JTextField textFieldPrenom;
    private JComboBox<String> comboBoxType;
    private JComboBox<String> comboBoxDepartement;
    private JTable tableSurveillants;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionSurveillants(String utilisateur) throws SQLException {
        this.utilisateur = utilisateur;
        test = new Test();
        initialize();
        loadSurveillants();
        loadDepartements();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Surveillants");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(200, 200, 900, 700);
        frame.setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitre = new JLabel("Gestion des Surveillants");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(223, 23, 300, 30);
        contentPane.add(lblTitre);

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
            MenuAdmin authGUI = new MenuAdmin(utilisateur);
            authGUI.setVisible(true);
            frame.dispose();
        });

        menuActions.add(menuItemDeconnecter);
        menuActions.add(menuItemRetourner);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        JLabel lblNom = new JLabel("Nom:");
        lblNom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblNom.setBounds(50, 80, 150, 20);
        contentPane.add(lblNom);

        textFieldNom = new JTextField();
        textFieldNom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldNom.setBounds(200, 80, 300, 25);
        contentPane.add(textFieldNom);
        textFieldNom.setColumns(10);

        JLabel lblPrenom = new JLabel("Prénom:");
        lblPrenom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPrenom.setBounds(50, 120, 150, 20);
        contentPane.add(lblPrenom);

        textFieldPrenom = new JTextField();
        textFieldPrenom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldPrenom.setBounds(200, 120, 300, 25);
        contentPane.add(textFieldPrenom);
        textFieldPrenom.setColumns(10);

        JLabel lblType = new JLabel("Type:");
        lblType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblType.setBounds(50, 160, 150, 20);
        contentPane.add(lblType);

        comboBoxType = new JComboBox<>(new String[]{"Administratif", "Enseignant"});
        comboBoxType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxType.setBounds(200, 160, 300, 25);
        contentPane.add(comboBoxType);

        JLabel lblDepartement = new JLabel("Département:");
        lblDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDepartement.setBounds(50, 200, 150, 20);
        contentPane.add(lblDepartement);

        comboBoxDepartement = new JComboBox<>();
        comboBoxDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxDepartement.setBounds(200, 200, 300, 25);
        contentPane.add(comboBoxDepartement);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setBounds(520, 120, 150, 30);
        btnAjouter.addActionListener(e -> {
            String nom = textFieldNom.getText();
            String prenom = textFieldPrenom.getText();
            String type = (String) comboBoxType.getSelectedItem();
            String departement = (String) comboBoxDepartement.getSelectedItem();

            if (!nom.isEmpty() && !prenom.isEmpty() && type != null && departement != null) {
                Surveillant newSurveillant = new Surveillant(nom, prenom, type, departement);
                try {
                    test.ajouterSurveillant(newSurveillant);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                tableModel.addRow(new Object[]{nom, prenom, type, departement});
                textFieldNom.setText("");
                textFieldPrenom.setText("");

                JOptionPane.showMessageDialog(frame, "Surveillant ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        String[] columnNames = {"Nom", "Prénom", "Type", "Département"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableSurveillants = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableSurveillants);
        scrollPane.setBounds(50, 250, 700, 250);
        contentPane.add(scrollPane);

        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 520, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableSurveillants.getSelectedRow();
            if (selectedRow != -1) {
                String currentNom = (String) tableModel.getValueAt(selectedRow, 0);
                String currentPrenom = (String) tableModel.getValueAt(selectedRow, 1);
                String currentType = (String) tableModel.getValueAt(selectedRow, 2);
                String currentDepartement = (String) tableModel.getValueAt(selectedRow, 3);

                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(4, 2));

                JTextField textFieldNewNom = new JTextField(currentNom);
                JTextField textFieldNewPrenom = new JTextField(currentPrenom);
                JComboBox<String> comboBoxNewType = new JComboBox<>(new String[]{"Administratif", "Enseignant"});
                JComboBox<String> comboBoxNewDepartement = new JComboBox<>();

                ArrayList<Departement> departements = null;
                try {
                    departements = test.getAllDepartements();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                for (Departement dep : departements) {
                    comboBoxNewDepartement.addItem(dep.getDepartement());
                }
                comboBoxNewType.setSelectedItem(currentType);
                comboBoxNewDepartement.setSelectedItem(currentDepartement);

                panel.add(new JLabel("Nouveau nom:"));
                panel.add(textFieldNewNom);
                panel.add(new JLabel("Nouveau prénom:"));
                panel.add(textFieldNewPrenom);
                panel.add(new JLabel("Nouveau type:"));
                panel.add(comboBoxNewType);
                panel.add(new JLabel("Nouveau département:"));
                panel.add(comboBoxNewDepartement);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier le surveillant",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (result == 0) { 
                    String newNom = textFieldNewNom.getText();
                    String newPrenom = textFieldNewPrenom.getText();
                    String newType = (String) comboBoxNewType.getSelectedItem();
                    String newDepartement = (String) comboBoxNewDepartement.getSelectedItem();

                    if (!newNom.isEmpty() && !newPrenom.isEmpty() && newType != null && newDepartement != null) {
                        Surveillant updatedSurveillant = new Surveillant(newNom, newPrenom, newType, newDepartement);
                        try {
                            test.modifierSurveillant(currentNom, updatedSurveillant);
                        } catch (SQLException e1) {
                            e1.printStackTrace();
                        }

                        tableModel.setValueAt(newNom, selectedRow, 0);
                        tableModel.setValueAt(newPrenom, selectedRow, 1);
                        tableModel.setValueAt(newType, selectedRow, 2);
                        tableModel.setValueAt(newDepartement, selectedRow, 3);

                        JOptionPane.showMessageDialog(frame, "Surveillant modifié avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à modifier.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnModifier);

        JButton btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSupprimer.setBackground(new Color(255, 99, 71));
        btnSupprimer.setForeground(Color.WHITE);
        btnSupprimer.setBounds(416, 520, 150, 30);
        btnSupprimer.addActionListener(e -> {
            int selectedRow = tableSurveillants.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer ce surveillant?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (option == 0) { 
                    String nom = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        test.supprimerSurveillant(nom);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Surveillant supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }

    private void loadSurveillants() throws SQLException {
        ArrayList<Surveillant> surveillants = test.getAllSurveillants();
        for (Surveillant surveillant : surveillants) {
            tableModel.addRow(new Object[]{
                surveillant.getNom(),
                surveillant.getPrenom(),
                surveillant.getType(),
                surveillant.getDepartement()
            });
        }
    }

    private void loadDepartements() throws SQLException {
        ArrayList<Departement> departements = test.getAllDepartements();
        for (Departement dep : departements) {
            comboBoxDepartement.addItem(dep.getDepartement());
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}