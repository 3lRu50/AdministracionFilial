package pruebas;

import static org.junit.Assert.*;

import java.util.List;

import logica.Asignatura;
import logica.PlanEstudio;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PlanEstudioTestCase {

	private PlanEstudio plan;

	private void limpiarAsignaturas() {
		while (plan.hayAsignaturas()) {
			plan.eliminarAsignatura(0);
		}
	}

	@Before
	public void setUp() {
		plan = PlanEstudio.getInstancia();
		limpiarAsignaturas();
	}

	@After
	public void tearDown() {
		limpiarAsignaturas();
	}

	@Test
	public void singletonDevuelveSiempreLaMismaInstancia() {
		assertSame(plan, PlanEstudio.getInstancia());
		assertEquals("Plan de Estudio FCT", plan.getNombre());
		assertFalse(plan.hayAsignaturas());
	}

	@Test
	public void agregarConsultarYClonarAsignaturas() {
		plan.agregarAsignatura("Matemática I", 1, 1, 64);
		plan.agregarAsignatura("Programación I", 1, 2, 80);

		assertTrue(plan.hayAsignaturas());
		assertTrue(plan.existeAsignatura("Matemática I"));
		assertFalse(plan.existeAsignatura("Física I"));
		assertEquals(1, plan.getSemestre("Matemática I"));
		assertEquals(2, plan.getSemestre("Programación I"));
		assertEquals(0, plan.getSemestre("Inexistente"));

		List<Asignatura> copiaLista = plan.getAsignaturas();
		assertEquals(2, copiaLista.size());
		copiaLista.get(0).setNombre("NombreAlterado");
		assertTrue(plan.existeAsignatura("Matemática I"));
	}

	@Test(expected = IllegalArgumentException.class)
	public void agregarAsignaturaDuplicadaLanzaExcepcion() {
		plan.agregarAsignatura("Matemática I", 1, 1, 64);
		plan.agregarAsignatura("matemática i", 1, 1, 72);
	}

	@Test
	public void getAsignaturasAnioFiltraPorAnioYSemestre() {
		plan.agregarAsignatura("Matemática I", 1, 1, 64);
		plan.agregarAsignatura("Física I", 1, 1, 64);
		plan.agregarAsignatura("Programación I", 1, 2, 80);
		plan.agregarAsignatura("Redes", 5, 1, 64);

		List<String> primeroSem1 = plan.getAsignaturasAnio(1, 1);
		assertEquals(2, primeroSem1.size());
		assertTrue(primeroSem1.contains("Matemática I"));
		assertTrue(primeroSem1.contains("Física I"));

		List<String> primeroSem2 = plan.getAsignaturasAnio(1, 2);
		assertEquals(1, primeroSem2.size());
		assertTrue(primeroSem2.contains("Programación I"));
	}

	@Test
	public void modificarYEliminarAsignatura() {
		plan.agregarAsignatura("Matemática I", 1, 1, 64);
		Asignatura original = plan.obtenerAsignatura(0);

		plan.modificarAsignatura(original, "Matemática Básica", 1, 2, 70);
		assertTrue(plan.existeAsignatura("Matemática Básica"));
		assertFalse(plan.existeAsignatura("Matemática I"));
		assertEquals(2, plan.getSemestre("Matemática Básica"));
		assertEquals(70, plan.obtenerAsignatura(0).getHorasLect());

		Asignatura eliminada = plan.eliminarAsignatura(0);
		assertEquals("Matemática Básica", eliminada.getNombre());
		assertFalse(plan.hayAsignaturas());
	}

	@Test(expected = IllegalArgumentException.class)
	public void modificarAsignaturaConDatosDuplicadosLanzaExcepcion() {
		plan.agregarAsignatura("Matemática I", 1, 1, 64);
		plan.agregarAsignatura("Física I", 1, 1, 64);

		Asignatura fisica = plan.obtenerAsignatura(1);
		plan.modificarAsignatura(fisica, "Matemática I", 1, 1, 64);
	}
}