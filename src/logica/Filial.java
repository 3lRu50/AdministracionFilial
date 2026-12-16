package logica;

import java.util.ArrayList;











import enums.AreaLaboral;
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import static logica.Persona.stringValido;
import logica.EstadisticasAsignatura;

public final class Filial {
	private static Filial filial;

	private ArrayList<Anio> anios = new ArrayList<>();
	private ColectivoTrabajadores colectivoTrabajadores = new ColectivoTrabajadores();
	private PlanEstudio planEstudio = PlanEstudio.getInstancia();

	//Singleton
	private Filial() {
		for(int anio = 1; anio <= 6; anio++)
			anios.add(new Anio(anio));
	}

	public static Filial getInstancia() {
		if(filial == null)
			filial = new Filial();

		return filial;	
	}



	//crearActores
	public void addEstudiante(int anio,int grupo, String carnetId, String nombre, String direccion, String centroLaboral, String organismo, String arrastre1, String arrastre2){
		validacionCarnetYaRegistrado(carnetId);
		validacionAnioEnRango(anio);


		anios.get(anio-1).agregarEstudiante(grupo,carnetId, nombre, direccion, centroLaboral, organismo, arrastre1, arrastre2);
	}

	public void addProfesor(String carnetId, String nombre, String direccion, double salarioBase, CategoriaCientifica catCientifica, CategoriaDocente catDocente, String centroLaboral, String organismo, CargoConsejoDirectivo cargo){
		validacionCarnetYaRegistrado(carnetId);

		colectivoTrabajadores.addProfesor(carnetId, nombre, direccion, salarioBase, catCientifica, catDocente, centroLaboral, organismo, cargo);
	}

	public void addNoDocente(String carnetId, String nombre, String direccion, double salarioBase, AreaLaboral areaLaboral){
		validacionCarnetYaRegistrado(carnetId);

		colectivoTrabajadores.addNoDocente(carnetId, nombre, direccion, salarioBase, areaLaboral);
	}
	
	public void crearPlanificacionDocente(int anio, String asignaturaS, String profesorS, String grupoS){
		validacionAnioEnRango(anio);
		if(asignaturaS == null || asignaturaS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar una signatura");
		}
		if(profesorS == null || profesorS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar un profesor");
		}
		if(grupoS == null || grupoS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar un grupo");
		}
		

		Asignatura asignatura = planEstudio.buscarAsignatura(asignaturaS);
		Profesor profesor = buscarProfesor(profesorS);
		if ( profesor == null || asignatura == null) {
			throw new IllegalArgumentException( "Error. .");
		}
		anios.get(anio-1).crearPlanificacion(profesor, asignatura, grupoS);
		
	}
	



	//Notas
	public void agregarEvaluacion1raConvo(int anio, int grupo, int estudiante, int nota, String asignatura){
		validacionAnioEnRango(anio);

		anios.get(anio-1).agregarEvaluacion1raConvo(grupo, estudiante, nota, asignatura);
	}


	public void agregarEvaluacion2daConvo(int anio, int grupo, int estudiante, int nota1, int nota2, String asignatura){
		validacionAnioEnRango(anio);


		anios.get(anio-1).agregarEvaluacion2daConvo(grupo, estudiante, nota1, nota2, asignatura);
	}


	public void agregarEvaluacionAbonada(int anio, int grupo, int estudiante, String asignatura){
		validacionAnioEnRango(anio);

		anios.get(anio-1).agregarEvaluacionAbonada(grupo, estudiante, asignatura);

	}


	//utiles
	public boolean carnetYaRegistrado(String carnet){
		stringValido("carnet de identidad", carnet);

		boolean registrado = colectivoTrabajadores.carnetYaRegistrado(carnet);


		for(int anio = 0; anio < anios.size() && !registrado; anio++)
			if(anios.get(anio).existeId(carnet))
				registrado = true;

		return registrado;
	}

	public Anio getAnio(int i){
		return anios.get(i-1);
	}

	public void validacionCarnetYaRegistrado(String carnetId){
		if(carnetYaRegistrado(carnetId))
			throw new IllegalArgumentException("ERROR: ya existe una persona con ese número de carnet");
	}

