package gestion.surveillances.gui;

import gestion.surveillances.Test;
import gestion.surveillances.Filiere;
import gestion.surveillances.Departement;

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

public class GestionFilieres {

    private JFrame frame;
    private JPanel contentPane;
    private JTextField textFieldFiliere;
    private JTextField textFieldAbreviation;
    private JComboBox<String> comboBoxDepartement;
    private JTable tableFilieres;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionFilieres(String utilisateur) throws SQLException {
        test = new Test();
        initialize();
        loadFilieres();
        loadDepartements();
        this.utilisateur = utilisateur;
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion des Filières");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(200, 200, 900, 600);
        frame.setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

        // Crear la barra de menú
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(128, 128, 128));

        // Crear el menú "Acciones"
        JMenu menuActions = new JMenu("Actions");
        menuActions.setForeground(new Color(255, 255, 255));
        menuActions.setBackground(new Color(128, 128, 128));

        // Crear el ítem "Se déconnecter"
        JMenuItem menuItemDeconnecter = new JMenuItem("Se déconnecter");
        menuItemDeconnecter.setForeground(new Color(255, 255, 255));
        menuItemDeconnecter.setBackground(new Color(128, 128, 128));
        menuItemDeconnecter.addActionListener(e -> {
            AuthentificationGUI authGUI = new AuthentificationGUI();
            authGUI.setVisible(true);
            frame.dispose();
        });

        // Crear el ítem "Retourner"
        JMenuItem menuItemRetourner = new JMenuItem("Retourner");
        menuItemRetourner.setForeground(new Color(255, 255, 255));
        menuItemRetourner.setBackground(new Color(128, 128, 128));
        menuItemRetourner.addActionListener(e -> {
            MenuAdmin authGUI = new MenuAdmin(utilisateur);
            authGUI.setVisible(true);
            frame.dispose();
        });

        // Agregar los ítems al menú
        menuActions.add(menuItemDeconnecter);
        menuActions.add(menuItemRetourner);

        // Agregar el menú a la barra de menú
        menuBar.add(menuActions);

        // Asignar la barra de menú al frame
        frame.setJMenuBar(menuBar);

        // Título de la ventana
        JLabel lblTitre = new JLabel("Gestion des Filières");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(300, 20, 300, 30);
        contentPane.add(lblTitre);

        // Campo de texto para el nombre de la filière
        JLabel lblFiliere = new JLabel("Nom de la filière:");
        lblFiliere.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblFiliere.setBounds(50, 80, 150, 20);
        contentPane.add(lblFiliere);

        textFieldFiliere = new JTextField();
        textFieldFiliere.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldFiliere.setBounds(200, 80, 300, 25);
        contentPane.add(textFieldFiliere);
        textFieldFiliere.setColumns(10);

        // Campo de texto para la abreviation
        JLabel lblAbreviation = new JLabel("Abréviation:");
        lblAbreviation.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblAbreviation.setBounds(50, 120, 150, 20);
        contentPane.add(lblAbreviation);

        textFieldAbreviation = new JTextField();
        textFieldAbreviation.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textFieldAbreviation.setBounds(200, 120, 300, 25);
        contentPane.add(textFieldAbreviation);
        textFieldAbreviation.setColumns(10);

        // ComboBox para el département
        JLabel lblDepartement = new JLabel("Département:");
        lblDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDepartement.setBounds(50, 160, 150, 20);
        contentPane.add(lblDepartement);

        comboBoxDepartement = new JComboBox<>();
        comboBoxDepartement.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxDepartement.setBounds(200, 160, 300, 25);
        contentPane.add(comboBoxDepartement);

