package logica;

import java.util.ArrayList;

import logica.EstadisticasAsignatura;


public class Anio {

	private int anioAcademico;
	private  ArrayList<Grupo> grupos;
	private ArrayList<Semestre> semestres;
	private ArrayList<PlanificacionDocente> planificaciones;

	public Anio(int numero){

		setAnio(numero);
		grupos = new ArrayList<Grupo>();
		crearGrupos();
		semestres = new ArrayList<Semestre>();
		crearSemestres();
		planificaciones = new ArrayList<PlanificacionDocente> ();
	}

	public int getAnio(){
		return anioAcademico;
	}

	public void setAnio(int anio){

		Filial.validacionAnioEnRango(anio);
		this.anioAcademico = anio;
	}


	private void crearGrupos(){
		int i = 0;
		for(i = 0; i < 4; i++){
			Grupo g = new Grupo(anioAcademico);
			grupos.add(g);
		}
	}


	public Grupo getGrupo(int grupo){
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1);
	}





	private void crearSemestres(){

		int i = 0;
		for(i = 0; i < 2; i++){
			Semestre s = new Semestre(anioAcademico,i+1);
			semestres.add(s);
		}
	}

	public Estudiante getEstudiante(int grupo, int pEstudiante){
		validacionGrupoEnRango(grupo);


		return grupos.get(grupo-1).getEstudiante(pEstudiante);	
	}

	public void agregarEstudiante(int grupo, String carnetId, String nombre, String direccion, String centroLaboral, String organismo, String arrastre1, String arrastre2){
		validacionGrupoEnRango(grupo);


		if(!arrastre1.trim().isEmpty() || !arrastre2.trim().isEmpty()){
			validarArrastre(arrastre1,arrastre2);
		}
		Estudiante e = new Estudiante(carnetId,nombre,direccion,centroLaboral,organismo, arrastre1, arrastre2);
		agregarEnArrastre(e,arrastre1,arrastre2);
		grupos.get(grupo-1).agregarEstudiante(e);

	}


	private void validarArrastre(String arr1,String arr2){

		PlanEstudio plan = PlanEstudio.getInstancia(); 

		if(!arr1.trim().isEmpty() && !arr2.trim().isEmpty()){
			if(plan.existeAsignatura(arr1) && plan.existeAsignatura(arr2)){
				if(plan.getSemestre(arr1) == plan.getSemestre(arr2)){
					throw new IllegalArgumentException("Error.Las asignaturas deben ser de distinto semestre");
				}
			}else{
				throw new IllegalArgumentException("Error.Las asignaturas deben existir en el plan de estudio");
			}

		}else if(!arr1.trim().isEmpty()){
			if(!plan.existeAsignatura(arr1)){
				throw new IllegalArgumentException("Error.La asignatura debe existir en el plan de estudio");
			}
		}else if(!arr2.trim().isEmpty()){
			if(!plan.existeAsignatura(arr2)){
				throw new IllegalArgumentException("Error.La asignatura debe existir en el plan de estudio");
			}
		}
	}

	public ArrayList<Arrastre> getArrastres(){
		ArrayList<Arrastre> arrs = new ArrayList<>();

		for(Semestre s : semestres)
			arrs.addAll(s.getGruposArrastre());

		return arrs;
	}


	private void agregarEnArrastre(Estudiante e, String arr1, String arr2){

		if(anioAcademico == 1 && (!arr1.trim().isEmpty() || !arr2.trim().isEmpty()) )
			throw new IllegalArgumentException("Primer año no tiene arrastres");

		PlanEstudio plan = PlanEstudio.getInstancia();

		if(!arr1.trim().isEmpty()){
			semestres.get(plan.getSemestre(arr1) - 1).agregarEstudianteArrastres(e, arr1);
		}
		if(!arr2.trim().isEmpty()){
			semestres.get(plan.getSemestre(arr2) - 1).agregarEstudianteArrastres(e, arr2);
		}
	}	



	private void eliminarDeArrastre(String arr1, String arr2, String id) {

		PlanEstudio plan = PlanEstudio.getInstancia();

		if (!arr1.trim().isEmpty()) {
			semestres.get(plan.getSemestre(arr1) - 1).eliminarEstudiante(id);
		}

		if (!arr2.trim().isEmpty()) {
			semestres.get(plan.getSemestre(arr2) - 1).eliminarEstudiante(id);
		}

	}

	public boolean existeId(String id){

		boolean encontrado = false;
		int i;
		for(i = 0; i < grupos.size() && !encontrado; i++){
			if(grupos.get(i).existeId(id))
				encontrado = true;
		}
		return encontrado;
	}

	public void crearPlanificacion(String profesorS, String asignaturaS, String grupoS){

		if(asignaturaS == null || asignaturaS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar una signatura");
		}
		if(profesorS == null || profesorS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar un profesor");
		}
		if(grupoS == null || grupoS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar un grupo");
		}
		

		Asignatura asignatura = PlanEstudio.getInstancia().buscarAsignatura(asignaturaS);
		Profesor profesor = Filial.getInstancia().buscarProfesor(profesorS);
		Grupo grupo = buscarGrupo(grupoS);
		if ( profesor == null || asignatura == null || grupo == null) {
			throw new IllegalArgumentException( "Error. Debe seleccionar todos los datos.");
		}

		if(asignatura.getAnio() != anioAcademico  && asignatura.getAnio() != anioAcademico - 1)
			throw new IllegalArgumentException("Error. La asignatura no corresponde a este año");

		if(grupo.getAnio() != anioAcademico && grupo.getAnio() != anioAcademico - 1)
			throw new IllegalArgumentException("Error. El grupo no corresponde a este año");
		if(asignatura.getAnio() == anioAcademico - 1){
			if(!(grupo instanceof Arrastre)){
				throw new IllegalArgumentException("Error. La asignatura no corresponde a ese grupo");
			}
		}

		if(grupo instanceof Arrastre){
			if(!asignatura.getNombre().equals(((Arrastre)grupo).getAsignatura())){
				throw new IllegalArgumentException("Error. La asignatura no corresponde a ese grupo");
			}
		}

		PlanificacionDocente plan = new PlanificacionDocente(profesor,asignatura,grupo);
		existePlanificacion(plan);
		planificaciones.add(plan);

	}

	public Grupo buscarGrupo(String nombre){
		Grupo g = null;
		int i;
		if(nombre != null){
			for(i = 0; i < grupos.size() && g == null; i++){
				if(nombre.equalsIgnoreCase(grupos.get(i).getId()))
					g = grupos.get(i);
			}
			if(g == null){
				for(i=0; i < semestres.size() && g == null; i++){
					g = semestres.get(i).buscarGrupo(nombre);
				}
			}
		}
		return g;
	}

	//reporte
	public ArrayList<Arrastre> rankingArrastres(int semestre){
		validacionSemestreEnRango(semestre);

		return semestres.get(semestre-1).getRankingArrastres();
	}

	private void existePlanificacion(PlanificacionDocente p){

		for(PlanificacionDocente plan : planificaciones){
			if(p.getAsignatura() == plan.getAsignatura() && p.getGrupo() == plan.getGrupo() && p.getProfesor() == plan.getProfesor())
				throw new IllegalArgumentException("Error. Esta planificación ya existe"); 
		}
	}

	public void estadisicasAsignatura(EstadisticasAsignatura e, String asignatura){

		for(Grupo g : grupos){
			g.estadisticasAsignatura(e, asignatura);
		}
	}
	public void estadisicasAsignaturaArrastre(EstadisticasAsignatura e, String asignatura, int semestre){
		validacionSemestreEnRango(semestre);
		semestres.get(semestre-1).estadisticasAsignaturaArrastre(e, asignatura);
	}

	public ArrayList<PlanificacionDocente> getPlanificaciones(){
		ArrayList<PlanificacionDocente> planificaciones = new ArrayList<>();
		
		for(PlanificacionDocente p : this.planificaciones)
			planificaciones.add( p.clone() );
		
		return planificaciones;
	}
	
	public PlanificacionDocente getPlanificacion(int posicion) {

		if (posicion < 0 || posicion >= planificaciones.size())
			throw new IllegalArgumentException(
					"ERROR: la planificación no existe.");

		return planificaciones.get(posicion);
	}

	public ArrayList<String> getGrupos(){

		ArrayList<String> nuevo = new ArrayList<String>();

		for(Grupo g : grupos)
			nuevo.add(g.getId());

		for(Semestre s : semestres){
			nuevo.addAll(s.getGruposArrastreId());
		}
		return nuevo;
	}

	public ArrayList<Evaluacion> getEvaluacionesEstudiante(int grupo, int estudiante){
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getEvaluacionesEstudiante(estudiante);
	}

	public String getNombreEstudiante(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getNombreEstudiante(estudiante);
	}

	public ArrayList<Estudiante> getEstudianesGrupo(int grupo) {
		validacionGrupoEnRango(grupo);

		ArrayList<Estudiante> est = new ArrayList<>();

		for(Estudiante e : grupos.get(grupo-1).getEstudiantes())  
			est.add(e.clone());

		return est;
	}

	public void eliminarEstudiante(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		String id = grupos.get(grupo-1).eliminarEstudiante(estudiante).getCarnetId();

		for(Semestre s : semestres)
			s.eliminarEstudiante(id);
	}

	public void cambiarEstudiante(int grupo, String idActual, String idNuevo, String nombre, String direccion, String centro, String organismo, String arrastre1, String arrastre2) {
		validacionGrupoEnRango(grupo);

		Grupo g = grupos.get(grupo-1);
		int pos = g.getPosEstudiante(idActual);

		if(pos == -1)
			throw new IllegalArgumentException("ERROR: el estudiante no existe en este grupo");

		if(anioAcademico == 1 && (!arrastre1.trim().isEmpty() || !arrastre2.trim().isEmpty()))
			throw new IllegalArgumentException("Primer año no tiene arrastres");

		validarArrastre(arrastre1, arrastre2);
		new Estudiante(idNuevo, nombre, direccion, centro, organismo, arrastre1, arrastre2); 

		Estudiante real = g.getEstudianteReal(pos);

		eliminarDeArrastre(real.getArrastre1(), real.getArrastre2(), idActual);

		g.modificarEstudiante(pos, idNuevo, nombre, direccion, centro, organismo, arrastre1, arrastre2);

		agregarEnArrastre(real, arrastre1, arrastre2);
	}

	public void eliminarPlanificacion(int planificacion) {
		planificaciones.remove(planificacion);
	}

	public void agregarEvaluacion1raConvo(int grupo, int estudiante, int nota, String asignatura) {
		validacionGrupoEnRango(grupo);

		grupos.get(grupo-1).agregarEvaluacion1raConvo(estudiante, nota, asignatura);
	}



	public void agregarEvaluacion2daConvo(int grupo, int estudiante, int nota1, int nota2, String asignatura) {
		validacionGrupoEnRango(grupo);

		grupos.get(grupo-1).agregarEvaluacion2daConvo(estudiante, nota1, nota2, asignatura);

	}

	public void agregarEvaluacionAbonada(int grupo, int estudiante, String asignatura) {
		validacionGrupoEnRango(grupo);


		grupos.get(grupo-1).agregarEvaluacionAbonada(estudiante, asignatura);
	}

	public void eliminarEvaluacion(int grupo, int estudiante, int evaluacion) {
		validacionGrupoEnRango(grupo);

		grupos.get(grupo-1).eliminarEvaluacion(estudiante, evaluacion);
	}




	//efectos colaterales de eliminar asignatura
	public void eliminarEvaluacionesAsignatura(String asignatura) {
		for(Grupo grupo : grupos)
			grupo.eliminarEvaluacionesAsignatura(asignatura);
	}

	public void eliminarAsignaturaArrastre(String asignatura, int semestre){
		validacionSemestreEnRango(semestre);
		semestres.get(semestre-1).eliminarAsignaturaArrastre(asignatura);
	}

	public void eliminarPlanificacionesAsignatura(String asignatura) {
		for (int planificacion = planificaciones.size() - 1; planificacion >= 0; planificacion--) {
			String asigPlanificacion = planificaciones.get(planificacion).getAsignatura().getNombre();

			if(asigPlanificacion.equalsIgnoreCase(asignatura))
				planificaciones.remove(planificacion);
		}
	}

	public void eliminarPlanificacionProfesor(String profe) {
		for(int planificacion = planificaciones.size()-1; planificacion >= 0; planificacion--){
			String profePlanificacion = planificaciones.get(planificacion).getProfesor().getNombre();

			if(profePlanificacion.equalsIgnoreCase(profe))
				planificaciones.remove(planificacion);
		}
	}
	//efectos colaterales de cambiar asignatura
	public void cambiarEvaluacionAsignatura(String nombreV, String nombre) {
		for(Grupo grupo : grupos)
			grupo.cambiarEvaluacionesAsignatura(nombreV, nombre);

	}

	public void cambiarPlanificacionesAsignatura(String nombreV, String nombre) {
		for (int planificacion = planificaciones.size() - 1; planificacion >= 0; planificacion--) {
			String asigPlanificacion = planificaciones.get(planificacion).getAsignatura().getNombre();

			if(asigPlanificacion.equalsIgnoreCase(nombreV))
				planificaciones.get(planificacion).cambiarPlanificacionAsignatura(nombre);

		}
	}

	public void cambiarAsignaturaArrastre(String nombreV, String nombre, int i) {
		validacionSemestreEnRango(i);
		semestres.get(i-1).cambiarAsignaturaArrastre(nombreV, nombre);

	}

	public ArrayList<String> getNombreEstudiantes(int grupo) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getNombreEstudiantes();
	}

	public ArrayList<String> getAsignaturasAprobadas1raConvo(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getAsignaturasAprobadas1raConvo(estudiante);
	}

	public ArrayList<String> getAsignaturasAprobadas2daConvo(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getAsignaturasAprobadas2daConvo(estudiante);
	}

	public ArrayList<String> getAsignaturasAbonadas(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getAsignaturasAbonadas(estudiante);
	}

	public ArrayList<String> getAsignaturasAEvaluar(int grupo, int estudiante, ArrayList<String> asignaturas) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getAsignaturasAEvaluar(estudiante, asignaturas);
	}

	public ArrayList<String> getAsignaturasAMundial(int grupo, int estudiante) {
		validacionGrupoEnRango(grupo);

		return grupos.get(grupo-1).getAsignaturasAMundial(estudiante);
	}


	public static boolean grupoEnRango(int grupo){
		return grupo >= 1 && grupo <= 4;
	}

	public void validacionGrupoEnRango(int grupo){
		if(!grupoEnRango(grupo))
			throw new IllegalArgumentException("ERROR: el grupo debe ser un entero entre 1 y 4");
	}


	public static boolean semestreEnRango(int semestre){
		return semestre >= 1 && semestre <= 2;
	}

	public static void validacionSemestreEnRango(int semestre){
		if(!semestreEnRango(semestre))
			throw new IllegalArgumentException("ERROR: el semestre debe ser un entero entre 1 y 2");
	}

	public void modificarPlanificacion(PlanificacionDocente planificacionModificar, String profesorS,String asignaturaS, String grupoS) {

		if(asignaturaS == null || asignaturaS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar una signatura");
		}
	if(profesorS == null || profesorS.trim().isEmpty()){
		throw new IllegalArgumentException("Error. Debe ingresar un profesor");
	}
	if(grupoS == null || grupoS.trim().isEmpty()){
		throw new IllegalArgumentException("Error. Debe ingresar un grupo");
	}

	Asignatura asignatura = PlanEstudio.getInstancia().buscarAsignatura(asignaturaS);
	Profesor profesor = Filial.getInstancia().buscarProfesor(profesorS);
	Grupo grupo = buscarGrupo(grupoS);



	if (planificacionModificar == null || profesor == null || asignatura == null || grupo == null) {
		throw new IllegalArgumentException( "Error. Debe seleccionar todos los datos.");
	}

	if (asignatura.getAnio() != anioAcademico &&  asignatura.getAnio() != anioAcademico - 1) {
		throw new IllegalArgumentException( "Error. La asignatura no corresponde a este año.");
	}

	if (grupo.getAnio() != anioAcademico && grupo.getAnio() != anioAcademico - 1) {
		throw new IllegalArgumentException("Error. El grupo no corresponde a este año.");
	}
	if (!planificaciones.contains(planificacionModificar)) {
		throw new IllegalArgumentException( "Error. La planificación no existe en este año.");
	}

	if(grupo instanceof Arrastre){
		if(!asignatura.getNombre().equals(((Arrastre)grupo).getAsignatura()))
			throw new IllegalArgumentException("Error. La asignatura no corresponde a ese grupo");
	}
	if(asignatura.getAnio() == anioAcademico - 1){
		if(!(grupo instanceof Arrastre)){
			throw new IllegalArgumentException("Error. La asignatura no corresponde a ese grupo");
		}
	}

	for (PlanificacionDocente p : planificaciones) {
		if (p != planificacionModificar && p.getAsignatura() == asignatura && p.getGrupo() == grupo && p.getProfesor() == profesor) {
			throw new IllegalArgumentException("Error. Esta planificación ya existe.");
		}
	}

	planificacionModificar.setProfesor(profesor);
	planificacionModificar.setAsignatura(asignatura);
	planificacionModificar.setGrupo(grupo);

}

public void modificarEvaluacion(int grupo, int estudiante,String asignatura, String asig, int notaF, int notaR, boolean abon) {
	validacionGrupoEnRango(grupo);  

	Grupo g = grupos.get(grupo - 1);
	g.validarPosEstudiante(estudiante);

	Estudiante e = g.getEstudianteReal(estudiante);

	Asignatura nueva = PlanEstudio.getInstancia().buscarAsignatura(asig);
	if (nueva == null)
		throw new IllegalArgumentException("La asignatura no existe en el plan de estudio.");

	boolean corresponde = nueva.getAnio() == anioAcademico;

	if (!corresponde) {
		corresponde = asig.equalsIgnoreCase(e.getArrastre1()) || asig.equalsIgnoreCase(e.getArrastre2());
	}

	if (!corresponde)
		throw new IllegalArgumentException( "La asignatura no corresponde al año del estudiante " + "ni a sus arrastres.");

	g.modificarEvaluacion( estudiante, asignatura,asig, notaF, notaR, abon);

}

}


