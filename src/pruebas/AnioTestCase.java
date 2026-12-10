package pruebas;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.Anio;
import logica.Arrastre;
import logica.Asignatura;
import logica.Estudiante;
import logica.Evaluacion;
import logica.Grupo;
import logica.PlanEstudio;
import logica.PlanificacionDocente;
import logica.Profesor;

public class AnioTestCase {

    private PlanEstudio plan;
    private Anio anio2;

    private static final String C1 = "80010100001";
    private static final String C2 = "81020200002";
    private static final String C3 = "82030300003";

    @Before
    public void setUp() {
        plan = PlanEstudio.getInstancia();
        limpiarPlan();
        // Asignaturas de año 1 y 2 para probar arrastres
        plan.agregarAsignatura("Matematicas I", 1, 1, 64);
        plan.agregarAsignatura("Programacion I", 1, 2, 80);
        plan.agregarAsignatura("Matematicas II", 2, 1, 64);
        plan.agregarAsignatura("Programacion II", 2, 2, 80);

        anio2 = new Anio(2);
    }

    @After
    public void tearDown() {
        limpiarPlan();
    }

    private void limpiarPlan() {
        while (plan.hayAsignaturas())
            plan.eliminarAsignatura(0);
    }

    private Profesor profe() {
        return new Profesor(C1, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
    }

    private Asignatura asig(String nombre) {
        for (Asignatura a : plan.getAsignaturas())
            if (a.getNombre().equalsIgnoreCase(nombre))
                return a;
        return null;
    }

    // ---------- creación ----------

    @Test
    public void creacionValidaCreaGruposYSemestres() {
        assertEquals(2, anio2.getAnio());
        assertEquals(4, anio2.getGrupos().size() - anio2.getArrastres().size());
        // getGrupos() incluye grupos normales + arrastres; al inicio no hay arrastres
        assertEquals(4, anio2.getGrupos().size());
        assertTrue(anio2.getArrastres().isEmpty());
        assertTrue(anio2.getPlanificaciones().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void anioCeroLanzaExcepcion() {
        new Anio(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void anioSieteLanzaExcepcion() {
        new Anio(7);
    }

    @Test
    public void setAnioValidoActualiza() {
        Anio a = new Anio(1);
        a.setAnio(5);
        assertEquals(5, a.getAnio());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setAnioInvalidoLanzaExcepcion() {
        new Anio(1).setAnio(0);
    }

    // ---------- getGrupo ----------

    @Test
    public void getGrupoValidoDevuelveGrupoCorrespondiente() {
        Grupo g1 = anio2.getGrupo(1);
        Grupo g4 = anio2.getGrupo(4);
        assertNotNull(g1);
        assertNotNull(g4);
        assertEquals(2, g1.getAnio());
        assertEquals(2, g4.getAnio());
        assertNotSame(g1, g4);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getGrupoCeroLanzaExcepcion() {
        anio2.getGrupo(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getGrupoCincoLanzaExcepcion() {
        anio2.getGrupo(5);
    }

    // ---------- estudiantes ----------

    @Test
    public void agregarEstudianteYRecuperarlo() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");

        Estudiante e = anio2.getEstudiante(1, 0);
        assertEquals(C1, e.getCarnetId());
        assertEquals("Juan", e.getNombre());
        assertTrue(anio2.existeId(C1));
        assertFalse(anio2.existeId(C2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void agregarEstudianteConGrupoInvalidoLanzaExcepcion() {
        anio2.agregarEstudiante(0, C1, "Juan", "Calle 1", "U", "MES", "", "");
    }

    @Test
    public void getNombreEstudianteYGetEstudiantesGrupo() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEstudiante(1, C2, "Maria", "Calle 2", "U", "MES", "", "");

        assertEquals("Juan", anio2.getNombreEstudiante(1, 0));
        ArrayList<Estudiante> lista = anio2.getEstudianesGrupo(1);
        assertEquals(2, lista.size());
    }

    @Test
    public void eliminarEstudianteLoQuitaDelGrupoYDeArrastres() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.eliminarEstudiante(1, 0);

        assertFalse(anio2.existeId(C1));
        assertEquals(0, anio2.getEstudianesGrupo(1).size());
    }

    // ---------- arrastres ----------

    @Test
    public void agregarEstudianteConArrastreLoRegistraEnSemestre() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "");

        ArrayList<Arrastre> arrastres = anio2.getArrastres();
        assertEquals(1, arrastres.size());
        assertEquals("Matematicas I", arrastres.get(0).getAsignatura());
        assertEquals(1, arrastres.get(0).getCantEstudiantes());
    }

    @Test(expected = IllegalArgumentException.class)
    public void primerAnioNoTieneArrastres() {
        Anio anio1 = new Anio(1);
        anio1.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void arrastreConAsignaturaInexistenteLanzaExcepcion() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES",
                "Fisica I", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void dosArrastresDeMismoSemestreLanzanExcepcion() {
        // Matematicas I y Programacion I son semestre 1 y 2 respectivamente... no falla.
        // Pero Matematicas II es semestre 1; usamos dos del mismo semestre:
        // Matematicas I (sem 1) y Matematicas II (sem 1) -> mismo semestre -> falla
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "Matematicas II");
    }

    @Test
    public void dosArrastresDeDistintoSemestreSonValidos() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "Programacion I");

        assertEquals(2, anio2.getArrastres().size());
    }

    @Test
    public void rankingArrastresSemestre1SoloIncluyeAsignaturasDeSemestre1() {
        anio2.agregarEstudiante(1, C1, "A", "Calle 1", "U", "MES", "Matematicas I", "");
        anio2.agregarEstudiante(2, C3, "C", "Calle 3", "U", "MES", "Programacion I", "");

        // Semestre 1 solo tiene "Matematicas I"
        ArrayList<Arrastre> sem1 = anio2.rankingArrastres(1);
        assertEquals(1, sem1.size());
        assertEquals("Matematicas I", sem1.get(0).getAsignatura());

        // Semestre 2 solo tiene "Programacion I"
        ArrayList<Arrastre> sem2 = anio2.rankingArrastres(2);
        assertEquals(1, sem2.size());
        assertEquals("Programacion I", sem2.get(0).getAsignatura());
    }

    @Test
    public void rankingArrastresOrdenaPorCantidadDentroDelMismoSemestre() {
        // Dos asignaturas de semestre 1 para comparar orden
        plan.agregarAsignatura("Fisica I", 1, 1, 64);

        anio2.agregarEstudiante(1, C1, "A", "Calle 1", "U", "MES", "Matematicas I", "");
        anio2.agregarEstudiante(1, C2, "B", "Calle 2", "U", "MES", "Matematicas I", "");
        anio2.agregarEstudiante(2, C3, "C", "Calle 3", "U", "MES", "Fisica I", "");

        ArrayList<Arrastre> ranking = anio2.rankingArrastres(1);
        assertEquals(2, ranking.size());
        assertEquals("Matematicas I", ranking.get(0).getAsignatura()); // 2 > 1
        assertEquals("Fisica I", ranking.get(1).getAsignatura());
    }
    @Test(expected = IllegalArgumentException.class)
    public void rankingConSemestreInvalidoLanzaExcepcion() {
        anio2.rankingArrastres(0);
    }

    // ---------- planificaciones ----------

    @Test
    public void crearPlanificacionValida() {
        Profesor p = profe();
        Asignatura a = asig("Matematicas II");
        Grupo g = anio2.getGrupo(1);

        anio2.crearPlanificacion(p, a, g);

        assertEquals(1, anio2.getPlanificaciones().size());
        PlanificacionDocente plan = anio2.getPlanificacion(0);
        assertSame(p, plan.getProfesor());
        assertSame(a, plan.getAsignatura());
        assertSame(g, plan.getGrupo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPlanificacionConDatosNullLanzaExcepcion() {
        anio2.crearPlanificacion(null, asig("Matematicas II"), anio2.getGrupo(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPlanificacionConAsignaturaDeOtroAnioLanzaExcepcion() {
        // Matematicas I es de año 1; anio2 es año 2 -> año - 1 = 1 -> permitido solo si grupo es Arrastre
        // Pero el grupo es normal -> falla por "asignatura no corresponde a ese grupo"
        anio2.crearPlanificacion(profe(), asig("Matematicas I"), anio2.getGrupo(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPlanificacionDuplicadaLanzaExcepcion() {
        Profesor p = profe();
        Asignatura a = asig("Matematicas II");
        Grupo g = anio2.getGrupo(1);

        anio2.crearPlanificacion(p, a, g);
        anio2.crearPlanificacion(p, a, g);
    }

    @Test
    public void eliminarPlanificacionPorIndice() {
        anio2.crearPlanificacion(profe(), asig("Matematicas II"), anio2.getGrupo(1));
        anio2.eliminarPlanificacion(0);
        assertTrue(anio2.getPlanificaciones().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void getPlanificacionFueraDeRangoLanzaExcepcion() {
        anio2.getPlanificacion(0);
    }

    @Test
    public void modificarPlanificacionActualizaReferencias() {
        Profesor p1 = profe();
        Asignatura a1 = asig("Matematicas II");
        Grupo g1 = anio2.getGrupo(1);
        anio2.crearPlanificacion(p1, a1, g1);
        PlanificacionDocente plan = anio2.getPlanificacion(0);

        Profesor p2 = new Profesor(C2, "Marta", "Calle 2", 1100,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        Asignatura a2 = asig("Programacion II");
        Grupo g2 = anio2.getGrupo(2);

        anio2.modificarPlanificacion(plan, p2, a2, g2);

        assertSame(p2, plan.getProfesor());
        assertSame(a2, plan.getAsignatura());
        assertSame(g2, plan.getGrupo());
    }

    // ---------- evaluaciones ----------

    @Test
    public void agregarEvaluacionesDelegaEnGrupo() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Matematicas II");

        ArrayList<Evaluacion> evs = anio2.getEvaluacionesEstudiante(1, 0);
        assertEquals(1, evs.size());
        assertEquals(4, evs.get(0).getNota1());
    }

    @Test
    public void agregarEvaluacion2daConvoYAbonada() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion2daConvo(1, 0, 2, 4, "Matematicas II");
        anio2.agregarEvaluacionAbonada(1, 0, "Programacion II");

        ArrayList<Evaluacion> evs = anio2.getEvaluacionesEstudiante(1, 0);
        assertEquals(2, evs.size());
    }

    @Test
    public void eliminarEvaluacionFunciona() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Matematicas II");
        anio2.eliminarEvaluacion(1, 0, 0);
        assertEquals(0, anio2.getEvaluacionesEstudiante(1, 0).size());
    }

    // ---------- efectos colaterales ----------

    @Test
    public void eliminarEvaluacionesAsignaturaLimpiaTodosLosGrupos() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEstudiante(2, C2, "Maria", "Calle 2", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Matematicas II");
        anio2.agregarEvaluacion1raConvo(2, 0, 5, "Matematicas II");

        anio2.eliminarEvaluacionesAsignatura("Matematicas II");

        assertEquals(0, anio2.getEvaluacionesEstudiante(1, 0).size());
        assertEquals(0, anio2.getEvaluacionesEstudiante(2, 0).size());
    }

    @Test
    public void eliminarPlanificacionesAsignaturaLimpiaCoincidencias() {
        anio2.crearPlanificacion(profe(), asig("Matematicas II"), anio2.getGrupo(1));
        anio2.crearPlanificacion(profe(), asig("Programacion II"), anio2.getGrupo(2));

        anio2.eliminarPlanificacionesAsignatura("Matematicas II");

        assertEquals(1, anio2.getPlanificaciones().size());
        assertEquals("Programacion II",
                anio2.getPlanificaciones().get(0).getAsignatura().getNombre());
    }

    @Test
    public void eliminarPlanificacionProfesorLimpiaCoincidencias() {
        Profesor p1 = profe();
        Profesor p2 = new Profesor(C2, "Marta", "Calle 2", 1100,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        anio2.crearPlanificacion(p1, asig("Matematicas II"), anio2.getGrupo(1));
        anio2.crearPlanificacion(p2, asig("Programacion II"), anio2.getGrupo(2));

        anio2.eliminarPlanificacionProfesor("Roberto");

        assertEquals(1, anio2.getPlanificaciones().size());
        assertEquals("Marta", anio2.getPlanificaciones().get(0).getProfesor().getNombre());
    }

    @Test
    public void cambiarEvaluacionAsignaturaRenombraEnTodosLosGrupos() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Vieja");

        anio2.cambiarEvaluacionAsignatura("Vieja", "Nueva");

        assertEquals("Nueva", anio2.getEvaluacionesEstudiante(1, 0).get(0).getAsignatura());
    }

    @Test
    public void cambiarPlanificacionesAsignaturaRenombra() {
        anio2.crearPlanificacion(profe(), asig("Matematicas II"), anio2.getGrupo(1));
        // Necesitamos que "Nueva" exista en el plan para setAsignatura
        plan.agregarAsignatura("Nueva Asignatura", 2, 1, 64);

        anio2.cambiarPlanificacionesAsignatura("Matematicas II", "Nueva Asignatura");

        assertEquals("Nueva Asignatura",
                anio2.getPlanificaciones().get(0).getAsignatura().getNombre());
    }

    // ---------- reportes de asignaturas ----------

    @Test
    public void getAsignaturasAprobadasYAbonadasDeleganEnGrupo() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Matematicas II");
        anio2.agregarEvaluacionAbonada(1, 0, "Programacion II");

        assertTrue(anio2.getAsignaturasAprobadas1raConvo(1, 0).contains("Matematicas II"));
        assertTrue(anio2.getAsignaturasAbonadas(1, 0).contains("Programacion II"));
    }

    @Test
    public void getAsignaturasAMundialDevuelveDesaprobadas() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion2daConvo(1, 0, 2, 2, "Matematicas II");

        assertTrue(anio2.getAsignaturasAMundial(1, 0).contains("Matematicas II"));
    }

    // ---------- validaciones estáticas ----------

    @Test
    public void grupoEnRangoValidaCorrectamente() {
        assertTrue(Anio.grupoEnRango(1));
        assertTrue(Anio.grupoEnRango(4));
        assertFalse(Anio.grupoEnRango(0));
        assertFalse(Anio.grupoEnRango(5));
    }

    @Test
    public void semestreEnRangoValidaCorrectamente() {
        assertTrue(Anio.semestreEnRango(1));
        assertTrue(Anio.semestreEnRango(2));
        assertFalse(Anio.semestreEnRango(0));
        assertFalse(Anio.semestreEnRango(3));
    }
    
    @Test
    public void crearPlanificacionConArrastreValido() {
        // Arrastre con asignatura de año 1 (anio2 es año 2 -> año - 1 = 1)
        Arrastre arrastre = new Arrastre(2, "Matematicas I");
        Profesor p = profe();

        anio2.crearPlanificacion(p, asig("Matematicas I"), arrastre);

        assertEquals(1, anio2.getPlanificaciones().size());
        assertSame(arrastre, anio2.getPlanificacion(0).getGrupo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPlanificacionConGrupoDeOtroAnioLanzaExcepcion() {
        Grupo otroAnio = new Grupo(5);
        anio2.crearPlanificacion(profe(), asig("Matematicas II"), otroAnio);
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPlanificacionConArrastreYAsignaturaIncompatibleLanzaExcepcion() {
        Arrastre arrastre = new Arrastre(2, "Programacion II");
        anio2.crearPlanificacion(profe(), asig("Matematicas II"), arrastre);
    }

    @Test(expected = IllegalArgumentException.class)
    public void modificarPlanificacionExternaLanzaExcepcion() {
        PlanificacionDocente externa = new PlanificacionDocente(
                profe(), asig("Matematicas II"), anio2.getGrupo(1));
        anio2.modificarPlanificacion(externa, profe(), asig("Matematicas II"), anio2.getGrupo(1));
    }

    @Test
    public void cambiarAsignaturaArrastreRenombra() {
        plan.agregarAsignatura("Fisica I", 1, 1, 64);
        anio2.agregarEstudiante(1, C1, "A", "Calle 1", "U", "MES", "Matematicas I", "");

        anio2.cambiarAsignaturaArrastre("Matematicas I", "Fisica I", 0);

        assertEquals("Fisica I", anio2.getArrastres().get(0).getAsignatura());
    }

    @Test
    public void estadisicasAsignaturaCuentaCursaron() {
        anio2.agregarEstudiante(1, C1, "Juan", "Calle 1", "U", "MES", "", "");
        anio2.agregarEvaluacion1raConvo(1, 0, 4, "Matematicas II");

        logica.EstadisticasAsignatura e = new logica.EstadisticasAsignatura();
        anio2.estadisicasAsignatura(e, "Matematicas II");

        assertEquals(1, e.getCursaron());
        assertEquals(0, e.getDesaprobados());
    }
}