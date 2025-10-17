package gestion.surveillances.gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import gestion.surveillances.Authentification;

	public class AuthentificationGUI {
	
	    private JFrame frame;
	    private JPanel contentPane;
	    private JTextField textFieldUtilisateur;
	    private JPasswordField passwordField;
	
	    public static void main(String[] args) {
	        EventQueue.invokeLater(new Runnable() {
	            public void run() {
	                try {
	                    AuthentificationGUI window = new AuthentificationGUI();
	                    window.frame.setVisible(true);
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	            }
	        });
	    }
	
	    public AuthentificationGUI() {
	        initialize();
	    }
	
	    private void initialize() {
	        frame = new JFrame();
	        frame.setTitle("Authentification");
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setBounds(420, 200, 450, 300);
	        contentPane = new JPanel();
	        contentPane.setBackground(new Color(245, 245, 245)); 
	        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
	        frame.setContentPane(contentPane);
	        contentPane.setLayout(null);
	
	        JLabel lblTitre = new JLabel("Authentification");
	        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 18));
	        lblTitre.setBounds(150, 20, 150, 30);
	        contentPane.add(lblTitre);
	
	        JLabel lblUtilisateur = new JLabel("Nom d'utilisateur:");
	        lblUtilisateur.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        lblUtilisateur.setBounds(50, 80, 120, 20);
	        contentPane.add(lblUtilisateur);
	
	        textFieldUtilisateur = new JTextField();
	        textFieldUtilisateur.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        textFieldUtilisateur.setBounds(180, 80, 200, 25);
	        contentPane.add(textFieldUtilisateur);
	        textFieldUtilisateur.setColumns(10);
	
	        JLabel lblMotDePasse = new JLabel("Mot de passe:");
	        lblMotDePasse.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        lblMotDePasse.setBounds(50, 120, 120, 20);
	        contentPane.add(lblMotDePasse);
	
	        passwordField = new JPasswordField();
	        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        passwordField.setBounds(180, 120, 200, 25);
	        contentPane.add(passwordField);
	
	        JButton btnConnexion = new JButton("Se connecter");
	        btnConnexion.setFont(new Font("Segoe UI", Font.BOLD, 14));
	        btnConnexion.setBackground(new Color(120, 205, 233)); 
	        btnConnexion.setForeground(Color.WHITE);
	        btnConnexion.setBounds(150, 170, 150, 30);
	        btnConnexion.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		String utilisateur = textFieldUtilisateur.getText();
	        		String motDePasse = new String(passwordField.getPassword());
	
	        		Authentification auth = new Authentification();
	        		String typeUtilisateur = auth.verifierUtilisateur(utilisateur, motDePasse);
	
	        if (typeUtilisateur != null) {
	            switch (typeUtilisateur) {
	                case "admin":
	                    frame.dispose(); 
	                    MenuAdmin menuAdmin = new MenuAdmin(utilisateur);
	                    menuAdmin.setVisible(true); 
	                    break;
	                case "surveillant":
	                    frame.dispose(); 
					Convocations convocations = null;
					try {
						convocations = new Convocations(utilisateur);
					} catch (SQLException e1) {
						e1.printStackTrace();
					}
	                    convocations.setVisible(true); 
	                    break;
	                case "chef":
	                    frame.dispose();
	                    MenuChefDepartement menuChefDepartement = new MenuChefDepartement(utilisateur);
	                    menuChefDepartement.setVisible(true); 
	                    break;
	                default:
	                    JOptionPane.showMessageDialog(frame, "Type d'utilisateur non reconnu.", "Erreur", JOptionPane.ERROR_MESSAGE);
	                    break;
	            }
	        } else {
	            JOptionPane.showMessageDialog(frame, "Nom d'utilisateur ou mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	});
	contentPane.add(btnConnexion);
    }
    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}
