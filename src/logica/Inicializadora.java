package logica;

import enums.AreaLaboral;
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;

public final class Inicializadora {
	private static boolean inicializado = false;
	
	private Inicializadora(){}

	public static void inicializar(){
		if(!inicializado){
			inicializarDatos();
			inicializado = true;
		}
	}
	
    public static void inicializarDatos() {

        Filial filial = Filial.getInstancia();
        PlanEstudio plan = PlanEstudio.getInstancia();

        // ==================== ASIGNATURAS (nombres <= 20 chars) ====================
        plan.agregarAsignatura("Matematica Basica", 1, 1, 64);
        plan.agregarAsignatura("Programacion I", 1, 1, 80);
        plan.agregarAsignatura("Fisica General", 1, 2, 72);
        plan.agregarAsignatura("Programacion II", 1, 2, 80);
        plan.agregarAsignatura("Estructura de Datos", 2, 1, 80);
        plan.agregarAsignatura("Base de Datos", 2, 1, 72);
        plan.agregarAsignatura("Algoritmos", 2, 2, 80);
        plan.agregarAsignatura("Redes", 2, 2, 64);
        plan.agregarAsignatura("Ingenieria Software", 3, 1, 80);
        plan.agregarAsignatura("Sistemas Operativos", 3, 1, 72);
        plan.agregarAsignatura("Compiladores", 3, 2, 64);
        plan.agregarAsignatura("Intelig Artificial", 3, 2, 80);
        plan.agregarAsignatura("Arquitectura Comp", 4, 1, 72);
        plan.agregarAsignatura("Gestion de Proyectos", 4, 1, 64);
        plan.agregarAsignatura("Seguridad Inform", 4, 2, 72);
        plan.agregarAsignatura("Computacion Grafica", 4, 2, 64);
        plan.agregarAsignatura("Investig Operativa", 5, 1, 64);
        plan.agregarAsignatura("Big Data", 5, 1, 72);
        plan.agregarAsignatura("Machine Learning", 5, 2, 80);
        plan.agregarAsignatura("Auditoria Inform", 5, 2, 64);
        plan.agregarAsignatura("Tesis I", 6, 1, 48);
        plan.agregarAsignatura("Tesis II", 6, 2, 48);

        // ==================== PROFESORES ====================
        filial.addProfesor("85010112345", "Juan Perez", "Calle 1 #123", 1500.0,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR, "FCT", "MES", CargoConsejoDirectivo.DIRECTOR);
        filial.addProfesor("85020223456", "Maria Lopez", "Calle 2 #456", 1400.0,
                CategoriaCientifica.MASTER, CategoriaDocente.PROFESOR_AUXILIAR, "FCT", "MES", CargoConsejoDirectivo.SUBDIRECTOR_DOCENTE);
        filial.addProfesor("85030334567", "Carlos Ruiz", "Calle 3 #789", 1300.0,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE, "FCT", "MES", CargoConsejoDirectivo.SUBDIRECTOR_INVESTIGACION_POSGRADO);
        filial.addProfesor("85040445678", "Ana Torres", "Calle 4 #012", 1200.0,
                CategoriaCientifica.NINGUNA, CategoriaDocente.INSTRUCTOR, "FCT", "MES", CargoConsejoDirectivo.SUBDIRECTOR_EXTENSION_UNIVERSITARIA);
        filial.addProfesor("85050556789", "Pedro Gomez", "Calle 5 #345", 1100.0,
                CategoriaCientifica.NINGUNA, CategoriaDocente.PROFESOR_AUXILIAR, "FCT", "MES", CargoConsejoDirectivo.JEFE_LABORATORIO);
        filial.addProfesor("85060657890", "Luisa Fernandez", "Calle 6 #678", 1000.0,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE, "FCT", "MES", CargoConsejoDirectivo.NINGUNO);
        filial.addProfesor("85070758901", "Roberto Diaz", "Calle 7 #901", 900.0,
                CategoriaCientifica.NINGUNA, CategoriaDocente.INSTRUCTOR, "FCT", "MES", CargoConsejoDirectivo.NINGUNO);

        // ==================== NO DOCENTES ====================
        filial.addNoDocente("90010112345", "Elena Castro", "Av 1 #111", 500.0, AreaLaboral.SECRETARIA);
        filial.addNoDocente("90020223456", "Miguel Ramos", "Av 2 #222", 450.0, AreaLaboral.BIBLIOTECA);
        filial.addNoDocente("90030334567", "Sofia Herrera", "Av 3 #333", 550.0, AreaLaboral.LABORATORIO);

        // ==================== ESTUDIANTES 1er Año ====================
        filial.addEstudiante(1, 1, "05010112345", "Luis Garcia", "Calle 10 #100", "FCT", "MES", "", "");
        filial.addEstudiante(1, 1, "05020223456", "Marta Sanchez", "Calle 11 #101", "FCT", "MES", "", "");
        filial.addEstudiante(1, 1, "05030334567", "Jorge Ramirez", "Calle 12 #102", "FCT", "MES", "", "");
        filial.addEstudiante(1, 2, "05040445678", "Carmen Diaz", "Calle 13 #103", "FCT", "MES", "", "");
        filial.addEstudiante(1, 2, "05050556789", "Raul Torres", "Calle 14 #104", "FCT", "MES", "", "");
        filial.addEstudiante(1, 3, "05060667890", "Isabel Ruiz", "Calle 15 #105", "FCT", "MES", "", "");
        filial.addEstudiante(1, 3, "05070778901", "Oscar Gomez", "Calle 16 #106", "FCT", "MES", "", "");
        filial.addEstudiante(1, 4, "05080889012", "Patricia Lopez", "Calle 17 #107", "FCT", "MES", "", "");

        // ==================== ESTUDIANTES 2do Año ====================
        filial.addEstudiante(2, 1, "04010112345", "Fernando Perez", "Calle 20 #200", "FCT", "MES", "Matematica Basica", "");
        filial.addEstudiante(2, 1, "04020223456", "Laura Castro", "Calle 21 #201", "FCT", "MES", "Programacion I", "Fisica General");
        filial.addEstudiante(2, 1, "04030334567", "Diego Herrera", "Calle 22 #202", "FCT", "MES", "", "");
        filial.addEstudiante(2, 2, "04040445678", "Valeria Ramos", "Calle 23 #203", "FCT", "MES", "Matematica Basica", "Programacion II");
        filial.addEstudiante(2, 2, "04050556789", "Andres Diaz", "Calle 24 #204", "FCT", "MES", "", "");
        filial.addEstudiante(2, 3, "04060667890", "Camila Torres", "Calle 25 #205", "FCT", "MES", "Programacion I", "");
        filial.addEstudiante(2, 3, "04070778901", "Ricardo Ruiz", "Calle 26 #206", "FCT", "MES", "", "");
        filial.addEstudiante(2, 4, "04080889012", "Natalia Gomez", "Calle 27 #207", "FCT", "MES", "Fisica General", "");

        // ==================== ESTUDIANTES 3er Año ====================
        filial.addEstudiante(3, 1, "03010112345", "Gabriel Morales", "Calle 30 #300", "FCT", "MES", "Estructura de Datos", "");
        filial.addEstudiante(3, 1, "03020223456", "Daniela Ortiz", "Calle 31 #301", "FCT", "MES", "Base de Datos", "Algoritmos");
        filial.addEstudiante(3, 2, "03030334567", "Hector Silva", "Calle 32 #302", "FCT", "MES", "", "");
        filial.addEstudiante(3, 2, "03040445678", "Lucia Vega", "Calle 33 #303", "FCT", "MES", "Redes", "");
        filial.addEstudiante(3, 3, "03050556789", "Manuel Rojas", "Calle 34 #304", "FCT", "MES", "", "");
        filial.addEstudiante(3, 4, "03060667890", "Elena Paredes", "Calle 35 #305", "FCT", "MES", "Estructura de Datos", "Redes");

        // ==================== ESTUDIANTES 4to Año ====================
        filial.addEstudiante(4, 1, "02010112345", "Sergio Campos", "Calle 40 #400", "FCT", "MES", "Ingenieria Software", "");
        filial.addEstudiante(4, 2, "02020223456", "Monica Flores", "Calle 41 #401", "FCT", "MES", "Sistemas Operativos", "Compiladores");
        filial.addEstudiante(4, 3, "02030334567", "Pablo Mendoza", "Calle 42 #402", "FCT", "MES", "", "");
        filial.addEstudiante(4, 4, "02040445678", "Rosa Guzman", "Calle 43 #403", "FCT", "MES", "Intelig Artificial", "");

        // ==================== ESTUDIANTES 5to Año ====================
        filial.addEstudiante(5, 1, "01010112345", "Alberto Navarro", "Calle 50 #500", "FCT", "MES", "Arquitectura Comp", "");
        filial.addEstudiante(5, 2, "01020223456", "Silvia Reyes", "Calle 51 #501", "FCT", "MES", "Gestion de Proyectos", "Seguridad Inform");
        filial.addEstudiante(5, 3, "01030334567", "Victor Cabrera", "Calle 52 #502", "FCT", "MES", "", "");

        // ==================== ESTUDIANTES 6to Año ====================
        filial.addEstudiante(6, 1, "00010112345", "Cristina Aguilar", "Calle 60 #600", "FCT", "MES", "Investig Operativa", "");
        filial.addEstudiante(6, 2, "00020223456", "Emilio Vargas", "Calle 61 #601", "FCT", "MES", "Big Data", "Machine Learning");

        // ==================== NOTAS 1er Año GRUPO 1 ====================
        // Mas desaprobados en 1er anio (no afecta ranking de arrastres, pero da realismo)
        filial.agregarEvaluacion1raConvo(1, 1, 0, 5, "Matematica Basica");
        filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Programacion I");
        filial.agregarEvaluacion2daConvo(1, 1, 1, 2, 2, "Matematica Basica"); // mundialista
        filial.agregarEvaluacion2daConvo(1, 1, 1, 2, 4, "Programacion I");     // aprueba 2da convo
        filial.agregarEvaluacion2daConvo(1, 1, 2, 2, 2, "Matematica Basica"); // mundialista
        filial.agregarEvaluacion2daConvo(1, 1, 2, 2, 2, "Programacion I");    // mundialista

        // ==================== NOTAS 1er Año GRUPO 2 ====================
        filial.agregarEvaluacion1raConvo(1, 2, 0, 5, "Matematica Basica");
        filial.agregarEvaluacion1raConvo(1, 2, 0, 5, "Programacion I");
        filial.agregarEvaluacionAbonada(1, 2, 1, "Matematica Basica");
        filial.agregarEvaluacion1raConvo(1, 2, 1, 4, "Programacion I");

        // ==================== NOTAS 2do Año GRUPO 1 ====================
        // Notas propias (2do anio)
        filial.agregarEvaluacion1raConvo(2, 1, 0, 5, "Estructura de Datos");
        filial.agregarEvaluacion1raConvo(2, 1, 0, 4, "Base de Datos");
        filial.agregarEvaluacion2daConvo(2, 1, 1, 2, 5, "Estructura de Datos"); // aprueba 2da
        filial.agregarEvaluacion2daConvo(2, 1, 2, 2, 2, "Estructura de Datos"); // mundialista
        filial.agregarEvaluacion2daConvo(2, 1, 2, 2, 2, "Base de Datos");       // mundialista
        // Notas de arrastre (1er anio) - mas desaprobados para ranking
        filial.agregarEvaluacion1raConvo(2, 1, 0, 4, "Matematica Basica");       // aprueba
        filial.agregarEvaluacion2daConvo(2, 1, 1, 2, 2, "Programacion I");       // mundialista
        filial.agregarEvaluacion1raConvo(2, 1, 1, 5, "Fisica General");          // aprueba
        filial.agregarEvaluacion2daConvo(2, 1, 2, 2, 2, "Programacion I");       // mundialista

        // ==================== NOTAS 2do Año GRUPO 2 ====================
        filial.agregarEvaluacion1raConvo(2, 2, 0, 5, "Estructura de Datos");
        filial.agregarEvaluacion1raConvo(2, 2, 0, 3, "Base de Datos");
        filial.agregarEvaluacionAbonada(2, 2, 1, "Base de Datos");
        // Arrastres 1er anio
        filial.agregarEvaluacion2daConvo(2, 2, 0, 2, 2, "Matematica Basica");    // mundialista
        filial.agregarEvaluacion2daConvo(2, 2, 0, 2, 3, "Programacion II");      // aprueba 2da

        // ==================== NOTAS 3er Año GRUPO 1 ====================
        filial.agregarEvaluacion1raConvo(3, 1, 0, 4, "Ingenieria Software");
        filial.agregarEvaluacion1raConvo(3, 1, 0, 5, "Sistemas Operativos");
        filial.agregarEvaluacion2daConvo(3, 1, 1, 2, 4, "Ingenieria Software");  // aprueba 2da
        // Arrastres 2do anio
        filial.agregarEvaluacion1raConvo(3, 1, 0, 5, "Estructura de Datos");     // aprueba
        filial.agregarEvaluacion1raConvo(3, 1, 1, 4, "Base de Datos");           // aprueba
        filial.agregarEvaluacion1raConvo(3, 1, 1, 5, "Algoritmos");              // aprueba
        filial.agregarEvaluacion2daConvo(3, 1, 1, 2, 2, "Estructura de Datos");  // mundialista

        // ==================== NOTAS 3er Año GRUPO 2 ====================
        filial.agregarEvaluacion2daConvo(3, 2, 1, 2, 2, "Redes");                // mundialista
        filial.agregarEvaluacion2daConvo(3, 2, 0, 2, 3, "Base de Datos");        // aprueba 2da

        // ==================== NOTAS 4to Año GRUPO 1 ====================
        filial.agregarEvaluacion1raConvo(4, 1, 0, 5, "Arquitectura Comp");
        filial.agregarEvaluacion1raConvo(4, 1, 0, 4, "Gestion de Proyectos");
        // Arrastres 3er anio
        filial.agregarEvaluacion1raConvo(4, 1, 0, 4, "Ingenieria Software");     // aprueba

        // ==================== NOTAS 4to Año GRUPO 2 ====================
        filial.agregarEvaluacion1raConvo(4, 2, 0, 5, "Sistemas Operativos");
        filial.agregarEvaluacion2daConvo(4, 2, 0, 2, 2, "Compiladores");         // mundialista

        // ==================== NOTAS 5to Año GRUPO 1 ====================
        filial.agregarEvaluacion1raConvo(5, 1, 0, 5, "Investig Operativa");
        filial.agregarEvaluacion1raConvo(5, 1, 0, 5, "Big Data");
        // Arrastres 4to anio
        filial.agregarEvaluacion1raConvo(5, 1, 0, 5, "Arquitectura Comp");      // aprueba
        filial.agregarEvaluacion2daConvo(5, 1, 0, 2, 2, "Arquitectura Comp.");   // mundialista

        // ==================== NOTAS 5to Año GRUPO 2 ====================
        filial.agregarEvaluacion1raConvo(5, 2, 0, 4, "Gestion de Proyectos");
        filial.agregarEvaluacion2daConvo(5, 2, 0, 2, 2, "Seguridad Inform.");    // mundialista

        // ==================== NOTAS 6to Año GRUPO 1 ====================
        filial.agregarEvaluacion1raConvo(6, 1, 0, 5, "Tesis I");
        // Arrastres 5to anio
        filial.agregarEvaluacion1raConvo(6, 1, 0, 4, "Investig Operativa");     // aprueba

        // ==================== NOTAS 6to Año GRUPO 2 ====================
        filial.agregarEvaluacion1raConvo(6, 2, 0, 5, "Big Data");
        filial.agregarEvaluacion2daConvo(6, 2, 0, 2, 3, "Machine Learning");     // aprueba 2da

        // ==================== PLANIFICACIONES DOCENTES ====================
        // ---- 1er Año ----
        filial.crearPlanificacionDocente(1, "Matematica Basica", "Juan Perez", "IF-1");
        filial.crearPlanificacionDocente(1, "Matematica Basica", "Maria Lopez", "IF-2");
        filial.crearPlanificacionDocente(1, "Programacion I", "Carlos Ruiz", "IF-1");
        filial.crearPlanificacionDocente(1, "Programacion I", "Ana Torres", "IF-3");
        filial.crearPlanificacionDocente(1, "Fisica General", "Pedro Gomez", "IF-1");
        filial.crearPlanificacionDocente(1, "Programacion II", "Luisa Fernandez", "IF-2");

        // ---- 2do Año ----
        filial.crearPlanificacionDocente(2, "Estructura de Datos", "Roberto Diaz", "IF-5");
        filial.crearPlanificacionDocente(2, "Base de Datos", "Juan Perez", "IF-6");
        filial.crearPlanificacionDocente(2, "Algoritmos", "Maria Lopez", "IF-5");
        filial.crearPlanificacionDocente(2, "Redes", "Carlos Ruiz", "IF-7");
        // Arrastres de 1er anio en 2do anio
        filial.crearPlanificacionDocente(2, "Programacion I", "Pedro Gomez", "Grupo arrastre de Programacion I");
        filial.crearPlanificacionDocente(2, "Fisica General", "Luisa Fernandez", "Grupo arrastre de Fisica General");

        // ---- 3er Año ----
        filial.crearPlanificacionDocente(3, "Ingenieria Software", "Roberto Diaz", "IF-9");
        filial.crearPlanificacionDocente(3, "Sistemas Operativos", "Juan Perez", "IF-10");
        filial.crearPlanificacionDocente(3, "Compiladores", "Maria Lopez", "IF-9");
        filial.crearPlanificacionDocente(3, "Intelig Artificial", "Carlos Ruiz", "IF-11");
        // Arrastres de 2do anio en 3er anio
        filial.crearPlanificacionDocente(3, "Estructura de Datos", "Ana Torres", "Grupo arrastre de Estructura de Datos");
        filial.crearPlanificacionDocente(3, "Base de Datos", "Pedro Gomez", "Grupo arrastre de Base de Datos");

        // ---- 4to Año ----
        filial.crearPlanificacionDocente(4, "Arquitectura Comp", "Luisa Fernandez", "IF-13");
        filial.crearPlanificacionDocente(4, "Gestion de Proyectos", "Roberto Diaz", "IF-14");
        filial.crearPlanificacionDocente(4, "Seguridad Inform", "Juan Perez", "IF-13");
        filial.crearPlanificacionDocente(4, "Computacion Grafica", "Maria Lopez", "IF-15");

        // ---- 5to Año ----
        filial.crearPlanificacionDocente(5, "Investig Operativa", "Carlos Ruiz", "IF-17");
        filial.crearPlanificacionDocente(5, "Big Data", "Ana Torres", "IF-18");
        filial.crearPlanificacionDocente(5, "Machine Learning", "Pedro Gomez", "IF-17");
        filial.crearPlanificacionDocente(5, "Auditoria Inform", "Luisa Fernandez", "IF-19");

        // ---- 6to Año ----
        filial.crearPlanificacionDocente(6, "Tesis I", "Roberto Diaz", "IF-21");
        filial.crearPlanificacionDocente(6, "Tesis II", "Juan Perez", "IF-22");
        // Arrastres de 5to anio en 6to anio
        filial.crearPlanificacionDocente(6, "Investig Operativa", "Maria Lopez", "Grupo arrastre de Investig Operativa");
        filial.crearPlanificacionDocente(6, "Big Data", "Carlos Ruiz", "Grupo arrastre de Big Data");
    }
}