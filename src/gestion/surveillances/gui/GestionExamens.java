package gestion.surveillances.gui;

import gestion.surveillances.Test;
import gestion.surveillances.Examen;
import gestion.surveillances.Local;
import gestion.surveillances.Module;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;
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
import javax.swing.JFormattedTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.JCheckBox;
import javax.swing.BoxLayout;
import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;

public class GestionExamens {

    private JFrame frame;
    private JPanel contentPane;
    private JComboBox<String> comboBoxModule;
    private JDatePickerImpl datePicker;
    private JSpinner spinnerHeureDebut;
    private JSpinner spinnerHeureFin;
    private JComboBox<String> comboBoxSession;
    private JPanel panelLocales;
    private JTable tableExamens;
    private DefaultTableModel tableModel;
    private Test test;
    private String utilisateur;

    public GestionExamens(String utilisateur) throws SQLException {
        this.utilisateur = utilisateur;
        test = new Test();
        initialiser();
        chargerExamens();
        chargerLocaux();
        chargerModules();
    }

    private void initialiser() {
        frame = new JFrame();
        frame.setTitle("Gestion des Examens");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(200, 200, 900, 700);
        frame.setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 245, 245));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        frame.setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitre = new JLabel("Gestion des Examens");
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitre.setBounds(281, 26, 300, 30);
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
            MenuChefDepartement authGUI = new MenuChefDepartement(utilisateur);
            authGUI.setVisible(true);
            frame.dispose();
        });

        menuActions.add(menuItemDeconnecter);
        menuActions.add(menuItemRetourner);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        JLabel lblModule = new JLabel("Module:");
        lblModule.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblModule.setBounds(50, 80, 79, 20);
        contentPane.add(lblModule);

        comboBoxModule = new JComboBox<>();
        comboBoxModule.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxModule.setBounds(139, 78, 257, 25);
        contentPane.add(comboBoxModule);

        JLabel lblDate = new JLabel("Date:");
        lblDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDate.setBounds(50, 120, 79, 20);
        contentPane.add(lblDate);

        UtilDateModel model = new UtilDateModel();
        Properties p = new Properties();
        p.put("text.today", "Aujourd'hui");
        p.put("text.month", "Mois");
        p.put("text.year", "Année");
        JDatePanelImpl datePanel = new JDatePanelImpl(model, p);
        datePicker = new JDatePickerImpl(datePanel, new DateLabelFormatter());
        datePicker.setBounds(139, 115, 257, 25);
        contentPane.add(datePicker);

        JLabel lblHeureDebut = new JLabel("Heure de début:");
        lblHeureDebut.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblHeureDebut.setBounds(451, 115, 113, 20);
        contentPane.add(lblHeureDebut);

        spinnerHeureDebut = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor timeEditorDebut = new JSpinner.DateEditor(spinnerHeureDebut, "HH:mm:ss");
        spinnerHeureDebut.setEditor(timeEditorDebut);
        spinnerHeureDebut.setBounds(574, 115, 87, 25);
        contentPane.add(spinnerHeureDebut);

        JLabel lblHeureFin = new JLabel("Heure de fin:");
        lblHeureFin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblHeureFin.setBounds(682, 115, 97, 20);
        contentPane.add(lblHeureFin);

        spinnerHeureFin = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor timeEditorFin = new JSpinner.DateEditor(spinnerHeureFin, "HH:mm:ss");
        spinnerHeureFin.setEditor(timeEditorFin);
        spinnerHeureFin.setBounds(776, 115, 87, 25);
        contentPane.add(spinnerHeureFin);

        JLabel lblSession = new JLabel("Session:");
        lblSession.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSession.setBounds(451, 77, 150, 20);
        contentPane.add(lblSession);

        comboBoxSession = new JComboBox<>(new String[]{"Normal", "Rattrapage"});
        comboBoxSession.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBoxSession.setBounds(546, 75, 183, 25);
        contentPane.add(comboBoxSession);

        JLabel lblLocal = new JLabel("Local:");
        lblLocal.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblLocal.setBounds(50, 151, 58, 20);
        contentPane.add(lblLocal);

        panelLocales = new JPanel();
        panelLocales.setLayout(new BoxLayout(panelLocales, BoxLayout.Y_AXIS));
        panelLocales.setPreferredSize(new Dimension(257, 370)); 

        JScrollPane scrollPaneLocales = new JScrollPane(panelLocales);
        scrollPaneLocales.setBounds(139, 151, 257, 83);
        scrollPaneLocales.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS); 
        contentPane.add(scrollPaneLocales);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAjouter.setBackground(new Color(120, 205, 233));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setBounds(367, 261, 150, 30);
        btnAjouter.addActionListener(e -> {
            String module = (String) comboBoxModule.getSelectedItem();
            Date selectedDate = (Date) datePicker.getModel().getValue();
            Date selectedHeureDebut = (Date) spinnerHeureDebut.getValue();
            Date selectedHeureFin = (Date) spinnerHeureFin.getValue();
            String session = (String) comboBoxSession.getSelectedItem();

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.FRENCH);
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.FRENCH);

            String date = dateFormat.format(selectedDate);
            String heureDebut = timeFormat.format(selectedHeureDebut);
            String heureFin = timeFormat.format(selectedHeureFin);

            ArrayList<String> selectedLocales = new ArrayList<>();
            for (int i = 0; i < panelLocales.getComponentCount(); i++) {
                if (panelLocales.getComponent(i) instanceof JCheckBox) {
                    JCheckBox checkBox = (JCheckBox) panelLocales.getComponent(i);
                    if (checkBox.isSelected()) {
                        selectedLocales.add(checkBox.getText());
                    }
                }
            }

            if (module != null && selectedDate != null && selectedHeureDebut != null && selectedHeureFin != null && session != null && !selectedLocales.isEmpty()) {
                Examen examen = new Examen();
                examen.setModule(module);
                examen.setDate(date);
                examen.setHeureDebut(heureDebut);
                examen.setHeureFin(heureFin);
                examen.setSession(session);
                examen.setLocales(selectedLocales.toArray(new String[0]));

                try {
                    test.ajouterExamen(examen);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                tableModel.addRow(new Object[]{module, date, heureDebut, heureFin, session, String.join(", ", selectedLocales)});

                JOptionPane.showMessageDialog(frame, "Examen ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnAjouter);

        String[] columnNames = {"Module", "Date", "Heure de début", "Heure de fin", "Session", "Local"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableExamens = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableExamens);
        scrollPane.setBounds(23, 310, 830, 245);
        contentPane.add(scrollPane);

        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnModifier.setBackground(new Color(255, 193, 7));
        btnModifier.setForeground(Color.WHITE);
        btnModifier.setBounds(246, 580, 150, 30);
        btnModifier.addActionListener(e -> {
            int selectedRow = tableExamens.getSelectedRow();
            if (selectedRow != -1) {
                String currentModule = (String) tableModel.getValueAt(selectedRow, 0);
                String currentDate = (String) tableModel.getValueAt(selectedRow, 1);
                String currentHeureDebut = (String) tableModel.getValueAt(selectedRow, 2);
                String currentHeureFin = (String) tableModel.getValueAt(selectedRow, 3);
                String currentSession = (String) tableModel.getValueAt(selectedRow, 4);
                String currentLocal = (String) tableModel.getValueAt(selectedRow, 5);

                JPanel panel = new JPanel();
                panel.setLayout(new java.awt.GridLayout(6, 2));

                JComboBox<String> comboBoxNewModule = new JComboBox<>();
                for (int i = 0; i < comboBoxModule.getItemCount(); i++) {
                    comboBoxNewModule.addItem(comboBoxModule.getItemAt(i));
                }
                comboBoxNewModule.setSelectedItem(currentModule);

                UtilDateModel newDateModel = new UtilDateModel();
                JDatePanelImpl newDatePanel = new JDatePanelImpl(newDateModel, p);
                JDatePickerImpl newDatePicker = new JDatePickerImpl(newDatePanel, new DateLabelFormatter());
                try {
                    Date date = new SimpleDateFormat("yyyy-MM-dd").parse(currentDate);
                    newDateModel.setValue(date);
                } catch (ParseException ex) {
                    ex.printStackTrace();
                }

                JSpinner newSpinnerHeureDebut = new JSpinner(new SpinnerDateModel());
                JSpinner.DateEditor newTimeEditorDebut = new JSpinner.DateEditor(newSpinnerHeureDebut, "HH:mm");
                newSpinnerHeureDebut.setEditor(newTimeEditorDebut);
                try {
                    Date heureDebut = new SimpleDateFormat("HH:mm").parse(currentHeureDebut);
                    newSpinnerHeureDebut.setValue(heureDebut);
                } catch (ParseException ex) {
                    ex.printStackTrace();
                }

                JSpinner newSpinnerHeureFin = new JSpinner(new SpinnerDateModel());
                JSpinner.DateEditor newTimeEditorFin = new JSpinner.DateEditor(newSpinnerHeureFin, "HH:mm");
                newSpinnerHeureFin.setEditor(newTimeEditorFin);
                try {
                    Date heureFin = new SimpleDateFormat("HH:mm").parse(currentHeureFin);
                    newSpinnerHeureFin.setValue(heureFin);
                } catch (ParseException ex) {
                    ex.printStackTrace();
                }

                JComboBox<String> comboBoxNewSession = new JComboBox<>(new String[]{"Normal", "Rattrapage"});
                comboBoxNewSession.setSelectedItem(currentSession);

                JPanel newPanelLocales = new JPanel();
                newPanelLocales.setLayout(new BoxLayout(newPanelLocales, BoxLayout.Y_AXIS));
                ArrayList<Local> locals = null;
                try {
                    locals = test.getAllLocals();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                for (Local local : locals) {
                    JCheckBox checkBox = new JCheckBox(local.getType() + " " + local.getNom());
                    if (currentLocal.contains(local.getType() + " " + local.getNom())) {
                        checkBox.setSelected(true);
                    }
                    newPanelLocales.add(checkBox);
                }

                panel.add(new JLabel("Nouveau module:"));
                panel.add(comboBoxNewModule);
                panel.add(new JLabel("Nouvelle date:"));
                panel.add(newDatePicker);
                panel.add(new JLabel("Nouvelle heure de début:"));
                panel.add(newSpinnerHeureDebut);
                panel.add(new JLabel("Nouvelle heure de fin:"));
                panel.add(newSpinnerHeureFin);
                panel.add(new JLabel("Nouvelle session:"));
                panel.add(comboBoxNewSession);
                panel.add(new JLabel("Nouveau local:"));
                panel.add(newPanelLocales);

                Object[] options = {"Oui", "Annuler"};
                int result = JOptionPane.showOptionDialog(
                    frame,
                    panel,
                    "Modifier l'examen",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1] 
                );

                if (result == 0) { 
                    String newModule = (String) comboBoxNewModule.getSelectedItem();
                    Date newSelectedDate = (Date) newDatePicker.getModel().getValue();
                    Date newSelectedHeureDebut = (Date) newSpinnerHeureDebut.getValue();
                    Date newSelectedHeureFin = (Date) newSpinnerHeureFin.getValue();
                    String newSession = (String) comboBoxNewSession.getSelectedItem();

                    ArrayList<String> newSelectedLocales = new ArrayList<>();
                    for (int i = 0; i < newPanelLocales.getComponentCount(); i++) {
                        if (newPanelLocales.getComponent(i) instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) newPanelLocales.getComponent(i);
                            if (checkBox.isSelected()) {
                                newSelectedLocales.add(checkBox.getText());
                            }
                        }
                    }

                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.FRENCH);
                    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.FRENCH);

                    String newDate = dateFormat.format(newSelectedDate);
                    String newHeureDebut = timeFormat.format(newSelectedHeureDebut);
                    String newHeureFin = timeFormat.format(newSelectedHeureFin);

                    if (newModule != null && newSelectedDate != null && newSelectedHeureDebut != null && newSelectedHeureFin != null && newSession != null && !newSelectedLocales.isEmpty()) {
                        Examen updatedExamen = new Examen();
                        updatedExamen.setModule(newModule);
                        updatedExamen.setDate(newDate);
                        updatedExamen.setHeureDebut(newHeureDebut);
                        updatedExamen.setHeureFin(newHeureFin);
                        updatedExamen.setSession(newSession);
                        updatedExamen.setLocales(newSelectedLocales.toArray(new String[0]));

                        try {
                            test.modifierExamen(currentModule, updatedExamen);
                        } catch (SQLException e1) {
                            e1.printStackTrace();
                        }

                        tableModel.setValueAt(newModule, selectedRow, 0);
                        tableModel.setValueAt(newDate, selectedRow, 1);
                        tableModel.setValueAt(newHeureDebut, selectedRow, 2);
                        tableModel.setValueAt(newHeureFin, selectedRow, 3);
                        tableModel.setValueAt(newSession, selectedRow, 4);
                        tableModel.setValueAt(String.join(", ", newSelectedLocales), selectedRow, 5);

                        JOptionPane.showMessageDialog(frame, "Examen modifié avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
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
        btnSupprimer.setBounds(416, 580, 150, 30);
        btnSupprimer.addActionListener(e -> {
            int selectedRow = tableExamens.getSelectedRow();
            if (selectedRow != -1) {
                Object[] options = {"Oui", "Annuler"};
                int option = JOptionPane.showOptionDialog(
                    frame,
                    "Êtes-vous sûr de vouloir supprimer cet examen?",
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
                        test.supprimerExamen(module);
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(frame, "Examen supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Veuillez sélectionner une ligne à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        });
        contentPane.add(btnSupprimer);
    }

    private void chargerExamens() throws SQLException {
        String[] parts = utilisateur.split("_", 2);
        String prenomChef = parts[0];
        String nomChef = parts.length > 1 ? parts[1] : "";
        ArrayList<Examen> examens = test.getAllExamensByDepartement(nomChef, prenomChef);
        for (Examen examen : examens) {
            String[] locales = examen.getLocales();
            String localesConcatenes = String.join(", ", locales);

            tableModel.addRow(new Object[]{
                examen.getModule(),
                examen.getDate(),
                examen.getHeureDebut(),
                examen.getHeureFin(),
                examen.getSession(),
                localesConcatenes  
            });
        }
    }

    private void chargerLocaux() throws SQLException {
        ArrayList<Local> locals = test.getAllLocals();
        panelLocales.removeAll();
        for (Local local : locals) {
            JCheckBox checkBox = new JCheckBox(local.getType() + " " + local.getNom());
            panelLocales.add(checkBox);
        }
        panelLocales.revalidate();
        panelLocales.repaint();
    }

    private void chargerModules() throws SQLException {
        ArrayList<Module> modules = test.getAllModules();
        comboBoxModule.removeAllItems();
        for (Module module : modules) {
            comboBoxModule.addItem(module.getModule());
        }
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }

    class DateLabelFormatter extends JFormattedTextField.AbstractFormatter {
        private String datePattern = "dd-MM-yyyy";
        private SimpleDateFormat dateFormatter = new SimpleDateFormat(datePattern, Locale.FRENCH);

        @Override
        public Object stringToValue(String text) throws ParseException {
            return dateFormatter.parseObject(text);
        }

        @Override
        public String valueToString(Object value) throws ParseException {
            if (value != null) {
                Calendar cal = (Calendar) value;
                return dateFormatter.format(cal.getTime());
            }
            return "";
        }
    }
}