	public static boolean anioEnRango(int anio){
		return anio >= 1 && anio <= 6;
	}

	public static void validacionAnioEnRango(int anio){
		if(!anioEnRango(anio))
			throw new IllegalArgumentException("ERROR: el año debe ser un entero entre 1 y 6");
	}
	
	public NoDocente getNoDocente(int pos){
		return colectivoTrabajadores.getNoDocente(pos);
	}

	public Profesor getProfesor(int pos){
		return colectivoTrabajadores.getProfesor(pos);
	}



	//obtener estudiante
	public Estudiante getEstudiante(int anio,int grupo, int pEstudiante){
		validacionAnioEnRango(anio);

		return anios.get(anio-1).getEstudiante(grupo, pEstudiante);

	}
	//obtener nombre profesores
	public ArrayList<String> getNombreProfesores(){
		return colectivoTrabajadores.getNombreProfesores();
	}
	
	public Profesor buscarProfesor(String nombre){
		return colectivoTrabajadores.buscarProfesor(nombre);
	}
	

	///metodos para listas
	public ArrayList<Profesor> getProfesores(){
		return colectivoTrabajadores.getProfesores();
	}

	public ArrayList<Asignatura> getAsignaturas(){
		return planEstudio.getAsignaturas();
	}

	public ArrayList<PlanificacionDocente> getPlanificaciones(int anio){	
		validacionAnioEnRango(anio);
		return anios.get(anio-1).getPlanificaciones();
	}

	public PlanificacionDocente getPlanificacion(int anio, int pos){
		return anios.get(anio - 1).getPlanificacion(pos);
	}

	public ArrayList<Arrastre> getGruposArrastre(int anio){
		validacionAnioEnRango(anio);
		return anios.get(anio-1).getArrastres();
	}


	public ArrayList<Estudiante> getEstudiantesGrupo(int anio, int grupo){
		validacionAnioEnRango(anio);

		return anios.get(anio-1).getEstudianesGrupo(grupo);
	}


	public ArrayList<NoDocente> getNoDocentes(){
		return colectivoTrabajadores.getNoDocentes();
	}


	public ArrayList<Evaluacion> getEvaluaciones(int anio, int grupo, int estudiante){
		validacionAnioEnRango(anio);

		return anios.get(anio-1).getEvaluacionesEstudiante(grupo, estudiante);
	}
	//reporte
	public ArrayList<Arrastre> rankingArrastres(int anio, int semestre){
		validacionAnioEnRango(anio);

		return anios.get(anio-1).rankingArrastres(semestre);
	}


	public ArrayList<Trabajador> getTrabajadoresMejorPagados(){
		return colectivoTrabajadores.trabajadoresMayorSalario();
	}

	public double getPagoTotalTrabajadores(){
		return colectivoTrabajadores.getTotalPagado();
	}

	public EstadisticasAsignatura estadisticaAsignatura(int posAsig){

		EstadisticasAsignatura e = new EstadisticasAsignatura();
		Asignatura asignatura = planEstudio.obtenerAsignatura(posAsig);
		String nomAsignatura = asignatura.getNombre();
		int semestre = asignatura.getSemestre();
		int anio = asignatura.getAnio();
		anios.get(anio - 1).estadisicasAsignatura(e, nomAsignatura);

		if(anio < 6)
			anios.get(anio).estadisicasAsignaturaArrastre(e,nomAsignatura,semestre);



		return e;
	}

	public void modificarEstudiante(Estudiante estudianteModificar, int anio, int grupo, String idTexto,String nombreTexto, String direccion, String centro, String organismo, String arrastre1, String arrastre2) {

		if (estudianteModificar == null)
			throw new IllegalArgumentException("No se ha seleccionado un estudiante.");

		validacionAnioEnRango(anio);

		String idActual = estudianteModificar.getCarnetId();

		if(!idActual.equals(idTexto))
			validacionCarnetYaRegistrado(idTexto);

		anios.get(anio - 1).cambiarEstudiante(grupo, idActual, idTexto, nombreTexto, direccion, centro, organismo, arrastre1, arrastre2);
	}

