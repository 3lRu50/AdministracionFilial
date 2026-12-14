package logica;

import java.util.ArrayList;

public class Estudiante extends Persona {
	private ArrayList<Evaluacion> notas = new ArrayList<>();
	private CentroLaboral centro;

	private String arrastre1;
	private String arrastre2;

	public Estudiante(String carnetId, String nombre, String direccion, String centroLaboral, String organismo, String arrastre1, String arrastre2) {
		super(carnetId, nombre, direccion);

		setArrastre1(arrastre1);
		setArrastre2(arrastre2);
		centro = new CentroLaboral(centroLaboral, organismo);
	}

	//relacionado con centroTrabajo
	public final void setCentroLaboral(String centroLaboral) {
		centro.setCentroLaboral(centroLaboral);
	}

	public final String getOrganismo() {
		return centro.getOrganismo();
	}

	public final void setOrganismo(String organismo) {
		centro.setOrganismo(organismo);
	}

	public final String getCentroLaboral(){ 
		return centro.getCentroLaboral(); 
	}







	//agregarEvaluaciones
	public final void agregarEvaluacion2daConvo(String asignatura, int pruebaFinal, int revalorizacion){
		validacionExisteAsignatura(asignatura);

		notas.add(new Evaluacion(asignatura, pruebaFinal, revalorizacion));
	}

	public final void agregarEvaluacion1raConvo(String asignatura, int notaFinal){
		validacionExisteAsignatura(asignatura);

		notas.add(new Evaluacion(asignatura, notaFinal));
	}

	public final void agregarEvaluacionAbonada(String asignatura){
		validacionExisteAsignatura(asignatura);

		notas.add(new Evaluacion(asignatura));
	}




	//validacion
	public final boolean asignaturaEvaluada(String asignatura){
		boolean evaluada = false;

		for(int asig = 0; asig < notas.size() && !evaluada; asig++)
			if(notas.get(asig).getAsignatura().equalsIgnoreCase(asignatura))
				evaluada = true;

		return evaluada;
	}

	private final void validacionExisteAsignatura(String asignatura){
		if(asignaturaEvaluada(asignatura))
			throw new IllegalArgumentException("ERROR: asignatura "+ asignatura +" ya evaluada");
	}



	//reportes
	public final ArrayList<String> getAprobadas(){
		ArrayList<String> aprobadas = new ArrayList<>();

		for(Evaluacion nota : notas)
			if(nota.isAprobado())
				aprobadas.add(nota.getAsignatura());

		return aprobadas;
	}


	public final ArrayList<String> getAprobadasPruebaF(){
		ArrayList<String> aprobadas = new ArrayList<>();

		for(Evaluacion nota : notas)
			if(nota.isAprobadoPF())
				aprobadas.add(nota.getAsignatura());

		return aprobadas;
	}


	public final ArrayList<String> getAprobadasRe(){
		ArrayList<String> aprobadas = new ArrayList<>();

		for(Evaluacion nota : notas)
			if(nota.isAprobadoRe())
				aprobadas.add(nota.getAsignatura());

		return aprobadas;
	}



	public final ArrayList<String> getAbonadas(){
		ArrayList<String> abonadas = new ArrayList<>();

		for(Evaluacion nota : notas)
			if(nota.isAbonado())
				abonadas.add(nota.getAsignatura());

		return abonadas;
	}


	public final ArrayList<String> getMundiales(){
		ArrayList<String> mundiales = new ArrayList<>();

		for(Evaluacion nota : notas)
			if(nota.isMundialista())
				mundiales.add(nota.getAsignatura());

		return mundiales;
	}

	public final boolean asignaturaAprobada(String asignatura){
		boolean detener = false;
		boolean aprobada = false;

		for(int asig = 0; asig < notas.size() && !detener; asig++){
			if(notas.get(asig).getAsignatura().equalsIgnoreCase(asignatura)){
				detener = true;
				if(notas.get(asig).isAprobado())
					aprobada = true;
			}
		}
		return aprobada;
	}



	public final String getArrastre1() {
		return arrastre1;
	}

	public final void setArrastre1(String arr1) {
		if(arr1 != null && !arr1.trim().isEmpty()){
			arrastre1 = arr1;
		}else 
			arrastre1 = "";
	}

	public final String getArrastre2() {
		return arrastre2;
	}

	public final void setArrastre2(String arr2) {
		if(arr2 != null && !arr2.trim().isEmpty()){
			arrastre2 = arr2;
		}else 
			arrastre2 = "";
	}


	public ArrayList<String> getArrastres(){

		ArrayList<String> arrastres = new ArrayList<String>();
		if(arrastre1 != null && !arrastre1.isEmpty())
			arrastres.add(arrastre1);
		if(arrastre2 != null && !arrastre2.isEmpty())
			arrastres.add(arrastre2);

		return arrastres;
	}