        // Botón "Ajouter"
        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setBounds(520, 120, 150, 30);
        btnAjouter.addActionListener(e -> {
            String nomFiliere = textFieldFiliere.getText();
            String abreviation = textFieldAbreviation.getText();
            String departement = (String) comboBoxDepartement.getSelectedItem();

            if (!nomFiliere.isEmpty() && !abreviation.isEmpty() && departement != null) {
                Filiere newFiliere = new Filiere(0, nomFiliere, abreviation, departement);
                try {
                    test.ajouterFiliere(newFiliere);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                // Actualizar la tabla
                tableModel.addRow(new Object[]{nomFiliere, abreviation, departement});
                textFieldFiliere.setText("");
                textFieldAbreviation.setText("");

                JOptionPane.showMessageDialog(frame, "Filière ajoutée avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        // Crear la tabla
        String[] columnNames = {"Filière", "Abréviation", "Département"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableFilieres = new JTable(tableModel);

        // Hacer que la tabla sea desplazable
        JScrollPane scrollPane = new JScrollPane(tableFilieres);
        scrollPane.setBounds(50, 200, 700, 250);
        contentPane.add(scrollPane);

        // Botón "Modifier"
        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 484, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableFilieres.getSelectedRow();
            if (selectedRow != -1) {
                String currentFiliere = (String) tableModel.getValueAt(selectedRow, 0);
                String currentAbreviation = (String) tableModel.getValueAt(selectedRow, 1);
                String currentDepartement = (String) tableModel.getValueAt(selectedRow, 2);

                // Crear un panel para el cuadro de diálogo
                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(3, 2));

                JTextField textFieldNewFiliere = new JTextField(currentFiliere);
                JTextField textFieldNewAbreviation = new JTextField(currentAbreviation);
                JComboBox<String> comboBoxNewDepartement = new JComboBox<>();

                // Cargar los départements en el nuevo JComboBox
                ArrayList<Departement> departements = null;
                try {
                    departements = test.getAllDepartement();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                for (Departement dep : departements) {
                    comboBoxNewDepartement.addItem(dep.getDepartement());
                }
                comboBoxNewDepartement.setSelectedItem(currentDepartement); // Seleccionar el département actual

                panel.add(new JLabel("Nouvelle filière:"));
                panel.add(textFieldNewFiliere);
                panel.add(new JLabel("Nouvelle abréviation:"));
                panel.add(textFieldNewAbreviation);
                panel.add(new JLabel("Nouveau département:"));
                panel.add(comboBoxNewDepartement);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier la filière",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] // "Annuler" como botón por defecto
                );

                if (result == 0) { // "Oui" corresponde al índice 0
                    String newFiliere = textFieldNewFiliere.getText();
                    String newAbreviation = textFieldNewAbreviation.getText();
                    String newDepartement = (String) comboBoxNewDepartement.getSelectedItem();

                    if (!newFiliere.isEmpty() && !newAbreviation.isEmpty() && !newDepartement.isEmpty()) {
                        Filiere updatedFiliere = new Filiere(0, newFiliere, newAbreviation, newDepartement);

                        try {
                            test.modifierFiliere(currentFiliere, updatedFiliere);
                        } catch (SQLException e1) {
                            e1.printStackTrace();
                        }

                        // Actualizar la tabla
                        tableModel.setValueAt(newFiliere, selectedRow, 0);
                        tableModel.setValueAt(newAbreviation, selectedRow, 1);
                        tableModel.setValueAt(newDepartement, selectedRow, 2);

                        JOptionPane.showMessageDialog(frame, "Filière modifiée avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à modifier.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnModifier);

        // Botón "Supprimer"
        JButton btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSupprimer.setBackground(new Color(255, 99, 71));
        btnSupprimer.setForeground(Color.WHITE);
        btnSupprimer.setBounds(416, 484, 150, 30);
        btnSupprimer.addActionListener(e -> {
            int selectedRow = tableFilieres.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer cette filière?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1] // "Annuler" como botón por defecto
                );

                if (option == 0) { // "Oui" corresponde al índice 0
                    String filiere = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        test.supprimerFiliere(filiere);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Filière supprimée avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }

    /**
     * Carga las filières desde la base de datos y las agrega a la tabla.
     * @throws SQLException 
     */
    private void loadFilieres() throws SQLException {
        ArrayList<Filiere> filieres = test.getAllFilieres();
        for (Filiere filiere : filieres) {
            tableModel.addRow(new Object[]{
                filiere.getFiliere(),
                filiere.getAbreviation(),
                filiere.getDepartement(),
            });
        }
    }

    private void loadDepartements() throws SQLException {
        ArrayList<Departement> departements = test.getAllDepartement();
        for (Departement dep : departements) {
            comboBoxDepartement.addItem(dep.getDepartement());
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}