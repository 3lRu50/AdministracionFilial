package logica;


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


			filial.addProfesor("95010100001", "Roberto Alvarez", "Calle 101",
			        1250, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_AUXILIAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95020200002", "Marta Gonzalez", "Calle 102",
			        1150, CategoriaCientifica.MASTER,
			        CategoriaDocente.ASISTENTE,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95030300003", "Eduardo Ramirez", "Calle 103",
			        1300, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_TITULAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95040400004", "Silvia Ortega", "Calle 104",
			        1050, CategoriaCientifica.MASTER,
			        CategoriaDocente.INSTRUCTOR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95050500005", "Francisco Herrera", "Calle 105",
			        1200, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_AUXILIAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95060600006", "Teresa Molina", "Calle 106",
			        1100, CategoriaCientifica.MASTER,
			        CategoriaDocente.ASISTENTE,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95070700007", "Manuel Castillo", "Calle 107",
			        1400, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_TITULAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95080800008", "Claudia Fernandez", "Calle 108",
			        1150, CategoriaCientifica.MASTER,
			        CategoriaDocente.PROFESOR_AUXILIAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95090900009", "Alberto Rojas", "Calle 109",
			        1250, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_AUXILIAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95101000010", "Patricia Leon", "Calle 110",
			        1000, CategoriaCientifica.MASTER,
			        CategoriaDocente.INSTRUCTOR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95111100011", "Julio Santos", "Calle 111",
			        1350, CategoriaCientifica.DOCTOR,
			        CategoriaDocente.PROFESOR_TITULAR,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);

			filial.addProfesor("95121200012", "Rosa Martinez", "Calle 112",
			        1100, CategoriaCientifica.MASTER,
			        CategoriaDocente.ASISTENTE,
			        "Universidad", "MES", CargoConsejoDirectivo.NINGUNO);
			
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
			
			filial.addEstudiante(1, 3, "90100100034", "Gabriel Suarez",
			        "Calle 25", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 3, "90100100035", "Valeria Mendoza",
			        "Calle 26", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 4, "90100100036", "Ricardo Fuentes",
			        "Calle 27", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 4, "90100100037", "Daniela Herrera",
			        "Calle 28", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 1, "90010100010", "Alberto Ruiz",
					"Calle 1", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 2, "90010200011", "Beatriz Diaz",
					"Calle 2", "Universidad", "MES", "", "");

			filial.addEstudiante(1, 1, "90010300012", "Roberto Leon",
					"Calle 3", "Universidad", "MES", "", "");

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

			filial.addEstudiante(2, 3, "90100200038", "Alejandro Romero",
			        "Calle 29", "Universidad", "MES", "Matematicas I", "");

			filial.addEstudiante(2, 3, "90100200039", "Camila Santos",
			        "Calle 30", "Universidad", "MES", "", "");

			filial.addEstudiante(2, 4, "90100200040", "Esteban Morales",
			        "Calle 31", "Universidad", "MES", "Programacion I", "");

			filial.addEstudiante(2, 4, "90100200041", "Lucia Navarro",
			        "Calle 32", "Universidad", "MES", "Matematicas I", "Programacion I");

			

			// 6. TERCER AÑO


			filial.addEstudiante(3, 1, "90030100018", "Andres Molina",
					"Calle 9", "Universidad", "MES", "", "");

			filial.addEstudiante(3, 2, "90030200019", "Patricia Rojas",
					"Calle 10", "Universidad", "MES", "Matematicas II","");

			filial.addEstudiante(3, 1, "90030300020", "Ernesto Silva",
					"Calle 11", "Universidad", "MES", "Matematicas II", "");

			filial.addEstudiante(3, 2, "90030400021", "Claudia Reyes",
					"Calle 12", "Universidad", "MES","","");
			filial.addEstudiante(3, 3, "90100300042", "Daniel Cabrera",
			        "Calle 33", "Universidad", "MES", "Matematicas II", "");

			filial.addEstudiante(3, 3, "90100300043", "Mariana Castro",
			        "Calle 34", "Universidad", "MES", "", "");

			filial.addEstudiante(3, 4, "90100300044", "Roberto Medina",
			        "Calle 35", "Universidad", "MES", "Programacion II", "");

			filial.addEstudiante(3, 4, "90100300045", "Elena Suarez",
			        "Calle 36", "Universidad", "MES", "Matematicas II", "Programacion II");





			// 7. CUARTO AÑO


			filial.addEstudiante(4, 1, "90040100022", "Fernando Cruz",
					"Calle 13", "Universidad", "MES", "","");

			filial.addEstudiante(4, 2, "90040200023", "Isabel Ramos",
					"Calle 14", "Universidad", "MES", "Matematicas III", "");

			filial.addEstudiante(4, 1, "90040300024", "Raul Navarro",
					"Calle 15", "Universidad", "MES", "Matematicas III",  "Bases de Datos");

			filial.addEstudiante(4, 2, "90040400025", "Teresa Flores",
					"Calle 16", "Universidad", "MES","", "");
			filial.addEstudiante(4, 3, "90100400046", "Javier Mendoza",
			        "Calle 37", "Universidad", "MES", "Matematicas III", "");

			filial.addEstudiante(4, 3, "90100400047", "Carolina Vega",
			        "Calle 38", "Universidad", "MES", "", "");

			filial.addEstudiante(4, 4, "90100400048", "Andres Fuentes",
			        "Calle 39", "Universidad", "MES", "Bases de Datos", "");

			filial.addEstudiante(4, 4, "90100400049", "Paula Romero",
			        "Calle 40", "Universidad", "MES", "Matematicas III", "Bases de Datos");



			//8. QUINTO AÑO


			filial.addEstudiante(5, 1, "90050100026", "Jorge Alvarez",
					"Calle 17", "Universidad", "MES", "","");

			filial.addEstudiante(5, 2, "90050200027", "Monica Cabrera",
					"Calle 18", "Universidad", "MES", "Matematicas IV", "");

			filial.addEstudiante(5, 1, "90050300028", "Ricardo Perez",
					"Calle 19", "Universidad", "MES", "Matematicas IV", "Ingenieria Software");

			filial.addEstudiante(5, 2, "90050400029", "Silvia Gomez",
					"Calle 20", "Universidad", "MES", "", "");
			filial.addEstudiante(5, 3, "90100500050", "Sergio Morales",
			        "Calle 41", "Universidad", "MES", "Matematicas IV", "");

			filial.addEstudiante(5, 3, "90100500051", "Natalia Santos",
			        "Calle 42", "Universidad", "MES", "", "");

			filial.addEstudiante(5, 4, "90100500052", "Felipe Navarro",
			        "Calle 43", "Universidad", "MES", "Ingenieria Software", "");

			filial.addEstudiante(5, 4, "90100500053", "Isabel Medina",
			        "Calle 44", "Universidad", "MES", "Matematicas IV", "Ingenieria Software");



			// 9. SEXTO AÑO


			filial.addEstudiante(6, 1, "90060100030", "Manuel Diaz",
					"Calle 21", "Universidad", "MES", "", "");

			filial.addEstudiante(6, 2, "90060200031", "Adriana Lopez",
					"Calle 22", "Universidad", "MES", "Redes", "");

			filial.addEstudiante(6, 1, "90060300032", "Oscar Martin",
					"Calle 23", "Universidad", "MES", "Redes", "Inteligencia Artificial");

			filial.addEstudiante(6, 2, "90060400033", "Natalia Perez",
					"Calle 24", "Universidad", "MES", "", "");
			filial.addEstudiante(6, 3, "90100600054", "Hector Cabrera",
			        "Calle 45", "Universidad", "MES", "Redes", "");

			filial.addEstudiante(6, 3, "90100600055", "Andrea Fuentes",
			        "Calle 46", "Universidad", "MES", "", "");

			filial.addEstudiante(6, 4, "90100600056", "Marcos Romero",
			        "Calle 47", "Universidad", "MES", "Inteligencia Artificial", "");

			filial.addEstudiante(6, 4, "90100600057", "Beatriz Castro",
			        "Calle 48", "Universidad", "MES", "Redes", "Inteligencia Artificial");


			// 10. PLANIFICACIONES DOCENTES
			

			filial.getAnio(1).crearPlanificacion(
			        filial.getProfesores().get(6),
			        filial.getAsignaturas().get(0),
			        filial.getAnio(1).getGrupo(3));

			filial.getAnio(1).crearPlanificacion(
			        filial.getProfesores().get(7),
			        filial.getAsignaturas().get(1),
			        filial.getAnio(1).getGrupo(4));

			filial.getAnio(2).crearPlanificacion(
			        filial.getProfesores().get(8),
			        filial.getAsignaturas().get(2),
			        filial.getAnio(2).getGrupo(3));

			filial.getAnio(2).crearPlanificacion(
			        filial.getProfesores().get(9),
			        filial.getAsignaturas().get(3),
			        filial.getAnio(2).getGrupo(4));

			filial.getAnio(3).crearPlanificacion(
			        filial.getProfesores().get(10),
			        filial.getAsignaturas().get(4),
			        filial.getAnio(3).getGrupo(3));

			filial.getAnio(3).crearPlanificacion(
			        filial.getProfesores().get(11),
			        filial.getAsignaturas().get(5),
			        filial.getAnio(3).getGrupo(4));
			
			filial.getAnio(4).crearPlanificacion(
			        filial.getProfesores().get(12),
			        filial.getAsignaturas().get(6),
			        filial.getAnio(4).getGrupo(3));

			filial.getAnio(4).crearPlanificacion(
			        filial.getProfesores().get(13),
			        filial.getAsignaturas().get(7),
			        filial.getAnio(4).getGrupo(4));
			
			filial.getAnio(5).crearPlanificacion(
			        filial.getProfesores().get(14),
			        filial.getAsignaturas().get(8),
			        filial.getAnio(5).getGrupo(3));

			filial.getAnio(5).crearPlanificacion(
			        filial.getProfesores().get(15),
			        filial.getAsignaturas().get(9),
			        filial.getAnio(5).getGrupo(4));
			
			filial.getAnio(6).crearPlanificacion(
			        filial.getProfesores().get(16),
			        filial.getAsignaturas().get(10),
			        filial.getAnio(6).getGrupo(3));

			filial.getAnio(6).crearPlanificacion(
			        filial.getProfesores().get(17),
			        filial.getAsignaturas().get(11),
			        filial.getAnio(6).getGrupo(4));

			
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
			filial.agregarEvaluacionAbonada(1, 2, 0, "Programacion I");

			filial.agregarEvaluacion2daConvo(1, 2, 1, 2, 2, "Matematicas I");
			filial.agregarEvaluacionAbonada(1, 2, 1, "Programacion I");
			
			filial.agregarEvaluacion1raConvo(1, 3, 0, 5, "Matematicas I");
			filial.agregarEvaluacion1raConvo(1, 3, 1, 4, "Matematicas I");

			filial.agregarEvaluacion2daConvo(1, 4, 0, 2, 4, "Programacion I");
			filial.agregarEvaluacionAbonada(1, 4, 1, "Matematicas I");

			filial.agregarEvaluacion1raConvo(2, 3, 0, 4, "Matematicas II");
			filial.agregarEvaluacion1raConvo(2, 3, 1, 5, "Programacion II");

			filial.agregarEvaluacion2daConvo(2, 4, 0, 2, 3, "Matematicas II");
			filial.agregarEvaluacionAbonada(2, 4, 1, "Programacion II");
			
			filial.agregarEvaluacion1raConvo(3, 3, 0, 5, "Matematicas III");
			filial.agregarEvaluacion2daConvo(3, 3, 1, 2, 4, "Bases de Datos");

			filial.agregarEvaluacion1raConvo(3, 4, 0, 4, "Bases de Datos");
			filial.agregarEvaluacionAbonada(3, 4, 1, "Matematicas III");
			
			filial.agregarEvaluacion1raConvo(4, 3, 0, 3, "Matematicas IV");
			filial.agregarEvaluacion2daConvo(4, 3, 1, 2, 5, "Ingenieria Software");

			filial.agregarEvaluacion1raConvo(4, 4, 0, 5, "Ingenieria Software");
			filial.agregarEvaluacionAbonada(4, 4, 1, "Matematicas IV");

			filial.agregarEvaluacion1raConvo(5, 3, 0, 4, "Redes");
			filial.agregarEvaluacion2daConvo(5, 3, 1, 2, 3, "Inteligencia Artificial");

			filial.agregarEvaluacion1raConvo(5, 4, 0, 5, "Inteligencia Artificial");
			filial.agregarEvaluacionAbonada(5, 4, 1, "Redes");

			filial.agregarEvaluacion1raConvo(6, 3, 0, 5, "Seguridad Informatica");
			filial.agregarEvaluacion2daConvo(6, 3, 1, 2, 4, "Practica Profesional");

			filial.agregarEvaluacion1raConvo(6, 4, 0, 4, "Practica Profesional");
			filial.agregarEvaluacionAbonada(6, 4, 1, "Seguridad Informatica");




			datosPruebaCargados = true;
		}


	}

}

