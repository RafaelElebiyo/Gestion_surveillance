package gestion.surveillances;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/pfm_java"; 
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; 
    
    private Connection connection;

    public void connexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            connection = DriverManager.getConnection(URL, USER, PASSWORD); 
        } catch (ClassNotFoundException e) {
            throw new SQLException("Pilote JDBC introuvable", e);
        } catch (SQLException e) {
            throw new SQLException("Erreur lors de la connexion à la base de données", e);
        }
    }

    public void deconnexion() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close(); 
        }
    }

    public Connection getConnexion() {
        return connection; 
    }
}