	public void modificarNoDocente(NoDocente noDocenteModificar,String idTexto, String nombreTexto, String direccion,double salario, AreaLaboral areaLaboral) {
		if (noDocenteModificar == null)
			throw new IllegalArgumentException("No se ha seleccionado un trabajador.");

		String idActual = noDocenteModificar.getCarnetId();

		if(!idActual.equals(idTexto))
			validacionCarnetYaRegistrado(idTexto);

		colectivoTrabajadores.cambiarNoDocente(noDocenteModificar,idTexto, nombreTexto,  direccion,salario, areaLaboral);

	}
	public void modificarProfesor(Profesor profesorModificar, String idTexto, String nombreTexto, String direccion, double salario, CategoriaCientifica catCientifica, CategoriaDocente catDocente, String centroLaboral, String organismo, CargoConsejoDirectivo cargo) {
		if (profesorModificar == null)
			throw new IllegalArgumentException("No se ha seleccionado un profesor.");

		String idActual = profesorModificar.getCarnetId();

		if(!idActual.equals(idTexto))
			validacionCarnetYaRegistrado(idTexto);

		colectivoTrabajadores.cambiarProfesor(profesorModificar, idTexto, nombreTexto, direccion, salario, catCientifica, catDocente, centroLaboral, organismo, cargo);
	}

	public void eliminarEstudiante(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);


