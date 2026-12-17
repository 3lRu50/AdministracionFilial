package logica;

import static logica.Anio.validacionSemestreEnRango;

import java.util.ArrayList;
import java.util.Collections;

public class PlanEstudio {

	private String nombre;
	private ArrayList<Asignatura> asignaturas;

	private static final PlanEstudio instancia = new PlanEstudio();

	private PlanEstudio() {
		asignaturas = new ArrayList<>();
		this.nombre = "Plan de Estudio FCT";
	}

	public static PlanEstudio getInstancia() {
		return instancia;
	}

	public void agregarAsignatura(String nombre, int anio, int semestre, int horas){

		Asignatura nueva = new Asignatura(nombre, anio, semestre, horas);
		if (asignaturas.contains(nueva))
			throw new IllegalArgumentException("Error. La asignatura ya existe en el plan: " + nombre);
		asignaturas.add(nueva);
	}
	
	public ArrayList<Asignatura> getAsignaturas(){
		ordenarAsignaturas();
		ArrayList<Asignatura> asignaturas = new ArrayList<>();

		for(Asignatura a : this.asignaturas)
			asignaturas.add(a.clone());

		return asignaturas;
	}


	public String getNombre(){

		return nombre;

	}

	public boolean existeAsignatura(String nombre){

		return buscarAsignatura(nombre) != null;
	}

	public int getSemestre(String a1){

		int num = 0;

		Asignatura a = buscarAsignatura(a1);
		if(a != null)
			num = a.getSemestre();

		return num;
	}

	public Asignatura buscarAsignatura(String nombre){
		Asignatura a = null;
		int i;
		if(nombre != null){
			for(i = 0; i < asignaturas.size() && a == null; i++){
				if(nombre.equalsIgnoreCase(asignaturas.get(i).getNombre()))
					a = asignaturas.get(i);
			}
		}
		return a;
	}

	public Asignatura obtenerAsignatura(int asignatura) {
		if(asignatura < 0 || asignatura >= asignaturas.size())
			throw new IllegalArgumentException("ERROR: el índice de la asignatura debe estar entre 0 y "+ (asignaturas.size()-1));

		return asignaturas.get(asignatura);
	}

	public ArrayList<String> getAsignaturasAnio(int anio, int semestre){
		validacionSemestreEnRango(semestre);
		ordenarAsignaturas();

		ArrayList<String> nombres = new  ArrayList<String>();

		for(Asignatura a : asignaturas)
			if(a.getAnio() == anio && a.getSemestre() == semestre)
				nombres.add( a.getNombre() );

		return nombres;
	}

	public Asignatura eliminarAsignatura(int asignatura) {
		if(asignatura >= asignaturas.size() || asignatura < 0)
			throw new IllegalArgumentException("ERROR: las asignaturas deben estar entre 0 y "+ (asignaturas.size()-1));

		return asignaturas.remove(asignatura);
	}


	public boolean hayAsignaturas() {
		return asignaturas.size() > 0;
	}

	public void modificarAsignatura(Asignatura asignaturaModificar,String nombre2, int anio, int semestre, int horas) {

		if (asignaturaModificar == null)
			throw new IllegalArgumentException("No se ha seleccionado una asignatura.");

		if (!asignaturas.contains(asignaturaModificar))
			throw new IllegalArgumentException("La asignatura no existe en el plan.");

		Asignatura nueva = new Asignatura(nombre2, anio, semestre, horas);
		for (Asignatura a : asignaturas) {
			if (a != asignaturaModificar && a.equals(nueva)) {
				throw new IllegalArgumentException("Ya existe una asignatura con esos datos.");
			}
		}
		asignaturaModificar.setNombre(nombre2);
		asignaturaModificar.setAnio(anio);
		asignaturaModificar.setSemestre(semestre);
		asignaturaModificar.setHorasLect(horas);

	}
	public Asignatura obtenerAsignaturaIndex(int asignatura) {
		return asignaturas.get(asignatura);
	}

	public void ordenarAsignaturas(){
		Collections.sort(asignaturas);
	}
}
