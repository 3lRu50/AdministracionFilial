package pruebas;

import static org.junit.Assert.*;

import java.lang.reflect.Field;
import java.util.ArrayList;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import enums.AreaLaboral;
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.Asignatura;
import logica.Estudiante;
import logica.Filial;
import logica.PlanEstudio;
import logica.Profesor;

public class FilialTestCase {

    private Filial filial;
    private PlanEstudio plan;

    private static final String C1 = "80010100001";
    private static final String C2 = "81020200002";
    private static final String C3 = "82030300003";

    @Before
    public void setUp() throws Exception {
        resetearFilial();
        resetearInicializar();

        plan = PlanEstudio.getInstancia();
        limpiarPlan();
        plan.agregarAsignatura("Matematicas I", 1, 1, 64);
        plan.agregarAsignatura("Programacion I", 1, 2, 80);
        plan.agregarAsignatura("Matematicas II", 2, 1, 64);

        filial = Filial.getInstancia();
    }

    @After
    public void tearDown() throws Exception {
        limpiarPlan();
        resetearFilial();
        resetearInicializar();
    }

    private void resetearFilial() throws Exception {
        Field f = Filial.class.getDeclaredField("filial");
        f.setAccessible(true);
        f.set(null, null);
    }

    private void resetearInicializar() throws Exception {
        Field f = logica.Inicializar.class.getDeclaredField("datosPruebaCargados");
        f.setAccessible(true);
        f.set(null, false);
    }

    private void limpiarPlan() {
        while (plan.hayAsignaturas())
            plan.eliminarAsignatura(0);
    }

    // ---------- Singleton ----------

    @Test
    public void getInstanciaDevuelveSiempreLaMisma() {
        assertSame(filial, Filial.getInstancia());
    }

    @Test
    public void getInstanciaInicializaSeisAnios() {
        for (int i = 1; i <= 6; i++)
            assertNotNull(filial.getAnio(i));
    }

    // ---------- addEstudiante ----------

    @Test
    public void addEstudianteLoRegistra() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");

