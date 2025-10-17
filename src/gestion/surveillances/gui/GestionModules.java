package gestion.surveillances.gui;

import gestion.surveillances.Test;
import gestion.surveillances.Module;
import gestion.surveillances.Filiere;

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

public class GestionModules {

    private JFrame frame;
    private JPanel contentPane;
    private JTextField textFieldModule;
    private JComboBox<String> comboBoxSemestre; 
    private JComboBox<String> comboBoxFiliere;
    private JTable tableModules;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionModules(String utilisateur) throws SQLException {
        test = new Test();
        initialize();
        loadModules();
        loadFilieres();
        this.utilisateur = utilisateur;
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Modules");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(200, 200, 900, 600);
        frame.setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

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

        JLabel lblTitre = new JLabel("Gestion des Modules");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(300, 20, 300, 30);
        contentPane.add(lblTitre);

        JLabel lblModule = new JLabel("Nom du module:");
        lblModule.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblModule.setBounds(50, 80, 150, 20);
        contentPane.add(lblModule);

        textFieldModule = new JTextField();
        textFieldModule.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldModule.setBounds(200, 80, 300, 25);
        contentPane.add(textFieldModule);
        textFieldModule.setColumns(10);

        JLabel lblSemestre = new JLabel("Semestre:");
        lblSemestre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSemestre.setBounds(50, 120, 150, 20);
        contentPane.add(lblSemestre);

        comboBoxSemestre = new JComboBox<>(new String[]{"S1", "S2", "S3", "S4", "S5", "S6"});
        comboBoxSemestre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxSemestre.setBounds(200, 120, 300, 25);
        contentPane.add(comboBoxSemestre);

        JLabel lblFiliere = new JLabel("Filière:");
        lblFiliere.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblFiliere.setBounds(50, 160, 150, 20);
        contentPane.add(lblFiliere);

        comboBoxFiliere = new JComboBox<>();
        comboBoxFiliere.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxFiliere.setBounds(200, 160, 300, 25);
        contentPane.add(comboBoxFiliere);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setBounds(520, 120, 150, 30);
        btnAjouter.addActionListener(e -> {
            String nomModule = textFieldModule.getText();
            String semestre = (String) comboBoxSemestre.getSelectedItem();
            String filiere = (String) comboBoxFiliere.getSelectedItem();

            if (!nomModule.isEmpty() && semestre != null && filiere != null) {
                try {
                    int semestreInt = Integer.parseInt(semestre.replace("S", ""));
                    Module newModule = new Module(0, nomModule, filiere, semestreInt);
                    try {
                        test.ajouterModule(newModule);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }

                    tableModel.addRow(new Object[]{nomModule, filiere, semestre});
                    textFieldModule.setText("");
                    comboBoxSemestre.setSelectedIndex(0);

                    JOptionPane.showMessageDialog(frame, "Module ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Erreur lors de la conversion du semestre.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        String[] columnNames = {"Module", "Filière", "Semestre"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModules = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableModules);
        scrollPane.setBounds(50, 200, 700, 250);
        contentPane.add(scrollPane);

        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 484, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableModules.getSelectedRow();
            if (selectedRow != -1) {
                String currentModule = (String) tableModel.getValueAt(selectedRow, 0);
                String currentFiliere = (String) tableModel.getValueAt(selectedRow, 1);
                String currentSemestre = (String) tableModel.getValueAt(selectedRow, 2);

                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(3, 2));

                JTextField textFieldNewModule = new JTextField(currentModule);
                JComboBox<String> comboBoxNewFiliere = new JComboBox<>();
                JComboBox<String> comboBoxNewSemestre = new JComboBox<>(new String[]{"S1", "S2", "S3", "S4", "S5", "S6"});

                ArrayList<Filiere> filieres = null;
                try {
                    filieres = test.getAllFilieres();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                for (Filiere filiere : filieres) {
                    comboBoxNewFiliere.addItem(filiere.getAbreviation());
                }
                comboBoxNewFiliere.setSelectedItem(currentFiliere);
                comboBoxNewSemestre.setSelectedItem(currentSemestre);

                panel.add(new JLabel("Nouveau module:"));
                panel.add(textFieldNewModule);
                panel.add(new JLabel("Nouvelle filière:"));
                panel.add(comboBoxNewFiliere);
                panel.add(new JLabel("Nouveau semestre:"));
                panel.add(comboBoxNewSemestre);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier le module",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (result == 0) { 
                    String newModule = textFieldNewModule.getText();
                    String newFiliere = (String) comboBoxNewFiliere.getSelectedItem();
                    String newSemestre = (String) comboBoxNewSemestre.getSelectedItem();

                    if (!newModule.isEmpty() && !newFiliere.isEmpty() && newSemestre != null) {
                        try {
                            int semestreInt = Integer.parseInt(newSemestre.replace("S", ""));
                            Module updatedModule = new Module(0, newModule, newFiliere, semestreInt);

                            try {
                                test.modifierModule(currentModule, updatedModule);
                            } catch (SQLException e1) {
                                e1.printStackTrace();
                            }

                            tableModel.setValueAt(newModule, selectedRow, 0);
                            tableModel.setValueAt(newFiliere, selectedRow, 1);
                            tableModel.setValueAt(newSemestre, selectedRow, 2);

                            JOptionPane.showMessageDialog(frame, "Module modifié avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(frame, "Erreur lors de la conversion du semestre.", "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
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
        btnSupprimer.setBounds(416, 484, 150, 30);
        btnSupprimer.addActionListener(e -> {
            int selectedRow = tableModules.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer ce module?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (option == 0) { 
                    String module = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        test.supprimerModule(module);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Module supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }


    private void loadModules() throws SQLException {
        ArrayList<Module> modules = test.getAllModules();
        for (Module module : modules) {
            tableModel.addRow(new Object[]{
                module.getModule(),
                module.getFiliere(),
                "S" + module.getSemestre(),
            });
        }
    }

    private void loadFilieres() throws SQLException {
        ArrayList<Filiere> filieres = test.getAllFilieres();
        for (Filiere filiere : filieres) {
            comboBoxFiliere.addItem(filiere.getAbreviation());
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}