package gestion.surveillances.gui;

import gestion.surveillances.Local;
import gestion.surveillances.Test;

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

public class GestionLocaux {

    private JFrame frame;
    private JPanel contentPane;
    private JTextField textFieldNom;
    private JComboBox<String> comboBoxType;
    private JTable tableLocaux;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionLocaux(String utilisateur) throws SQLException {
        test = new Test();
        initialize();
        loadLocaux();
        this.utilisateur = utilisateur;
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Locaux");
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

        JLabel lblTitre = new JLabel("Gestion des Locaux");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(300, 20, 300, 30);
        contentPane.add(lblTitre);

        JLabel lblNom = new JLabel("Nom du local:");
        lblNom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblNom.setBounds(50, 80, 150, 20);
        contentPane.add(lblNom);

        textFieldNom = new JTextField();
        textFieldNom.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldNom.setBounds(200, 80, 300, 25);
        contentPane.add(textFieldNom);
        textFieldNom.setColumns(10);

        JLabel lblType = new JLabel("Type de local:");
        lblType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblType.setBounds(50, 120, 150, 20);
        contentPane.add(lblType);

        comboBoxType = new JComboBox<>(new String[]{"Salle", "Amphithéâtre"});
        comboBoxType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxType.setBounds(200, 120, 300, 25);
        contentPane.add(comboBoxType);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setBounds(520, 120, 150, 30);
        btnAjouter.addActionListener(e -> {
            String nom = textFieldNom.getText();
            String type = (String) comboBoxType.getSelectedItem();

            if (!nom.isEmpty() && type != null) {
                Local newLocal = new Local(nom, type);
                try {
                    test.ajouterLocal(newLocal);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                tableModel.addRow(new Object[]{type + " " + nom}); 
                textFieldNom.setText("");

                JOptionPane.showMessageDialog(frame, "Local ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        String[] columnNames = {"Local"}; 
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableLocaux = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableLocaux);
        scrollPane.setBounds(165, 200, 452, 250);
        contentPane.add(scrollPane);
        
        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 484, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableLocaux.getSelectedRow();
            if (selectedRow != -1) {
                String currentLocal = (String) tableModel.getValueAt(selectedRow, 0);
                String[] parts = currentLocal.split(" "); 
                String currentType = parts[0];
                String currentNom = parts[1];

                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(2, 2));

                JTextField textFieldNewNom = new JTextField(currentNom);
                JComboBox<String> comboBoxNewType = new JComboBox<>(new String[]{"Salle", "Amphithéâtre"});
                comboBoxNewType.setSelectedItem(currentType);

                panel.add(new JLabel("Nouveau nom:"));
                panel.add(textFieldNewNom);
                panel.add(new JLabel("Nouveau type:"));
                panel.add(comboBoxNewType);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier le local",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (result == 0) {
                    String newNom = textFieldNewNom.getText();
                    String newType = (String) comboBoxNewType.getSelectedItem();

                    if (!newNom.isEmpty() && newType != null) {
                        Local updatedLocal = new Local(newNom, newType);
                        try {
                            test.modifierLocal(currentNom, updatedLocal);
                        } catch (SQLException e1) {
                            e1.printStackTrace();
                        }

                        tableModel.setValueAt(newType + " " + newNom, selectedRow, 0);

                        JOptionPane.showMessageDialog(frame, "Local modifié avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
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
            int selectedRow = tableLocaux.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer ce local?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (option == 0) { 
                    String local = (String) tableModel.getValueAt(selectedRow, 0);
                    String nom = local.split(" ")[1]; 
                    try {
                        test.supprimerLocal(nom);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Local supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }

    private void loadLocaux() throws SQLException {
        ArrayList<Local> locaux = test.getAllLocals();
        for (Local local : locaux) {
            tableModel.addRow(new Object[]{
                local.getType() + " " + local.getNom()
            });
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}