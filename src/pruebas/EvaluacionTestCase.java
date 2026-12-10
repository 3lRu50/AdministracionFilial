package pruebas;
import static org.junit.Assert.*;
import logica.Evaluacion;

import org.junit.Test;

public class EvaluacionTestCase {

	@Test
	public void evaluacionPrimeraConvocatoriaAprobada() {
		Evaluacion ev = new Evaluacion("Programación I", 4);

		assertEquals("Programación I", ev.getAsignatura());
		assertEquals(4, ev.getNota1());
		assertEquals(0, ev.getNota2());
		assertEquals(4, ev.getNotaFinal());
		assertFalse(ev.isAbonado());
		assertTrue(ev.isAprobadoPF());
		assertFalse(ev.isAprobadoRe());
		assertFalse(ev.fueSubirNotas());
		assertFalse(ev.isMundialista());
		assertTrue(ev.isAprobado());
	}

	@Test(expected = IllegalArgumentException.class)
	public void primeraConvocatoriaConNotaMenorQueTresLanzaExcepcion() {
		new Evaluacion("Programación I", 2);
	}

	@Test(expected = IllegalArgumentException.class)
	public void primeraConvocatoriaConNotaMayorQueCincoLanzaExcepcion() {
		new Evaluacion("Programación I", 6);
	}

	@Test
	public void evaluacionSegundaConvocatoriaAprobadaEnRevalorizacion() {
		Evaluacion ev = new Evaluacion("Matemática I", 2, 4);

		assertEquals("Matemática I", ev.getAsignatura());
		assertEquals(2, ev.getNota1());
		assertEquals(4, ev.getNota2());
		assertEquals(4, ev.getNotaFinal());
		assertFalse(ev.isAbonado());
		assertFalse(ev.isAprobadoPF());
		assertTrue(ev.isAprobadoRe());
		assertFalse(ev.fueSubirNotas());
		assertFalse(ev.isMundialista());
		assertTrue(ev.isAprobado());
	}

	@Test
	public void evaluacionSegundaConvocatoriaMundialista() {
		Evaluacion ev = new Evaluacion("Matemática I", 2, 2);

		assertEquals(2, ev.getNotaFinal());
		assertFalse(ev.isAprobadoPF());
		assertFalse(ev.isAprobadoRe());
		assertFalse(ev.fueSubirNotas());
		assertTrue(ev.isMundialista());
		assertFalse(ev.isAprobado());
	}

	@Test
	public void evaluacionSubirNotasCuandoApruebaPFYTieneNota2() {
		Evaluacion ev = new Evaluacion("Programación I", 3, 5);

		assertTrue(ev.isAprobadoPF());
		assertTrue(ev.isAprobadoRe());
		assertTrue(ev.fueSubirNotas());
		assertFalse(ev.isMundialista());
		assertTrue(ev.isAprobado());
		assertEquals(3, ev.getNotaFinal());
	}

	@Test(expected = IllegalArgumentException.class)
	public void segundaConvocatoriaConPruebaFinalCincoLanzaExcepcion() {
		new Evaluacion("Matemática I", 5, 4);
	}

	@Test(expected = IllegalArgumentException.class)
	public void segundaConvocatoriaConRevalorizacionInvalidaLanzaExcepcion() {
		new Evaluacion("Matemática I", 3, 6);
	}

	@Test
	public void evaluacionAbonadaTieneNotaCincoYEstaAprobada() {
		Evaluacion ev = new Evaluacion("Inglés Técnico");

		assertEquals("Inglés Técnico", ev.getAsignatura());
		assertTrue(ev.isAbonado());
		assertEquals(5, ev.getNota1());
		assertEquals(0, ev.getNota2());
		assertEquals(5, ev.getNotaFinal());
		assertTrue(ev.isAprobado());
		assertFalse(ev.isMundialista());
	}

	@Test
	public void cloneCreaCopiaIndependiente() {
		Evaluacion original = new Evaluacion("Física I", 2, 3);
		Evaluacion copia = original.clone();

		assertNotSame(original, copia);
		assertEquals(original.getAsignatura(), copia.getAsignatura());
		assertEquals(original.getNota1(), copia.getNota1());
		assertEquals(original.getNota2(), copia.getNota2());
		assertEquals(original.isAbonado(), copia.isAbonado());

		copia.setAsignatura("Física II");
		assertEquals("Física I", original.getAsignatura());
	}

	@Test
	public void modificarEvaluacionCambiaAAbonadaYASegundaConvocatoria() {
		Evaluacion ev = new Evaluacion("Programación I", 4);

		ev.modificarEvaluacion("Programación I", 0, 0, true);
		assertTrue(ev.isAbonado());
		assertEquals(5, ev.getNota1());
		assertEquals(0, ev.getNota2());

		ev.modificarEvaluacion("Programación I", 2, 4, false);
		assertFalse(ev.isAbonado());
		assertEquals(2, ev.getNota1());
		assertEquals(4, ev.getNota2());
	}

	@Test(expected = IllegalArgumentException.class)
	public void modificarEvaluacionConAsignaturaVaciaLanzaExcepcion() {
		Evaluacion ev = new Evaluacion("Programación I", 4);
		ev.modificarEvaluacion("  ", 5, 0, false);
	}
}