	public ArrayList<Evaluacion> getEvaluaciones() {
		ArrayList<Evaluacion> n = new ArrayList<>();

		for(Evaluacion e : notas)
			n.add(e.clone());

		return n;

	}

	public Estudiante clone(){
	    Estudiante copia = new Estudiante(getCarnetId(), getNombre(), getDireccion(),
	                                      getCentroLaboral(), getOrganismo(), arrastre1, arrastre2);
	    for(Evaluacion ev : notas)
	        copia.notas.add(ev.clone());
	    return copia;
	}
	
	public Evaluacion getEvaluacion(int posicion) {
	    validarPosEvaluacion(posicion);
	    return notas.get(posicion).clone();
	}

	public void eliminarEvalucion(int evaluacion) {
		validarPosEvaluacion(evaluacion);
		notas.remove(evaluacion);
	}

	public void eliminarEvalucion(String asignatura) {
		boolean noEliminada = true;

		for(int nota = 0; nota < notas.size() && noEliminada; nota++){
			String asignaturaNota = notas.get(nota).getAsignatura();

			if(asignaturaNota.equalsIgnoreCase(asignatura)){
				notas.remove(nota);
				noEliminada = false;
			}

		}
	}

	public void cambiarEvalucion(String nombreV, String nombre) {
		boolean noCambiada = true;

		for(int nota = 0; nota < notas.size() && noCambiada; nota++){
			String asignaturaNota = notas.get(nota).getAsignatura();

			if(asignaturaNota.equalsIgnoreCase(nombreV)){
				notas.get(nota).setAsignatura(nombre);
				noCambiada = false;
			}
		}

	}

	public ArrayList<String> getAsignaturasAprobadas1raConvo() {
		ArrayList<String> aprobadas = new ArrayList<>();

		for(Evaluacion e : notas)
			if(e.isAprobadoPF())
				aprobadas.add(e.getAsignatura());

		return aprobadas;
	}

	public ArrayList<String> getAsignaturasAprobadas2daConvo() {
		ArrayList<String> aprobadas = new ArrayList<>();

		for(Evaluacion e : notas)
			if(e.isAprobadoRe())
				aprobadas.add(e.getAsignatura());

		return aprobadas;
	}

	public ArrayList<String> getAsignaturasAbonadas() {
		ArrayList<String> abonadas = new ArrayList<>();

		for(Evaluacion e : notas)
			if(e.isAbonado())
				abonadas.add(e.getAsignatura());

		return abonadas;
	}

	public ArrayList<String> getAsignaturasAEvaluar(ArrayList<String> asignaturas) {
		if(!arrastre1.equals(""))
			asignaturas.add(arrastre1);
		
		if(!arrastre2.equals(""))
			asignaturas.add(arrastre2);
			
		for(Evaluacion e : notas){
			boolean borrada = false;

			for(int i = 0; i < asignaturas.size() && !borrada; i++)
				if( e.getAsignatura().equalsIgnoreCase(asignaturas.get(i)) ){
					borrada = true;
					asignaturas.remove(i);
				}
		}	

		return asignaturas;
	}

	public ArrayList<String> getAsignaturasAMundial() {
		ArrayList<String> desaprobadas = new ArrayList<>();

		for(Evaluacion e : notas)
			if(!e.isAprobado())
				desaprobadas.add(e.getAsignatura());

		return desaprobadas;
	}

	public void validarPosEvaluacion(int evaluacion){
		if(evaluacion < 0 || evaluacion >= notas.size())
			throw new IllegalArgumentException("ERROR: la evaluacion debe estar entre 0 y "+ (notas.size()-1));
	}

	public void modificarEvaluacion(String asignatura, String asig, int notaF,int notaR, boolean abon) {
		
		 if (asignatura == null || asignatura.trim().isEmpty())
		        throw new IllegalArgumentException("Debe seleccionar una evaluación.");

		    for (Evaluacion e : notas) {
		        if (!e.getAsignatura().equalsIgnoreCase(asignatura)&& e.getAsignatura().equalsIgnoreCase(asig)) {
		            throw new IllegalArgumentException(
		                    "El estudiante ya tiene evaluada esa asignatura.");
		        }
		    }

		    boolean encontrada = false;

		    for (int i = 0; i < notas.size() && !encontrada; i++ ) {
		        if (notas.get(i).getAsignatura().equalsIgnoreCase(asignatura)) {
		            notas.get(i).modificarEvaluacion(asig, notaF, notaR, abon);;
		            encontrada = true;
		        }
		    }

		    if (!encontrada)
		        throw new IllegalArgumentException("No se encontró la evaluación.");
		
	}


}

