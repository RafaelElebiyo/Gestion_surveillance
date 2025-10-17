package gestion.surveillances.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MenuAdmin {

    private JFrame frame;
    private JPanel contentPane;
    private String utilisateur;

    public MenuAdmin(String utilisateur) {
        this.utilisateur = utilisateur; 
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Menu Administrateur");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 600, 500);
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

        JLabel lblBienvenu = new JLabel("Bienvenu, " + utilisateur);
        lblBienvenu.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblBienvenu.setBounds(150, 20, 300, 30);
        contentPane.add(lblBienvenu);

        JButton btnGestionDepartements = new JButton("Gestion des départements");
        btnGestionDepartements.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionDepartements.setBackground(new Color(120, 205, 233));
        btnGestionDepartements.setForeground(Color.WHITE);
        btnGestionDepartements.setBounds(150, 80, 300, 40);
        btnGestionDepartements.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                GestionDepartements gestionDepartements = null;
				try {
					gestionDepartements = new GestionDepartements(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionDepartements.setVisible(true); 
            }
        });
        contentPane.add(btnGestionDepartements);

        JButton btnGestionFilieres = new JButton("Gestion des filières");
        btnGestionFilieres.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionFilieres.setBackground(new Color(120, 205, 233));
        btnGestionFilieres.setForeground(Color.WHITE);
        btnGestionFilieres.setBounds(150, 140, 300, 40);
        btnGestionFilieres.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                GestionFilieres gestionFilieres = null;
				try {
					gestionFilieres = new GestionFilieres(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionFilieres.setVisible(true); 
            }
        });
        contentPane.add(btnGestionFilieres);

        JButton btnGestionModules = new JButton("Gestion des modules");
        btnGestionModules.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionModules.setBackground(new Color(120, 205, 233)); 
        btnGestionModules.setForeground(Color.WHITE); 
        btnGestionModules.setBounds(150, 200, 300, 40);
        btnGestionModules.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                GestionModules gestionModules = null;
				try {
					gestionModules = new GestionModules(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionModules.setVisible(true); 
            }
        });
        contentPane.add(btnGestionModules);
        
        JButton btnGestionSurveillants = new JButton("Gestion des surveillants");
        btnGestionSurveillants.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionSurveillants.setBackground(new Color(120, 205, 233)); 
        btnGestionSurveillants.setForeground(Color.WHITE);
        btnGestionSurveillants.setBounds(150, 322, 300, 40);
        btnGestionSurveillants.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                GestionSurveillants gestionSurveillants = null;
				try {
					gestionSurveillants = new GestionSurveillants(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionSurveillants.setVisible(true);
                frame.dispose(); 
            }
        });
        contentPane.add(btnGestionSurveillants);

        JButton btnGestionLocaux = new JButton("Gestion des locaux");
        btnGestionLocaux.setForeground(Color.WHITE);
        btnGestionLocaux.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGestionLocaux.setBackground(new Color(120, 205, 233));
        btnGestionLocaux.setBounds(150, 261, 300, 40);
        btnGestionLocaux.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                GestionLocaux gestionLocaux = null;
				try {
					gestionLocaux = new GestionLocaux(utilisateur);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
                gestionLocaux.setVisible(true); 
            }
        });
        contentPane.add(btnGestionLocaux);
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}