		anios.get(anio-1).eliminarEstudiante(grupo, estudiante);
	}

	public void modificarAsignatura(Asignatura asignaturaModificar,String nombre,int anio,int semestre,int horas){

		String nombreV = asignaturaModificar.getNombre();
		int anioV = asignaturaModificar.getAnio();
		int semestreV = asignaturaModificar.getSemestre();

		planEstudio.modificarAsignatura(asignaturaModificar, nombre, anio, semestre, horas);

		if(!nombreV.equals(nombre)){
			anios.get(anioV - 1).cambiarEvaluacionAsignatura(nombreV,nombre);
			anios.get(anioV - 1).cambiarPlanificacionesAsignatura(nombreV, nombre);

			if(anioV < 6)
				anios.get(anioV).cambiarAsignaturaArrastre(nombreV, nombre, semestreV);
		}
		if(anioV != anio){
			anios.get(anioV-1).eliminarEvaluacionesAsignatura(nombreV);
			anios.get(anioV-1).eliminarPlanificacionesAsignatura(nombreV);


			if(anioV < 6)
				anios.get(anioV).eliminarAsignaturaArrastre(nombreV, semestreV);
		}else if(semestreV != semestre){
			if(anioV < 6)
				anios.get(anioV).eliminarAsignaturaArrastre(nombreV, semestreV);
		}
	}
	public void modificarPlanificacionDocente(int anio,PlanificacionDocente planificacionModificar, String profesorS,String asignaturaS, String grupoS){
		validacionAnioEnRango(anio);
		
		if(asignaturaS == null || asignaturaS.trim().isEmpty()){
			throw new IllegalArgumentException("Error. Debe ingresar una signatura");
		}
	if(profesorS == null || profesorS.trim().isEmpty()){
		throw new IllegalArgumentException("Error. Debe ingresar un profesor");
	}
	if(grupoS == null || grupoS.trim().isEmpty()){
		throw new IllegalArgumentException("Error. Debe ingresar un grupo");
	}

	Asignatura asignatura = planEstudio.buscarAsignatura(asignaturaS);
	Profesor profesor = buscarProfesor(profesorS);
	if (planificacionModificar == null || profesor == null || asignatura == null) {
		throw new IllegalArgumentException( "Error. Debe seleccionar todos los datos.");
	}
	
	anios.get(anio -1).modificarPlanificacion(planificacionModificar, profesor, asignatura, grupoS);
	}



	public void eliminarAsignatura(int posAsignatura) {
		Asignatura asignatura = planEstudio.eliminarAsignatura(posAsignatura);
		int anio = asignatura.getAnio(),
				semestre = asignatura.getSemestre();
		String nombre = asignatura.getNombre();


		anios.get(anio-1).eliminarEvaluacionesAsignatura(nombre);
		anios.get(anio-1).eliminarPlanificacionesAsignatura(nombre);


		if(anio < 6)
			anios.get(anio).eliminarAsignaturaArrastre(nombre, semestre);
	}



	public void eliminarPlanificacion(int anio, int planificacion) {
		validacionAnioEnRango(anio);
		anios.get(anio-1).eliminarPlanificacion(planificacion);
	}

	public void eliminarNoDocente(int noDocente) {
		colectivoTrabajadores.eliminarNoDocente(noDocente);
	}

	public void eliminarProfesor(int profe) {
		String nombreProfe = colectivoTrabajadores.eliminarProfesor(profe);

		for(Anio a : anios)
			a.eliminarPlanificacionProfesor(nombreProfe);
	}


	public ArrayList<String> getProfesoresSinCargo(){
		return colectivoTrabajadores.getProfesoresSinCargo();
	}

	public String getDirector(){
		return colectivoTrabajadores.getDirector();
	}

	public String getSubdirectorDocente(){
		return colectivoTrabajadores.getSubdirDocente();
	}

	public String getSubdirInvestigacionPosgrado(){
		return colectivoTrabajadores.getSubdirInvestigacionPosgrado();
	}

	public String getSubdirExtensionUniv(){
		return colectivoTrabajadores.getSubdirExtensionUniv();
	}

	public String getJefeLaboratorios(){
		return colectivoTrabajadores.getJefeLaboratorios();
	}

	public boolean hayProfesorDirector(){
		return colectivoTrabajadores.hayDirector();
	}

	public boolean hayProfesorSubdirectorDocente(){
		return 	colectivoTrabajadores.haySubirectorDocente();
	}

	public boolean hayProfesorSubirectorInvestigacion(){
		return colectivoTrabajadores.haySubirectorInvestigacionPosg();
	}

	public boolean haySubdirectorExtension(){
		return colectivoTrabajadores.haySubirectorExtensionUniv();
	}

	public boolean hayProfesorJefeLabs(){
		return colectivoTrabajadores.hayJefeLaboratorio();
	}

	public boolean hayAsignaturas() {
		return planEstudio.hayAsignaturas();
	}

	public void eliminarEvaluacion(int anio, int grupo, int estudiante, int evaluacion) {
		validacionAnioEnRango(anio);


		anios.get(anio-1).eliminarEvaluacion(grupo, estudiante, evaluacion);
	}

	public ArrayList<String> getNombreEstudiantes(int anio, int grupo) {
		validacionAnioEnRango(anio);


		return anios.get(anio-1).getNombreEstudiantes(grupo);
	}

	public ArrayList<String> getAsignaturasAprobadas1raConvo(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);


		return anios.get(anio-1).getAsignaturasAprobadas1raConvo(grupo, estudiante);
	}

	public ArrayList<String> getAsignaturasAprobadas2daConvo(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);


		return anios.get(anio-1).getAsignaturasAprobadas2daConvo(grupo, estudiante);
	}

	public ArrayList<String> getAsignaturasAbonadas(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);


		return anios.get(anio-1).getAsignaturasAbonadas(grupo, estudiante);
	}

	public ArrayList<String> getAsignaturasAEvaluar(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);
		ArrayList<String> asignaturas = planEstudio.getAsignaturasAnio(anio, 1);
		
		asignaturas.addAll( planEstudio.getAsignaturasAnio(anio, 2) );

		return anios.get(anio-1).getAsignaturasAEvaluar(grupo, estudiante, asignaturas);
	}

	public ArrayList<String> getAsignaturasAMundial(int anio, int grupo, int estudiante) {
		validacionAnioEnRango(anio);


		return anios.get(anio-1).getAsignaturasAMundial(grupo, estudiante);
	}

	public void modificarEvaluacion(int anio, int grupo, int estudiante,String asignatura, String asig, int notaF, int notaR, boolean abon) {
		validacionAnioEnRango(anio);

		anios.get(anio - 1).modificarEvaluacion( grupo, estudiante, asignatura,asig, notaF, notaR, abon);
	}

	public boolean hayProfesores() {
		return colectivoTrabajadores.hayProfesores();
	}



}
