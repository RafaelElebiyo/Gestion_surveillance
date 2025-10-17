package gestion.surveillances;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Test {

    private ConnectionDB connectionDB;

    public Test() {
        connectionDB = new ConnectionDB();
    }

    public ArrayList<Filiere> getAllFilieres() throws SQLException {
        ArrayList<Filiere> filieres = new ArrayList<>();
        String query = "SELECT f.id, f.nom, f.abreviation, d.nom AS departement " +
                       "FROM filiere f " +
                       "JOIN departement d ON f.departement_id = d.id " +
                       "WHERE f.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nom = rs.getString("nom");
                    String abreviation = rs.getString("abreviation");
                    String departement = rs.getString("departement");

                    filieres.add(new Filiere(id, nom, abreviation, departement));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion();
        }

        return filieres;
    }

    public void ajouterModule(Module m) throws SQLException {
        String query = "INSERT INTO module (nom, semestre, filiere_id) VALUES (?, ?, (SELECT id FROM filiere WHERE abreviation = ?))";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, m.getModule());
                pstmt.setInt(2, m.getSemestre());
                pstmt.setString(3, m.getFiliere());

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void modifierModule(String mod, Module m) throws SQLException {
        String query = "UPDATE module SET nom = ?, filiere_id = (SELECT id FROM filiere WHERE abreviation = ?), semestre = ? WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, m.getModule());
                pstmt.setString(2, m.getFiliere());
                pstmt.setInt(3, m.getSemestre());
                pstmt.setString(4, mod);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void supprimerModule(String mod) throws SQLException {
        String query = "UPDATE module SET actif = false WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, mod);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public ArrayList<Module> getAllModules() throws SQLException {
        ArrayList<Module> modules = new ArrayList<>();
        String query = "SELECT m.id, m.nom AS module, f.abreviation AS filiere, m.semestre " +
                       "FROM module m " +
                       "JOIN filiere f ON m.filiere_id = f.id " +
                       "WHERE m.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String module = rs.getString("module");
                    String filiere = rs.getString("filiere");
                    int semestre = rs.getInt("semestre");

                    modules.add(new Module(id, module, filiere, semestre));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return modules;
    }

    public void ajouterFiliere(Filiere f) throws SQLException {
        String query = "INSERT INTO filiere (nom, abreviation, departement_id) VALUES (?, ?, (SELECT id FROM departement WHERE nom = ?))";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, f.getFiliere());
                pstmt.setString(2, f.getAbreviation());
                pstmt.setString(3, f.getDepartement());

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void modifierFiliere(String fil, Filiere f) throws SQLException {
        String query = "UPDATE filiere SET nom = ?, departement_id = (SELECT id FROM departement WHERE nom = ?), abreviation = ? WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, f.getFiliere());
                pstmt.setString(2, f.getDepartement());
                pstmt.setString(3, f.getAbreviation());
                pstmt.setString(4, fil);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void supprimerFiliere(String fil) throws SQLException {
        String query = "UPDATE filiere SET actif = false WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, fil);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public ArrayList<Departement> getAllDepartements() throws SQLException {
        ArrayList<Departement> departements = new ArrayList<>();
        String query = "SELECT d.nom, CONCAT(c.prenom, ' ', c.nom) AS chef " +
                       "FROM departement d " +
                       "JOIN chef_departement c ON d.id = c.departement_id " +
                       "WHERE d.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    String nom = rs.getString("nom");
                    String chef = rs.getString("chef");

                    departements.add(new Departement(nom, chef));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return departements;
    }

    public ArrayList<Departement> getAllDepartement() throws SQLException {
        ArrayList<Departement> departements = new ArrayList<>();
        String query = "SELECT nom FROM departement WHERE actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    String nom = rs.getString("nom");

                    departements.add(new Departement(nom));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return departements;
    }

    
    public void ajouterDepartement(Departement d) throws SQLException {
        String chef = d.getChef();
        String[] nom_complet = chef.split(" ", 2);
        String chef_prenom = nom_complet[0];
        String chef_nom = nom_complet.length > 1 ? nom_complet[1] : "";
        String departement = d.getDepartement();

        if (departement == null || departement.trim().isEmpty() || chef == null || chef.trim().isEmpty()) {
            System.err.println("Erreur: Le nom du département ou du chef est vide.");
            return;
        }

        Connection conn = null;
        try {
            connectionDB.connexion(); 
            conn = connectionDB.getConnexion();
            conn.setAutoCommit(false);

            String queryDepartement = "INSERT INTO departement (nom) VALUES (?)";
            try (PreparedStatement pstmtDepartement = conn.prepareStatement(queryDepartement, Statement.RETURN_GENERATED_KEYS)) {
                pstmtDepartement.setString(1, departement);
                pstmtDepartement.executeUpdate();

                ResultSet rs = pstmtDepartement.getGeneratedKeys();
                int departementId = rs.next() ? rs.getInt(1) : -1;

                if (departementId == -1) {
                    throw new SQLException("Erreur: Impossible d'ajouter le département.");
                }

                String queryCheckUser = "SELECT id FROM utilisateur WHERE nom_utilisateur = ?";
                try (PreparedStatement pstmtCheckUser = conn.prepareStatement(queryCheckUser)) {
                    pstmtCheckUser.setString(1, chef_nom);
                    ResultSet rsUser = pstmtCheckUser.executeQuery();

                    int userId = rsUser.next() ? rsUser.getInt("id") : -1;

                    if (userId == -1) {
                        String queryInsertUser = "INSERT INTO utilisateur (nom_utilisateur, mot_de_passe, type) VALUES (?, ?, ?)";
                        try (PreparedStatement pstmtInsertUser = conn.prepareStatement(queryInsertUser, Statement.RETURN_GENERATED_KEYS)) {
                            pstmtInsertUser.setString(1, chef_nom);
                            pstmtInsertUser.setString(2, "password");
                            pstmtInsertUser.setString(3, "chef");
                            pstmtInsertUser.executeUpdate();

                            ResultSet rsInsertUser = pstmtInsertUser.getGeneratedKeys();
                            userId = rsInsertUser.next() ? rsInsertUser.getInt(1) : -1;
                        }
                    }

                    if (userId == -1) {
                        throw new SQLException("Erreur: Impossible de créer ou de trouver l'utilisateur.");
                    }

                    String queryChef = "INSERT INTO chef_departement (id, nom, prenom, departement_id) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement pstmtChef = conn.prepareStatement(queryChef)) {
                        pstmtChef.setInt(1, userId);
                        pstmtChef.setString(2, chef_nom);
                        pstmtChef.setString(3, chef_prenom);
                        pstmtChef.setInt(4, departementId);
                        pstmtChef.executeUpdate();
                    }
                }
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    connectionDB.deconnexion(); 
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void modifierDepartement(String dep, Departement d) throws SQLException {
        String departement = d.getDepartement();
        String chef = d.getChef();
        String[] nom_complet = chef.split(" ", 2);
        String chef_prenom = nom_complet[0];
        String chef_nom = nom_complet.length > 1 ? nom_complet[1] : "";

        String query = "UPDATE departement SET nom = ? WHERE nom = ?";
        String query2 = "DELETE FROM utilisateur WHERE id = (SELECT id FROM chef_departement WHERE departement_id = (SELECT id FROM departement WHERE nom = ?))";
        String query3 = "DELETE FROM chef_departement WHERE departement_id = (SELECT id FROM departement WHERE nom = ?)";
        String query4 = "INSERT INTO utilisateur (nom_utilisateur, mot_de_passe, type) VALUES (?, ?, ?)";
        String query5 = "INSERT INTO chef_departement (id, nom, prenom, departement_id) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        try {
            connectionDB.connexion(); 
            conn = connectionDB.getConnexion();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 PreparedStatement pstmt2 = conn.prepareStatement(query2);
                 PreparedStatement pstmt3 = conn.prepareStatement(query3);
                 PreparedStatement pstmt4 = conn.prepareStatement(query4, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement pstmt5 = conn.prepareStatement(query5)) {

                pstmt.setString(1, departement);
                pstmt.setString(2, dep);
                pstmt.executeUpdate();

                if (chef != null && !chef.trim().isEmpty()) {
                    pstmt2.setString(1, dep);
                    pstmt2.executeUpdate();

                    pstmt3.setString(1, dep);
                    pstmt3.executeUpdate();
                }

                if (chef != null && !chef.trim().isEmpty()) {
                    pstmt4.setString(1, chef_nom);
                    pstmt4.setString(2, "password");
                    pstmt4.setString(3, "chef");
                    pstmt4.executeUpdate();

                    ResultSet generatedKeys = pstmt4.getGeneratedKeys();
                    int chef_id = generatedKeys.next() ? generatedKeys.getInt(1) : -1;

                    if (chef_id == -1) {
                        throw new SQLException("Erreur lors de la création de l'utilisateur.");
                    }

                    pstmt5.setInt(1, chef_id);
                    pstmt5.setString(2, chef_nom);
                    pstmt5.setString(3, chef_prenom);
                    pstmt5.setInt(4, d.getId());
                    pstmt5.executeUpdate();
                }
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    connectionDB.deconnexion(); 
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void supprimerDepartement(String dep) throws SQLException {
        String query = "UPDATE departement SET actif = false WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, dep);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public ArrayList<Surveillant> getAllSurveillantsByDepartament(String nom_dep) throws SQLException {
        ArrayList<Surveillant> surveillants = new ArrayList<>();
        String query = "SELECT s.nom, s.prenom, s.type, d.nom AS departement " +
                       "FROM surveillant s " +
                       "JOIN departement d ON s.departement_id = d.id " +
                       "WHERE s.actif = TRUE AND s.departement_id = (SELECT id FROM departement WHERE nom = ?)";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, nom_dep);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String nom = rs.getString("nom");
                        String prenom = rs.getString("prenom");
                        String type = rs.getString("type");
                        String departement = rs.getString("departement");

                        surveillants.add(new Surveillant(nom, prenom, type, departement));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return surveillants;
    }

    public ArrayList<Surveillant> getAllSurveillants() throws SQLException {
        ArrayList<Surveillant> surveillants = new ArrayList<>();
        String query = "SELECT s.nom, s.prenom, s.type, d.nom AS departement " +
                       "FROM surveillant s " +
                       "JOIN departement d ON s.departement_id = d.id " +
                       "WHERE s.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    String nom = rs.getString("nom");
                    String prenom = rs.getString("prenom");
                    String type = rs.getString("type");
                    String departement = rs.getString("departement");

                    surveillants.add(new Surveillant(nom, prenom, type, departement));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return surveillants;
    }

    public int ajouterSurveillantUtilisateur(Surveillant s) throws SQLException {
        String query = "INSERT INTO `utilisateur`(`nom_utilisateur`, `mot_de_passe`, `type`) VALUES (?, ?, ?)";
        int generatedId = -1;

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setString(1, s.getPrenom() + "_" + s.getNom());
                pstmt.setString(2, s.getPrenom() + s.getNom() + s.getDepartement());
                pstmt.setString(3, "surveillant");

                pstmt.executeUpdate();

                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return generatedId;
    }

    public void ajouterSurveillant(Surveillant s) throws SQLException {
        String query = "INSERT INTO `surveillant`(`id`, `nom`, `prenom`, `type`, `departement_id`) VALUES (?, ?, ?, ?, (SELECT id FROM departement WHERE nom = ?))";
        int userId = ajouterSurveillantUtilisateur(s);

        if (userId == -1) {
            System.err.println("Erreur: Impossible d'ajouter l'utilisateur.");
            return;
        }

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setInt(1, userId);
                pstmt.setString(2, s.getNom());
                pstmt.setString(3, s.getPrenom());
                pstmt.setString(4, s.getType());
                pstmt.setString(5, s.getDepartement());

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void modifierSurveillant(String surv, Surveillant s) throws SQLException {
        String query = "UPDATE `surveillant` SET `nom`= ?, `prenom`= ?, `type`= ?, `departement_id` = (SELECT id FROM departement WHERE nom = ?) WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, s.getNom());
                pstmt.setString(2, s.getPrenom());
                pstmt.setString(3, s.getType());
                pstmt.setString(4, s.getDepartement());
                pstmt.setString(5, surv);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void supprimerSurveillant(String surv) throws SQLException {
        String query = "UPDATE surveillant SET actif = false WHERE nom = ?";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, surv);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public ArrayList<Local> getAllLocals() throws SQLException {
        ArrayList<Local> locaux = new ArrayList<>();
        String query = "SELECT nom, type FROM local";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    String nom = rs.getString("nom");
                    String type = rs.getString("type");

                    locaux.add(new Local(nom, type));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return locaux;
    }

    public void ajouterLocal(Local loc) throws SQLException {
        String query = "INSERT INTO local(nom, type) VALUES (?, ?)";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, loc.getNom());
                pstmt.setString(2, loc.getType());

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void modifierLocal(String loc, Local l) throws SQLException {
        String query = "UPDATE local SET nom = ?, type = ? WHERE id = (SELECT id FROM local WHERE nom = ?)";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, l.getNom());
                pstmt.setString(2, l.getType());
                pstmt.setString(3, loc);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public void supprimerLocal(String loc) throws SQLException {
        String query = "UPDATE local SET actif = false WHERE id = (SELECT id FROM local WHERE nom = ?)";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, loc);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }
    }

    public ArrayList<Examen> getAllExamens() throws SQLException {
        ArrayList<Examen> examens = new ArrayList<>();
        String query = "SELECT e.id, m.semestre, m.nom AS module, f.abreviation AS filiere, e.date, e.heure_debut, e.heure_fin, e.session, l.type, l.nom " +
                       "FROM examen e " +
                       "JOIN module m ON e.module_id = m.id " +
                       "JOIN filiere f ON m.filiere_id = f.id " +
                       "JOIN examens_locaux el ON e.id = el.examen_id " +
                       "JOIN local l ON el.local_id = l.id " +
                       "WHERE e.actif = TRUE " +
                       "ORDER BY e.id";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                int currentExamId = -1;
                Examen currentExamen = null;
                ArrayList<String> currentLocales = new ArrayList<>();

                while (rs.next()) {
                    int examId = rs.getInt("id");

                    if (examId != currentExamId) {
                        if (currentExamen != null) {
                            currentExamen.setLocales(currentLocales.toArray(new String[0]));
                            examens.add(currentExamen);
                        }

                        currentExamId = examId;
                        currentLocales = new ArrayList<>();

                        String module = rs.getString("module");
                        int semestre = rs.getInt("semestre");
                        String filiere = rs.getString("filiere");
                        String date = rs.getString("date");
                        String heureDebut = rs.getString("heure_debut");
                        String heureFin = rs.getString("heure_fin");
                        String session = rs.getString("session");

                        currentExamen = new Examen(module, semestre, filiere, date, heureDebut, heureFin, session, new String[0]);
                    }

                    String type = rs.getString("type");
                    String nom = rs.getString("nom");
                    currentLocales.add(type + " " + nom);
                }

                if (currentExamen != null) {
                    currentExamen.setLocales(currentLocales.toArray(new String[0]));
                    examens.add(currentExamen);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return examens;
    }

    public ArrayList<Examen> getAllExamensByDepartement(String nom, String prenom) throws SQLException {
    ArrayList<Examen> examens = new ArrayList<>();
    String query = "SELECT e.id, m.semestre, m.nom AS module, f.abreviation AS filiere, e.date, e.heure_debut, e.heure_fin, e.session, l.type, l.nom " +
                   "FROM examen e " +
                   "JOIN module m ON e.module_id = m.id " +
                   "JOIN filiere f ON m.filiere_id = f.id " +
                   "JOIN departement d ON f.departement_id = d.id " +
                   "JOIN chef_departement cd ON d.id = cd.departement_id " +
                   "JOIN examens_locaux el ON e.id = el.examen_id " +
                   "JOIN local l ON el.local_id = l.id " +
                   "WHERE e.actif = TRUE " +
                   "AND cd.nom = ? AND cd.prenom = ? " +
                   "ORDER BY e.id";

    try {
        connectionDB.connexion(); 
        Connection conn = connectionDB.getConnexion();
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            try (ResultSet rs = pstmt.executeQuery()) {

                int currentExamId = -1;
                Examen currentExamen = null;
                ArrayList<String> currentLocales = new ArrayList<>();

                while (rs.next()) {
                    int examId = rs.getInt("id");

                    if (examId != currentExamId) {
                        if (currentExamen != null) {
                            currentExamen.setLocales(currentLocales.toArray(new String[0]));
                            examens.add(currentExamen);
                        }

                        currentExamId = examId;
                        currentLocales = new ArrayList<>();

                        String module = rs.getString("module");
                        int semestre = rs.getInt("semestre");
                        String filiere = rs.getString("filiere");
                        String date = rs.getString("date");
                        String heureDebut = rs.getString("heure_debut");
                        String heureFin = rs.getString("heure_fin");
                        String session = rs.getString("session");

                        currentExamen = new Examen(module, semestre, filiere, date, heureDebut, heureFin, session, new String[0]);
                    }

                    String type = rs.getString("type");
                    String nomLocal = rs.getString("nom");
                    currentLocales.add(type + " " + nomLocal);
                }

                if (currentExamen != null) {
                    currentExamen.setLocales(currentLocales.toArray(new String[0]));
                    examens.add(currentExamen);
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        connectionDB.deconnexion(); 
    }

    return examens;
}
    
    public void ajouterExamen(Examen ex) throws SQLException {
    String query = "INSERT INTO examen(module_id, date, heure_debut, heure_fin, session) " +
                   "VALUES ((SELECT id FROM module WHERE nom = ? LIMIT 1), ?, ?, ?, ?)";
    String query2 = "INSERT INTO examens_locaux(examen_id, local_id) " +
                    "VALUES (?, (SELECT id FROM local WHERE nom = ? AND type = ? LIMIT 1))";

    Connection conn = null;
    try {
        connectionDB.connexion(); 
        conn = connectionDB.getConnexion();
        conn.setAutoCommit(false);

        try (PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, ex.getModule());
            pstmt.setString(2, ex.getDate());
            pstmt.setString(3, ex.getHeureDebut());
            pstmt.setString(4, ex.getHeureFin());
            pstmt.setString(5, ex.getSession());
            pstmt.executeUpdate();

            ResultSet generatedKeys = pstmt.getGeneratedKeys();
            int examenId = generatedKeys.next() ? generatedKeys.getInt(1) : -1;

            if (examenId == -1) {
                throw new SQLException("Failed to retrieve examen_id.");
            }

            for (String local_comp : ex.getLocales()) {
                String[] parts = local_comp.split(" ", 2);
                if (parts.length < 2) {
                    throw new SQLException("Formato de local incorrecto: " + local_comp);
                }
                String type = parts[0];
                String local = parts[1];

                try (PreparedStatement pstmt2 = conn.prepareStatement(query2)) {
                    pstmt2.setInt(1, examenId);
                    pstmt2.setString(2, local);
                    pstmt2.setString(3, type);
                    pstmt2.executeUpdate();
                }
            }
        }

        conn.commit();
    } catch (SQLException e) {
        e.printStackTrace();
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException exc) {
                exc.printStackTrace();
            }
        }
    } finally {
        try {
            if (conn != null) {
                conn.setAutoCommit(true);
                connectionDB.deconnexion(); 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
    public void modifierExamen(String exam, Examen ex) throws SQLException {
        String queryUpdateExamen = "UPDATE examen SET module_id = (SELECT id FROM module WHERE nom = ?), date = ?, heure_debut = ?, heure_fin = ?, session = ? WHERE module_id = (SELECT id FROM module WHERE nom = ?)";
        String queryDeleteLocales = "DELETE FROM examens_locaux WHERE examen_id = (SELECT id FROM examen WHERE module_id = (SELECT id FROM module WHERE nom = ?))";
        String queryInsertLocales = "INSERT INTO examens_locaux(examen_id, local_id) VALUES ((SELECT id FROM examen WHERE module_id = (SELECT id FROM module WHERE nom = ?)), (SELECT id FROM local WHERE nom = ? AND type = ?))";

        Connection conn = null;
        try {
            connectionDB.connexion(); 
            conn = connectionDB.getConnexion();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmtUpdateExamen = conn.prepareStatement(queryUpdateExamen);
                 PreparedStatement pstmtDeleteLocales = conn.prepareStatement(queryDeleteLocales)) {

                pstmtUpdateExamen.setString(1, ex.getModule());
                pstmtUpdateExamen.setString(2, ex.getDate());
                pstmtUpdateExamen.setString(3, ex.getHeureDebut());
                pstmtUpdateExamen.setString(4, ex.getHeureFin());
                pstmtUpdateExamen.setString(5, ex.getSession());
                pstmtUpdateExamen.setString(6, exam);
                pstmtUpdateExamen.executeUpdate();

                pstmtDeleteLocales.setString(1, exam);
                pstmtDeleteLocales.executeUpdate();
            }

            for (String local_comp : ex.getLocales()) {
                String[] parts = local_comp.split(" ", 2);
                if (parts.length < 2) {
                    throw new SQLException("Formato de local incorrecto: " + local_comp);
                }
                String type = parts[0];
                String local = parts[1];

                try (PreparedStatement pstmtInsertLocales = conn.prepareStatement(queryInsertLocales)) {
                    pstmtInsertLocales.setString(1, ex.getModule());
                    pstmtInsertLocales.setString(2, local);
                    pstmtInsertLocales.setString(3, type);
                    pstmtInsertLocales.executeUpdate();
                }
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException exc) {
                    exc.printStackTrace();
                }
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    connectionDB.deconnexion(); 
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void supprimerExamen(String exam) throws SQLException {
        String queryUpdateExamen = "DELETE FROM examen WHERE module_id = (SELECT id FROM module WHERE nom = ?)";
        String queryUpdateLocales = "DELETE FROM examens_locaux WHERE examen_id = (SELECT id FROM examen WHERE module_id = (SELECT id FROM module WHERE nom = ?))";

        Connection conn = null;
        try {
            connectionDB.connexion(); 
            conn = connectionDB.getConnexion();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmtUpdateExamen = conn.prepareStatement(queryUpdateExamen);
                 PreparedStatement pstmtUpdateLocales = conn.prepareStatement(queryUpdateLocales)) {

                pstmtUpdateExamen.setString(1, exam);
                pstmtUpdateExamen.executeUpdate();

                pstmtUpdateLocales.setString(1, exam);
                pstmtUpdateLocales.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    connectionDB.deconnexion(); 
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public ArrayList<Surveillance> getAllSurveillancesBySurveillant(String nomSurv, String prenomSurv) throws SQLException {
        ArrayList<Surveillance> surveillances = new ArrayList<>();
        String query = "SELECT s.id, e.date, e.heure_debut, e.heure_fin, m.nom AS module, m.semestre, l.nom AS local_nom, l.type AS local_type, f.abreviation AS filiere_nom, e.session " +
                       "FROM surveillances s " +
                       "JOIN examen e ON s.examen_id = e.id " +
                       "JOIN module m ON e.module_id = m.id " +
                       "JOIN local l ON s.local_id = l.id " +
                       "JOIN surveillant sv ON s.surveillant_id = sv.id " +
                       "JOIN filiere f ON m.filiere_id = f.id " +
                       "WHERE sv.nom = ? AND sv.prenom = ? AND s.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, nomSurv);
                pstmt.setString(2, prenomSurv);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String date = rs.getString("date");
                        String heureDebut = rs.getString("heure_debut");
                        String heureFin = rs.getString("heure_fin");
                        String session = rs.getString("session");
                        String module = rs.getString("module");
                        String local_nom = rs.getString("local_nom");
                        String type = rs.getString("local_type");
                        String local = type + " " + local_nom;
                        String filiere = rs.getString("filiere_nom");
                        String semestre = rs.getString("semestre");
                        String filiereSem = filiere + "_S" + semestre;
                        String duration = heureDebut + " - " + heureFin;
                        String surveillant = prenomSurv + " " + nomSurv;

                        surveillances.add(new Surveillance(surveillant, filiereSem, date, duration, module, local, session));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return surveillances;
    }

    public int getAllSurveillancesByModule(String moduleName) throws SQLException {
        int totalSurveillants = 0;
        String query = "SELECT COUNT(s.id) AS total_surveillances " +
                       "FROM surveillances s " +
                       "JOIN examen e ON s.examen_id = e.id " +
                       "JOIN module m ON e.module_id = m.id " +
                       "WHERE m.nom = ? AND s.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, moduleName);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        totalSurveillants = rs.getInt("total_surveillances");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return totalSurveillants;
    }
    
    public int getAllSurveillancesByModuleLocal(String moduleName, String local) throws SQLException {
        int totalSurveillants = 0;
        String query = "SELECT COUNT(s.id) AS total_surveillances " +
                       "FROM surveillances s " +
                       "JOIN examen e ON s.examen_id = e.id " +
                       "JOIN module m ON e.module_id = m.id " +
                       "JOIN local l ON s.local_id = l.id " + 
                       "WHERE m.nom = ? AND l.nom = ? AND s.actif = TRUE"; 

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, moduleName); 
                pstmt.setString(2, local);      
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        totalSurveillants = rs.getInt("total_surveillances");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return totalSurveillants;
    }
    public String getAllSurveillantsByModuleLocal(String moduleName, String local) throws SQLException {
        StringBuilder surveillantsList = new StringBuilder();
        String query = "SELECT DISTINCT CONCAT(sv.nom, ' ', sv.prenom) AS surveillant_name " +
                       "FROM surveillances s " +
                       "JOIN examen e ON s.examen_id = e.id " +
                       "JOIN module m ON e.module_id = m.id " +
                       "JOIN local l ON s.local_id = l.id " +
                       "JOIN surveillant sv ON s.surveillant_id = sv.id " +
                       "WHERE m.nom = ? AND l.nom = ? AND s.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, moduleName); 
                pstmt.setString(2, local);      
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        if (surveillantsList.length() > 0) {
                            surveillantsList.append(", "); 
                        }
                        surveillantsList.append(rs.getString("surveillant_name"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return surveillantsList.toString();
    }
    
    public ArrayList<String> getAllLocauxByModule(String moduleName) throws SQLException {
        ArrayList<String> locaux = new ArrayList<>();
        String query = "SELECT l.nom, l.type " +
                       "FROM local l " +
                       "JOIN examens_locaux el ON l.id = el.local_id " +
                       "JOIN examen e ON el.examen_id = e.id " +
                       "JOIN module m ON e.module_id = m.id " +
                       "WHERE m.nom = ? AND l.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, moduleName);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String nom = rs.getString("nom");
                        String type = rs.getString("type");
                        locaux.add(type + " " +nom); 
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return locaux;
    }
    
    public ArrayList<String> getMembresDepartement(String nomChef, String prenomChef) throws SQLException {
        ArrayList<String> membres = new ArrayList<>();
        String query = "SELECT s.nom, s.prenom " +
                       "FROM surveillant s " +
                       "JOIN departement d ON s.departement_id = d.id " +
                       "JOIN chef_departement cd ON d.id = cd.departement_id " +
                       "WHERE cd.nom = ? AND cd.prenom = ? AND s.actif = TRUE";

        try {
            connectionDB.connexion(); 
            Connection conn = connectionDB.getConnexion();
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, nomChef);
                pstmt.setString(2, prenomChef);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String nom = rs.getString("nom");
                        String prenom = rs.getString("prenom");
                        membres.add(nom + " " + prenom); 
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connectionDB.deconnexion(); 
        }

        return membres;
    }
    
    public void modifierOuAffecterSurveillance(String local, String[] surveillants, String module, String date, String heureDebut, String heureFin, String session) throws SQLException {
    Connection conn = null;
    PreparedStatement pstmtExamen = null;
    PreparedStatement pstmtLocal = null;
    PreparedStatement pstmtCheck = null;
    PreparedStatement pstmtDelete = null;
    PreparedStatement pstmtInsert = null;
    ResultSet rsExamen = null;
    ResultSet rsLocal = null;
    ResultSet rsCheck = null;

    try {
        connectionDB.connexion(); 
        conn = connectionDB.getConnexion();
        conn.setAutoCommit(false); 


        if (local == null || local.trim().isEmpty()) {
            throw new SQLException("Local name is null or empty.");
        }

        String queryExamen = "SELECT id FROM examen WHERE module_id = (SELECT id FROM module WHERE nom = ?) AND date = ? AND heure_debut = ? AND heure_fin = ? AND session = ?";
        pstmtExamen = conn.prepareStatement(queryExamen);
        pstmtExamen.setString(1, module);
        pstmtExamen.setString(2, date);
        pstmtExamen.setString(3, heureDebut);
        pstmtExamen.setString(4, heureFin);
        pstmtExamen.setString(5, session);
        rsExamen = pstmtExamen.executeQuery();

        int examenId = -1;
        if (rsExamen.next()) {
            examenId = rsExamen.getInt("id");
        } else {
            throw new SQLException("Examen non trouve.");
        }

        String queryLocal = "SELECT id FROM local WHERE nom = ?";
        pstmtLocal = conn.prepareStatement(queryLocal);
        pstmtLocal.setString(1, local);
        rsLocal = pstmtLocal.executeQuery();

        int localId = -1;
        if (rsLocal.next()) {
            localId = rsLocal.getInt("id");
        } else {
            throw new SQLException("Local non trouve.");
        }

        String queryCheck = "SELECT COUNT(*) AS count FROM surveillances WHERE examen_id = ? AND local_id = ?";
        pstmtCheck = conn.prepareStatement(queryCheck);
        pstmtCheck.setInt(1, examenId);
        pstmtCheck.setInt(2, localId);
        rsCheck = pstmtCheck.executeQuery();

        boolean existeSurveillance = false;
        if (rsCheck.next()) {
            existeSurveillance = rsCheck.getInt("count") > 0;
        }

        if (existeSurveillance) {
            String queryDelete = "DELETE FROM surveillances WHERE examen_id = ? AND local_id = ?";
            pstmtDelete = conn.prepareStatement(queryDelete);
            pstmtDelete.setInt(1, examenId);
            pstmtDelete.setInt(2, localId);
            pstmtDelete.executeUpdate();
        }

        String queryInsert = "INSERT INTO surveillances (examen_id, local_id, surveillant_id, actif) VALUES (?, ?, (SELECT id FROM surveillant WHERE CONCAT(nom, ' ', prenom) = ?), TRUE)";
        pstmtInsert = conn.prepareStatement(queryInsert);

        for (String surveillant : surveillants) {
            if (surveillant != null && !surveillant.trim().isEmpty()) {
                pstmtInsert.setInt(1, examenId);
                pstmtInsert.setInt(2, localId);
                pstmtInsert.setString(3, surveillant);
                pstmtInsert.executeUpdate();
            }
        }

        conn.commit(); 
    } catch (SQLException e) {
        if (conn != null) {
            try {
                conn.rollback(); 
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        e.printStackTrace();
        throw e;
    } finally {
        if (rsExamen != null) rsExamen.close();
        if (rsLocal != null) rsLocal.close();
        if (rsCheck != null) rsCheck.close();
        if (pstmtExamen != null) pstmtExamen.close();
        if (pstmtLocal != null) pstmtLocal.close();
        if (pstmtCheck != null) pstmtCheck.close();
        if (pstmtDelete != null) pstmtDelete.close();
        if (pstmtInsert != null) pstmtInsert.close();
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                connectionDB.deconnexion(); 
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}}