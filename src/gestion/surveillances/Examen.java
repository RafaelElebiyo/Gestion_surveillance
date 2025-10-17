package gestion.surveillances;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;

public class Examen {
    private String[] locales;
    private String module;
    private String date;
    private String filiere;
    private String session;
    private String heureDebut;
    private String heureFin;
    private int semestre;

    public Examen() {}

    public Examen(String module, int semestre, String filiere, String date, String heureDebut, String heureFin, String session, String[] locales) {
        this.date = date;
        this.module = module;
        this.filiere = filiere;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.locales = locales;
        this.semestre = semestre;
        this.session = session;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public String getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(String heureDebut) {
        this.heureDebut = heureDebut;
    }

    public String getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(String heureFin) {
        this.heureFin = heureFin;
    }

    public String[] getLocales() {
        return locales;
    }

    public void setLocales(String[] locales) {
        this.locales = locales;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        // Asegurar que la fecha esté en formato yyyy-MM-dd
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.FRENCH);
        try {
            Date parsedDate = dateFormat.parse(date);
            this.date = dateFormat.format(parsedDate); // Reformat to yyyy-MM-dd
        } catch (ParseException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd.");
        }
    }
}