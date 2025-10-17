package gestion.surveillances.gui;

import gestion.surveillances.PDFGenerator;
import gestion.surveillances.Surveillance;
import gestion.surveillances.Test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Convocations {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private Test test;
    private JLabel lblTotal;
    private String profeseur;
    private ArrayList<Surveillance> surveillances;

    public Convocations(String utilisateur) throws SQLException {
        test = new Test();
        initialize();
        loadSurveillances(utilisateur);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Convocations");
        frame.setBounds(120, 100, 800, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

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

        menuActions.add(menuItemDeconnecter);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        String[] columnNames = {"Examen", "Filiere", "Date", "Duration", "Local"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 760, 300);

        frame.getContentPane().setLayout(null);
        frame.getContentPane().add(scrollPane);

        JButton btnConvo = new JButton("Télécharger convocation");
        btnConvo.setFont(new Font("Arial", Font.PLAIN, 13));
        btnConvo.setBackground(new Color(140, 197, 242));
        btnConvo.setForeground(Color.WHITE);
        btnConvo.setBounds(281, 380, 174, 36);
        btnConvo.addActionListener(e -> {
            try {
                generatePDF(profeseur, surveillances);
                JOptionPane.showMessageDialog(frame,
                        "Votre PDF a été téléchargé avec succès.\nVous pouvez le trouver dans le dossier de téléchargements de votre PC.",
                        "Téléchargement réussi",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        frame.getContentPane().add(btnConvo);

        JLabel lblNewLabel = new JLabel("Total :");
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 14));
        lblNewLabel.setBounds(20, 342, 65, 22);
        frame.getContentPane().add(lblNewLabel);

        lblTotal = new JLabel("0");
        lblTotal.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTotal.setBounds(64, 342, 65, 22);
        frame.getContentPane().add(lblTotal);
    }

    private void loadSurveillances(String utilisateur) throws SQLException {
        String[] parts = utilisateur.split("_", 2);
        String prenomSurv = parts[0];
        String nomSurv = parts.length > 1 ? parts[1] : "";
        profeseur = nomSurv + " " + prenomSurv;
        surveillances = test.getAllSurveillancesBySurveillant(nomSurv, prenomSurv);

        tableModel.setRowCount(0);

        for (Surveillance surveillance : surveillances) {
            Object[] rowData = {
                    surveillance.getModule(),
                    surveillance.getFiliere(),
                    surveillance.getDate(),
                    surveillance.getDuration(),
                    surveillance.getLocal()
            };
            tableModel.addRow(rowData);
        }

        lblTotal.setText(String.valueOf(surveillances.size()));
    }

    private void generatePDF(String profeseur, ArrayList<Surveillance> surveillances) {
        List<String[]> data = new ArrayList<>();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String[] row = new String[tableModel.getColumnCount()];
            for (int j = 0; j < tableModel.getColumnCount(); j++) {
                row[j] = tableModel.getValueAt(i, j).toString();
            }
            data.add(row);
        }

        PDFGenerator.generatePDF("convocation.pdf", data, profeseur, surveillances);
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}