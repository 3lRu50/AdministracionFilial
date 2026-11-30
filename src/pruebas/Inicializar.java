package pruebas;


import logica.*;
import enums.*;

public class Inicializar {

	private static boolean datosPruebaCargados = false;

	public static void inicializar() {


		if (!datosPruebaCargados){
			Filial filial = Filial.getInstancia();
			PlanEstudio plan = PlanEstudio.getInstancia();


			// 1. ASIGNATURAS

			plan.agregarAsignatura("Matematicas I", 1, 1, 64);
			plan.agregarAsignatura("Programacion I", 1, 2, 80);

			plan.agregarAsignatura("Matematicas II", 2, 1, 64);
			plan.agregarAsignatura("Programacion II", 2, 2, 80);

			plan.agregarAsignatura("Matematicas III", 3, 1, 64);
			plan.agregarAsignatura("Bases de Datos", 3, 2, 80);

			plan.agregarAsignatura("Matematicas IV", 4, 1, 64);
			plan.agregarAsignatura("Ingenieria Software", 4, 2, 80);

			plan.agregarAsignatura("Redes", 5, 1, 64);
			plan.agregarAsignatura("Inteligencia Artificial", 5, 2, 80);

			plan.agregarAsignatura("Seguridad Informatica", 6, 1, 64);
			plan.agregarAsignatura("Practica Profesional", 6, 2, 80);


			// 2. PROFESORES


			filial.addProfesor("85010100001", "Carlos Perez", "Calle 10",
					1500, CategoriaCientifica.DOCTOR,
					CategoriaDocente.PROFESOR_TITULAR,
					"Universidad", "MES",CargoConsejoDirectivo.DIRECTOR);

			filial.addProfesor("86020200002", "Maria Lopez", "Calle 20",
					1300, CategoriaCientifica.MASTER,
					CategoriaDocente.PROFESOR_AUXILIAR,
					"Universidad", "MES",CargoConsejoDirectivo.SUBDIRECTOR_DOCENTE);

			filial.addProfesor("87030300003", "Pedro Garcia", "Calle 30",
					1200, CategoriaCientifica.NINGUNA,
					CategoriaDocente.ASISTENTE,
					"Universidad", "MES",CargoConsejoDirectivo.JEFE_LABORATORIO);

			filial.addProfesor("88040400004", "Ana Torres", "Calle 40",
					1100, CategoriaCientifica.MASTER,
					CategoriaDocente.INSTRUCTOR,
					"Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("89050500005", "Luis Gomez", "Calle 50",
					1400, CategoriaCientifica.DOCTOR,
					CategoriaDocente.PROFESOR_AUXILIAR,
					"Universidad", "MES",CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("90060600006", "Elena Diaz", "Calle 60",
					1000, CategoriaCientifica.NINGUNA,
					CategoriaDocente.ASISTENTE,
					"Universidad", "MES",CargoConsejoDirectivo.NINGUNO);

			// 3. TRABAJADORES NO DOCENTES


			filial.addNoDocente("91010100007", "Rosa Martinez",
					"Calle 70", 800, AreaLaboral.SECRETARIA);

			filial.addNoDocente("92020200008", "Juan Fernandez",
					"Calle 80", 900, AreaLaboral.BIBLIOTECA);

			filial.addNoDocente("93030300009", "Laura Sanchez",
					"Calle 90", 1000, AreaLaboral.LABORATORIO);

			// 4. PRIMER AÑO


			filial.addEstudiante(1, 1, "90010100010", "Alberto Ruiz",
					"Calle 1", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 2, "90010200011", "Beatriz Diaz",
					"Calle 2", "Universidad", "MES", "Matematicas I", "");

			filial.addEstudiante(1, 1, "90010300012", "Roberto Leon",
					"Calle 3", "Universidad", "MES", "Matematicas I", "Programacion I");

			filial.addEstudiante(1, 2, "90010400013", "Daniel Perez",
					"Calle 4", "Universidad", "MES", "","");



			//5. SEGUNDO AÑO


			filial.addEstudiante(2, 1, "90020100014", "Miguel Castro",
					"Calle 5", "Universidad", "MES", "", "");

			filial.addEstudiante(2, 2, "90020200015", "Sofia Morales",
					"Calle 6", "Universidad", "MES", "Matematicas I", "");

			filial.addEstudiante(2, 1, "90020300016", "David Herrera",
					"Calle 7", "Universidad", "MES", "Matematicas I", "Programacion I");

			filial.addEstudiante(2, 2, "90020400017", "Carmen Vega",
					"Calle 8", "Universidad", "MES", "", "");



			// 6. TERCER AÑO


			filial.addEstudiante(3, 1, "90030100018", "Andres Molina",
					"Calle 9", "Universidad", "MES", "", "");

			filial.addEstudiante(3, 2, "90030200019", "Patricia Rojas",
					"Calle 10", "Universidad", "MES", "Matematicas II","");

			filial.addEstudiante(3, 1, "90030300020", "Ernesto Silva",
					"Calle 11", "Universidad", "MES", "Matematicas II", "");

			filial.addEstudiante(3, 2, "90030400021", "Claudia Reyes",
					"Calle 12", "Universidad", "MES","","");



			// 7. CUARTO AÑO


			filial.addEstudiante(4, 1, "90040100022", "Fernando Cruz",
					"Calle 13", "Universidad", "MES", "","");

			filial.addEstudiante(4, 2, "90040200023", "Isabel Ramos",
					"Calle 14", "Universidad", "MES", "Matematicas III", "");

			filial.addEstudiante(4, 1, "90040300024", "Raul Navarro",
					"Calle 15", "Universidad", "MES", "Matematicas III",  "Bases de Datos");

			filial.addEstudiante(4, 2, "90040400025", "Teresa Flores",
					"Calle 16", "Universidad", "MES","", "");



			//8. QUINTO AÑO


			filial.addEstudiante(5, 1, "90050100026", "Jorge Alvarez",
					"Calle 17", "Universidad", "MES", "","");

			filial.addEstudiante(5, 2, "90050200027", "Monica Cabrera",
					"Calle 18", "Universidad", "MES", "Matematicas IV", "");

			filial.addEstudiante(5, 1, "90050300028", "Ricardo Perez",
					"Calle 19", "Universidad", "MES", "Matematicas IV", "Ingenieria Software");

			filial.addEstudiante(5, 2, "90050400029", "Silvia Gomez",
					"Calle 20", "Universidad", "MES", "", "");



			// 9. SEXTO AÑO


			filial.addEstudiante(6, 1, "90060100030", "Manuel Diaz",
					"Calle 21", "Universidad", "MES", "", "");

			filial.addEstudiante(6, 2, "90060200031", "Adriana Lopez",
					"Calle 22", "Universidad", "MES", "Redes", "");

			filial.addEstudiante(6, 1, "90060300032", "Oscar Martin",
					"Calle 23", "Universidad", "MES", "Redes", "Inteligencia Artificial");

			filial.addEstudiante(6, 2, "90060400033", "Natalia Perez",
					"Calle 24", "Universidad", "MES", "", "");


			// 10. PLANIFICACIONES DOCENTES
			


			filial.getAnio(1).crearPlanificacion(
					filial.getProfesores().get(0),
					filial.getAsignaturas().get(0),
					filial.getAnio(1).getGrupo(1));

			filial.getAnio(1).crearPlanificacion(
					filial.getProfesores().get(1),
					filial.getAsignaturas().get(1),
					filial.getAnio(1).getGrupo(2));


			filial.getAnio(2).crearPlanificacion(
					filial.getProfesores().get(2),
					filial.getAsignaturas().get(2),
					filial.getAnio(2).getGrupo(1));

			filial.getAnio(2).crearPlanificacion(
					filial.getProfesores().get(3),
					filial.getAsignaturas().get(3),
					filial.getAnio(2).getGrupo(2));


			filial.getAnio(3).crearPlanificacion(
					filial.getProfesores().get(4),
					filial.getAsignaturas().get(4),
					filial.getAnio(3).getGrupo(1));

			filial.getAnio(3).crearPlanificacion(
					filial.getProfesores().get(5),
					filial.getAsignaturas().get(5),
					filial.getAnio(3).getGrupo(2));


			

			//11. EVALUACIONES
			

			filial.agregarEvaluacion1raConvo(1, 1, 0, 5, "Matematicas I");
			filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Programacion I");

			filial.agregarEvaluacion1raConvo(1, 1, 1, 3, "Matematicas I");
			filial.agregarEvaluacion2daConvo(1, 1, 1, 2, 4, "Programacion I");


			filial.agregarEvaluacion2daConvo(1, 2, 0, 2, 4, "Matematicas I");
			filial.agregarEvaluacionAbonada(1, 2, 0, 3, "Programacion I");

			filial.agregarEvaluacion2daConvo(1, 2, 1, 2, 2, "Matematicas I");
			filial.agregarEvaluacionAbonada(1, 2, 1, 5, "Programacion I");



			datosPruebaCargados = true;
		}


	}

}

