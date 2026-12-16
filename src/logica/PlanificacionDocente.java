package logica;

public class PlanificacionDocente {

	private Profesor profesor;
	private Asignatura asignatura;
	private Grupo grupo;


	public PlanificacionDocente(Profesor profesor, Asignatura asignatura, Grupo grupo){

		setProfesor(profesor);
		setAsignatura(asignatura);
		setGrupo(grupo);
	}

	public Profesor getProfesor(){
		return this.profesor;
	}

	public void setProfesor(Profesor profesor){
		if (profesor == null)
			throw new IllegalArgumentException("El profesor no puede ser nulo.");

		this.profesor = profesor;
	}

	public Asignatura getAsignatura(){
		return this.asignatura;
	}

	public void setAsignatura(Asignatura asignatura){
		if (asignatura == null)
			throw new IllegalArgumentException("La asignatura no puede ser nula.");

		this.asignatura = asignatura;
	}

	public Grupo getGrupo(){
		if (grupo == null)
			throw new IllegalArgumentException("El grupo no puede ser nulo.");		

		return this.grupo;
	}

	public void setGrupo(Grupo grupo){

		this.grupo = grupo;
	}

	public void cambiarPlanificacionAsignatura(String nombre){
		asignatura.setNombre(nombre);
	}

	public PlanificacionDocente clone(){
		return new PlanificacionDocente(profesor, asignatura, grupo);
	}

}
