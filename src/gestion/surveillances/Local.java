package gestion.surveillances;

public class Local {
	private String nom;
	private String type;
	
	public Local(){}
	
	/**
	 * @return the nom
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * @param nom the nom to set
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	public Local(String nom, String type) {
		this.nom = nom;
		this.type = type;
	}
}
