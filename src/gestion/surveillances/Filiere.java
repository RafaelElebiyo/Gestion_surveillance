package gestion.surveillances;

public class Filiere {
	private int  id;
	private String filiere;
	private String departement;
	private String abreviation;
	
	public Filiere() {}
	public Filiere(int id, String filiere, String abreviation, String departement) {
		this.id = id;
		this.abreviation = abreviation;
		this.departement = departement;
		this.filiere = filiere;
	}
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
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
	 * @return the departement
	 */
	public String getDepartement() {
		return departement;
	}
	/**
	 * @param departement the departement to set
	 */
	public void setDepartement(String departement) {
		this.departement = departement;
	}
	/**
	 * @return the abreviation
	 */
	public String getAbreviation() {
		return abreviation;
	}
	/**
	 * @param abreviation the abreviation to set
	 */
	public void setAbreviation(String abreviation) {
		this.abreviation = abreviation;
	}
	

}
