package logica;

import java.util.ArrayList;

import logica.EstadisticasAsignatura;

public class Grupo {

	private String id;
	private int anio;
	private ArrayList<Estudiante> estudiantes;

	//contador estático
	private static int contador = 0;

	public Grupo(int anio){

		this.id = String.format("IF-%d", ++contador);
		estudiantes = new ArrayList<Estudiante>();
		setAnio(anio);
	}

	public String getId(){
		return id;
	}


	public void agregarEstudiante(Estudiante e){
		estudiantes.add(e);
	}
	public Estudiante getEstudiante(int posicion){
		return estudiantes.get(posicion).clone();
	}
	public Estudiante getEstudianteReal(int posicion){
		return estudiantes.get(posicion);
	}
	public int getAnio(){
		return anio;
	}

	public void setAnio(int anio){

		if(anio < 1 || anio > 6)
			throw new IllegalArgumentException("Error.El año debe estar entre 1 y 6");

		this.anio = anio;
	}

	public int getCantEstudiantes(){
		return estudiantes.size();
	}

	public ArrayList<Evaluacion> getEvaluacionesEstudiante(int estudiante) {
		return estudiantes.get(estudiante).getEvaluaciones();
	}

	public String getNombreEstudiante(int estudiante) {
		return estudiantes.get(estudiante).getNombre();
	}

	public void agregarEvaluacion1raConvo(int estudiante, int nota, String asignatura) {
		estudiantes.get(estudiante).agregarEvaluacion1raConvo(asignatura, nota);
	}

	public void agregarEvaluacion2daConvo(int estudiante, int nota1, int nota2, String asignatura) {
		estudiantes.get(estudiante).agregarEvaluacion2daConvo(asignatura, nota1, nota2);
	}

	public void agregarEvaluacionAbonada(int estudiante, String asignatura) {
		estudiantes.get(estudiante).agregarEvaluacionAbonada(asignatura);
	}

	public Estudiante eliminarEstudiante(int estudiante) {
		return estudiantes.remove(estudiante);
	}
	
	public int getPosEstudiante(String id){
		int pos = -1;
		
		for(int i = 0; i < estudiantes.size() && pos == -1; i++)
			if(estudiantes.get(i).carnetEs(id))
				pos = i;
		
		return pos;
	}

	public ArrayList<Estudiante> getEstudiantes() {
		ArrayList<Estudiante> est = new ArrayList<>();
		
		for(Estudiante e : estudiantes)
			est.add(e.clone());
				
		return est;
	}
	
	public void quitarArrastreEstudiantes(String asignatura) {
		
	    for (Estudiante e : estudiantes) {          
	        if (asignatura.equalsIgnoreCase(e.getArrastre1()))
	            e.setArrastre1("");
	        if (asignatura.equalsIgnoreCase(e.getArrastre2()))
	            e.setArrastre2("");
	    }
	}
	
	public boolean existeId(String id){

		boolean encontrado = false;
		int i;
		for(i = 0; i < estudiantes.size() && !encontrado; i++){
			if(estudiantes.get(i).carnetEs(id))
				encontrado = true;
		}
		return encontrado;
	}

	public void eliminarEvaluacion(int estudiante, int evaluacion) {
		estudiantes.get(estudiante).eliminarEvalucion(evaluacion);
	}

	public void eliminarEvaluacionesAsignatura(String asignatura) {
		for(Estudiante estudiante : estudiantes)
			estudiante.eliminarEvalucion(asignatura);
	}
	
	public void estadisticasAsignatura(EstadisticasAsignatura e, String asignatura){
		
		for(Estudiante est : estudiantes){
			if(est.asignaturaEvaluada(asignatura)){
				e.sumarCursaron(1);
				if(!est.asignaturaAprobada(asignatura))
					e.sumarDesaprobados(1);
			}
		}
	}

	public void cambiarEvaluacionesAsignatura(String nombreV, String nombre) {
		for(Estudiante estudiante : estudiantes)
			estudiante.cambiarEvalucion(nombreV,nombre);
		
	}

	public void modificarEstudiante(int posicion, String idTexto, String nombreTexto, String direccion, String centro, String organismo, String arrastre1, String arrastre2) {

	    Estudiante e = estudiantes.get(posicion);

	    e.setNombre(nombreTexto);
	    e.setCarnetId(idTexto);
	    e.setDireccion(direccion);
	    e.setCentroLaboral(centro);
	    e.setOrganismo(organismo);
	    e.setArrastre1(arrastre1);
	    e.setArrastre2(arrastre2);
	}
		
	

}
