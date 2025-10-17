package gestion.surveillances.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MenuChefDepartement {

    private JFrame frame;
    private JPanel contentPane;
    private String utilisateur;

    public MenuChefDepartement(String utilisateur) {
        this.utilisateur = utilisateur;
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Menu Chef de Département");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 600, 400);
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

        menuActions.add(menuItemDeconnecter);

        menuBar.add(menuActions);

        frame.setJMenuBar(menuBar);

        JLabel lblBienvenu = new JLabel("Bienvenue, " + utilisateur);
        lblBienvenu.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblBienvenu.setBounds(110, 20, 377, 30);
        contentPane.add(lblBienvenu);

        JButton btnGestionExamens = new JButton("Gestion des examens");
        btnGestionExamens.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionExamens.setBackground(new Color(120, 205, 233)); 
        btnGestionExamens.setForeground(Color.WHITE);
        btnGestionExamens.setBounds(131, 106, 300, 40);
        btnGestionExamens.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                GestionExamens gestionExamens = null;
				try {
					gestionExamens = new GestionExamens(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionExamens.setVisible(true);
                frame.dispose(); 
            }
        });
        contentPane.add(btnGestionExamens);

        JButton btnGestionSurveillances = new JButton("Gestion des surveillances");
        btnGestionSurveillances.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionSurveillances.setBackground(new Color(120, 205, 233)); 
        btnGestionSurveillances.setForeground(Color.WHITE);
        btnGestionSurveillances.setBounds(131, 170, 300, 40); 
        btnGestionSurveillances.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GestionSurveillances gestionSurveillances = null;
				try {
					gestionSurveillances = new GestionSurveillances(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionSurveillances.setVisible(true);
                frame.dispose(); 
            }
        });
        contentPane.add(btnGestionSurveillances);

    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}