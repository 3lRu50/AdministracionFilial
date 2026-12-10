package pruebas;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import logica.Arrastre;
import logica.Estudiante;
import logica.PlanEstudio;

public class ArrastresTestCase {

    private PlanEstudio plan;

    @Before
    public void setUp() {
        plan = PlanEstudio.getInstancia();
        limpiarPlan();
        plan.agregarAsignatura("Matematicas I", 1, 1, 64);
        plan.agregarAsignatura("Programacion I", 1, 2, 80);
    }

    @After
    public void tearDown() {
        limpiarPlan();
    }

    private void limpiarPlan() {
        while (plan.hayAsignaturas())
            plan.eliminarAsignatura(0);
    }

    private Estudiante est(String carnet) {
        return new Estudiante(carnet, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "Programacion I");
    }

    @Test
    public void creacionValidaGuardaAnioYAsignatura() {
        Arrastre a = new Arrastre(2, "Matematicas I");

        assertEquals(2, a.getAnio());
        assertEquals("Matematicas I", a.getAsignatura());
        assertTrue(a.getId().startsWith("IF-"));
        assertEquals(0, a.getCantEstudiantes());
    }

    @Test(expected = IllegalArgumentException.class)
    public void asignaturaInexistenteEnPlanLanzaExcepcion() {
        new Arrastre(2, "Fisica I");
    }

    @Test
    public void setAsignaturaValidaActualiza() {
        Arrastre a = new Arrastre(2, "Matematicas I");
        a.setAsignatura("Programacion I");
        assertEquals("Programacion I", a.getAsignatura());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setAsignaturaInexistenteLanzaExcepcion() {
        new Arrastre(2, "Matematicas I").setAsignatura("Fisica I");
    }

    @Test
    public void heredaComportamientoDeGrupo() {
        Arrastre a = new Arrastre(2, "Matematicas I");
        a.agregarEstudiante(est("80010100001"));

        assertEquals(1, a.getCantEstudiantes());
        assertTrue(a.existeId("80010100001"));
    }

    @Test
    public void eliminarArrastreEstudiantesLimpiaLosArrastresDelEstudiante() {
        Arrastre a = new Arrastre(2, "Matematicas I");
        a.agregarEstudiante(est("80010100001"));

        a.eliminarArrastreEstudiantes();

        Estudiante e = a.getEstudiante(0);
        assertEquals("", e.getArrastre1());
        assertEquals("Programacion I", e.getArrastre2());
    }

    @Test
    public void estadisticasAsignaturaArrastresCuentaCursaronYDesaprobados() {
        Arrastre a = new Arrastre(2, "Matematicas I");

        // Estudiante 1: aprobado
        Estudiante e1 = new Estudiante("80010100001", "A", "Calle 1", "U", "MES", "", "");
        e1.agregarEvaluacion1raConvo("Matematicas I", 4);
        a.agregarEstudiante(e1);

        // Estudiante 2: desaprobado (mundialista)
        Estudiante e2 = new Estudiante("81020200002", "B", "Calle 2", "U", "MES", "", "");
        e2.agregarEvaluacion2daConvo("Matematicas I", 2, 2);
        a.agregarEstudiante(e2);

        // Estudiante 3: no evaluado (no debe contar)
        Estudiante e3 = new Estudiante("82030300003", "C", "Calle 3", "U", "MES", "", "");
        a.agregarEstudiante(e3);

        logica.EstadisticasAsignatura stats = new logica.EstadisticasAsignatura();
        a.estadisticasAsignaturaArrastres(stats, "Matematicas I");

        assertEquals(2, stats.getCursaron());
        assertEquals(1, stats.getDesaprobados());
        assertEquals(50.0, stats.getPorcentaje(), 0.0001);
    }
}