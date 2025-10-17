package gestion.surveillances;

public class Module {
	private int id;
	private String module;
	private String filiere;
	private int semestre;
	
	public Module() {}
	public Module(int id, String module, String filiere, int semestre) {
		this.id =id;
		this.module=module;
		this.filiere=filiere;
		this.semestre=semestre;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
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
	
}