        Estudiante e = filial.getEstudiante(1, 1, 0);
        assertEquals(C1, e.getCarnetId());
        assertTrue(filial.carnetYaRegistrado(C1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void addEstudianteConCarnetDuplicadoLanzaExcepcion() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.addEstudiante(1, 1, C1, "Otro", "Calle 2", "U", "MES", "", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void addEstudianteConAnioInvalidoLanzaExcepcion() {
        filial.addEstudiante(0, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
    }

    // ---------- addProfesor / addNoDocente ----------

    @Test
    public void addProfesorYNoDocenteLosRegistra() {
        filial.addProfesor(C1, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        filial.addNoDocente(C2, "Rosa", "Calle 2", 500, AreaLaboral.SECRETARIA);

        assertEquals(1, filial.getProfesores().size());
        assertEquals(1, filial.getNoDocentes().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void addProfesorConCarnetDuplicadoLanzaExcepcion() {
        filial.addProfesor(C1, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        filial.addProfesor(C1, "Otro", "Calle 2", 1000,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
    }

    // ---------- carnetYaRegistrado ----------

    @Test
    public void carnetYaRegistradoDetectaEnEstudiantesYTrabajadores() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.addNoDocente(C2, "Rosa", "Calle 2", 500, AreaLaboral.SECRETARIA);

        assertTrue(filial.carnetYaRegistrado(C1));
        assertTrue(filial.carnetYaRegistrado(C2));
        assertFalse(filial.carnetYaRegistrado(C3));
    }

    // ---------- evaluaciones ----------

    @Test
    public void agregarEvaluacionesDelegaEnAnio() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Matematicas I");

        assertEquals(1, filial.getEvaluaciones(1, 1, 0).size());
    }

    // ---------- reportes ----------

    @Test
    public void getTrabajadoresMejorPagadosYTotalPagado() {
        filial.addNoDocente(C1, "ND uno", "Calle 1", 500, AreaLaboral.SECRETARIA);
        filial.addProfesor(C2, "P uno", "Calle 2", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);

        ArrayList<logica.Trabajador> mejores = filial.getTrabajadoresMejorPagados();
        assertFalse(mejores.isEmpty());
        assertTrue(filial.getPagoTotalTrabajadores() > 0);
    }

    @Test
    public void estadisticaAsignaturaCuentaCursaronYDesaprobados() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Matematicas I");

        logica.EstadisticasAsignatura stats = filial.estadisticaAsignatura(0);
        assertEquals(1, stats.getCursaron());
        assertEquals(0, stats.getDesaprobados());
    }

    // ---------- modificar / eliminar ----------

    @Test
    public void modificarEstudianteActualizaDatos() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        Estudiante e = filial.getEstudiante(1, 1, 0);

        filial.modificarEstudiante(e, 1, 1, C2, "Maria", "Calle 2", "UCI", "MINCOM", "", "");

        Estudiante act = filial.getEstudiante(1, 1, 0);
        assertEquals(C2, act.getCarnetId());
        assertEquals("Maria", act.getNombre());
    }

    @Test
    public void eliminarEstudianteLoQuita() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.eliminarEstudiante(1, 1, 0);

        assertFalse(filial.carnetYaRegistrado(C1));
    }

    @Test
    public void eliminarProfesorLimpiaPlanificaciones() {
        filial.addProfesor(C1, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        Profesor p = filial.getProfesor(0);
        Asignatura a = plan.getAsignaturas().get(0);
        filial.getAnio(1).crearPlanificacion(p, a, filial.getAnio(1).getGrupo(1));

        filial.eliminarProfesor(0);

        assertTrue(filial.getPlanificaciones(1).isEmpty());
    }

    // ---------- cargos del consejo ----------

    @Test
    public void gettersDeCargosYHayX() {
        assertFalse(filial.hayProfesorDirector());
        assertEquals("No hay", filial.getDirector());

        filial.addProfesor(C1, "Dir", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.DIRECTOR);

        assertTrue(filial.hayProfesorDirector());
        assertEquals("Dir", filial.getDirector());
    }

    // ---------- asignaturas ----------

    @Test
    public void getAsignaturasYHayAsignaturas() {
        assertTrue(filial.hayAsignaturas());
        assertEquals(3, filial.getAsignaturas().size());
    }

    @Test
    public void eliminarAsignaturaLimpiaEvaluacionesYPlanificaciones() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Matematicas I");
        filial.addProfesor(C2, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        filial.getAnio(1).crearPlanificacion(filial.getProfesor(0),
                plan.getAsignaturas().get(0), filial.getAnio(1).getGrupo(1));

        filial.eliminarAsignatura(0);

        assertEquals(0, filial.getEvaluaciones(1, 1, 0).size());
        assertTrue(filial.getPlanificaciones(1).isEmpty());
    }

    @Test
    public void modificarAsignaturaActualizaEvaluacionesYPlanificaciones() {
        filial.addEstudiante(1, 1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        filial.agregarEvaluacion1raConvo(1, 1, 0, 4, "Matematicas I");

        Asignatura original = plan.getAsignaturas().get(0);
        filial.modificarAsignatura(original, "Matematicas Basicas", 1, 1, 64);

        assertEquals("Matematicas Basicas",
                filial.getEvaluaciones(1, 1, 0).get(0).getAsignatura());
    }

    // ---------- validaciones estáticas ----------

    @Test
    public void anioEnRangoValidaCorrectamente() {
        assertTrue(Filial.anioEnRango(1));
        assertTrue(Filial.anioEnRango(6));
        assertFalse(Filial.anioEnRango(0));
        assertFalse(Filial.anioEnRango(7));
    }

    @Test(expected = IllegalArgumentException.class)
    public void validacionAnioEnRangoInvalidoLanzaExcepcion() {
        Filial.validacionAnioEnRango(0);
    }
}