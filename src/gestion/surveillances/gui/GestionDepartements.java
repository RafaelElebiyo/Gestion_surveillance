package gestion.surveillances.gui;

import gestion.surveillances.Departement;
import gestion.surveillances.Surveillant;
import gestion.surveillances.Test;

import java.awt.Color;
import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class GestionDepartements {

    private JFrame frame;
    private JPanel contentPane;
    private JTextField textFieldDepartement;
    private JComboBox<String> comboBoxChef; 
    private JTable tableDepartements;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionDepartements(String utilisateur) throws SQLException {
        test = new Test();
        initialize();
        loadDepartements();
        loadSurveillants();
        this.utilisateur = utilisateur;
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Départements");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 800, 500);
        frame.setLocationRelativeTo(null); 

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245)); 
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitre = new JLabel("Gestion des Départements");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(233, 22, 314, 30);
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
        
        JLabel lblDepartement = new JLabel("Nom du département:");
        lblDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDepartement.setBounds(50, 80, 150, 20);
        contentPane.add(lblDepartement);

        textFieldDepartement = new JTextField();
        textFieldDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldDepartement.setBounds(200, 80, 300, 25);
        contentPane.add(textFieldDepartement);
        textFieldDepartement.setColumns(10);

        JLabel lblChef = new JLabel("Chef du département:");
        lblChef.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblChef.setBounds(50, 120, 150, 20);
        contentPane.add(lblChef);

        comboBoxChef = new JComboBox<>(); 
        comboBoxChef.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxChef.setBounds(200, 120, 300, 25);
        contentPane.add(comboBoxChef);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233)); 
        btnAjouter.setForeground(Color.WHITE); 
        btnAjouter.setBounds(520, 80, 150, 30);
        btnAjouter.addActionListener(e -> {
            String nomDepartement = textFieldDepartement.getText();
            String chefDepartement = (String) comboBoxChef.getSelectedItem(); 

            if (!nomDepartement.isEmpty() && chefDepartement != null) {
                Departement newDepartement = new Departement(nomDepartement, chefDepartement);
                try {
                    test.ajouterDepartement(newDepartement);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                tableModel.addRow(new Object[]{nomDepartement, chefDepartement});
                textFieldDepartement.setText("");
                comboBoxChef.setSelectedIndex(0); 

                JOptionPane.showMessageDialog(frame, "Département ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        String[] columnNames = {"Département", "Chef"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableDepartements = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableDepartements);
        scrollPane.setBounds(50, 180, 700, 200);
        contentPane.add(scrollPane);

        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 400, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableDepartements.getSelectedRow();
            if (selectedRow != -1) {
                String currentDepartement = (String) tableModel.getValueAt(selectedRow, 0);
                String currentChef = (String) tableModel.getValueAt(selectedRow, 1);

                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(2, 2));

                JTextField textFieldNewDepartement = new JTextField(currentDepartement);
                JComboBox<String> comboBoxNewChef = new JComboBox<>(); 

                ArrayList<Surveillant> surveillants = null;
                try {
                    surveillants = test.getAllSurveillantsByDepartament(currentDepartement);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                for (Surveillant surveillant : surveillants) {
                    comboBoxNewChef.addItem(surveillant.getPrenom() + " " + surveillant.getNom());
                }
                comboBoxNewChef.setSelectedItem(currentChef); 

                panel.add(new JLabel("Nouveau département:"));
                panel.add(textFieldNewDepartement);
                panel.add(new JLabel("Nouveau chef:"));
                panel.add(comboBoxNewChef);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier le département",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (result == 0) { 
                    String newDepartement = textFieldNewDepartement.getText();
                    String newChef = (String) comboBoxNewChef.getSelectedItem();

                    if (!newDepartement.isEmpty() && newChef != null) {
                        Departement updatedDepartement = new Departement(newDepartement, newChef);
                        try {
                            test.modifierDepartement(currentDepartement, updatedDepartement);
                        } catch (SQLException e1) {
                            e1.printStackTrace();
                        }

                        tableModel.setValueAt(newDepartement, selectedRow, 0);
                        tableModel.setValueAt(newChef, selectedRow, 1);

                        JOptionPane.showMessageDialog(frame, "Département modifié avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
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
        btnSupprimer.setBounds(416, 400, 150, 30);
        btnSupprimer.addActionListener(e -> {
            int selectedRow = tableDepartements.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer ce département?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (option == 0) { 
                    String departement = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        test.supprimerDepartement(departement);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Département supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }

    private void loadDepartements() throws SQLException {
        ArrayList<Departement> departements = test.getAllDepartements();
        for (Departement departement : departements) {
            tableModel.addRow(new Object[]{
                departement.getDepartement(),
                departement.getChef()
            });
        }
    }

    private void loadSurveillants() throws SQLException {
        ArrayList<Surveillant> surveillants = test.getAllSurveillants();
        for (Surveillant surveillant : surveillants) {
            comboBoxChef.addItem(surveillant.getPrenom() + " " + surveillant.getNom());
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}