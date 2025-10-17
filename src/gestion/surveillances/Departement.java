package gestion.surveillances;

public class Departement {
	private int id;
	private String departement;
	private String chef;
	public Departement() {}
	public Departement(String departement, String chef) {
		this.chef =chef;
		this.departement = departement;
	}
	public Departement(String departement) {
		this.departement = departement;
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
	 * @return the chef
	 */
	public String getChef() {
		return chef;
	}
	/**
	 * @param chef the chef to set
	 */
	public void setChef(String chef) {
		this.chef = chef;
	}
}
