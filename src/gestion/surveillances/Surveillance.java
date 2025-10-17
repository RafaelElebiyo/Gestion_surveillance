package gestion.surveillances;

public class Surveillance {
	private String surveillant;
	private String date;
	private String duration;
	private String module;
	private String local;
	private String [] locaux;
	/**
	 * @return the locaux
	 */
	public String[] getLocaux() {
		return locaux;
	}

	/**
	 * @param locaux the locaux to set
	 */
	public void setLocaux(String[] locaux) {
		this.locaux = locaux;
	}
	private String filiere;
	private String session;
	private int total;


	public Surveillance(String surveillant,String filiere,String date,String duration,String module,String local,String session) {
		this.date = date;
		this.duration =duration;
		this.module = module;
		this.local = local;
		this.filiere = filiere;
		this.surveillant = surveillant;
		this.session = session;
	}
	
	public Surveillance(String filiere,String date,String duration,String module,String[] locaux,String session, int total) {
		this.date = date;
		this.duration =duration;
		this.module = module;
		this.locaux = locaux;
		this.filiere = filiere;
		this.session = session;
		this.total = total;
	}
	
	/**
	 * @return the duration
	 */
	public String getDuration() {
		return duration;
	}


	/**
	 * @param duration the duration to set
	 */
	public void setDuration(String duration) {
		this.duration = duration;
	}


	/**
	 * @return the session
	 */
	public String getSession() {
		return session;
	}


	/**
	 * @param session the session to set
	 */
	public void setSession(String session) {
		this.session = session;
	}


	/**
	 * @return the total
	 */
	public int getTotal() {
		return total;
	}


	/**
	 * @param total the total to set
	 */
	public void setTotal(int total) {
		this.total = total;
	}


	/**
	 * @return the filiere
	 */
	public String getFiliere() {
		return filiere;
	}


	/**
	 * @param filiere the filiere to set
	 */
	public void setFiliere(String filiere) {
		this.filiere = filiere;
	}

	
	/**
	 * @return the surveillant
	 */
	public String getSurveillant() {
		return surveillant;
	}
	/**
	 * @param surveillant the surveillant to set
	 */
	public void setSurveillant(String surveillant) {
		this.surveillant = surveillant;
	}
	
	public String getDate() {
		return date;
	}
	/**
	 * @param date the date to set
	 */
	public void setDate(String date) {
		this.date = date;
	}
	/**
	 * @return the module
	 */
	public String getModule() {
		return module;
	}
	/**
	 * @param module the module to set
	 */
	public void setModule(String module) {
		this.module = module;
	}
	/**
	 * @return the local
	 */
	public String getLocal() {
		return local;
	}
	/**
	 * @param local the local to set
	 */
	public void setLocal(String local) {
		this.local = local;
	}
	
	

}
