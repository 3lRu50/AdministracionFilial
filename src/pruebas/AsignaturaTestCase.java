package pruebas;
import static org.junit.Assert.*;
import logica.Asignatura;
import org.junit.Test;

public class AsignaturaTestCase {

	@Test
	public void creacionValidaConCaracteresEspecialesYValoresFrontera() {
		Asignatura a1 = new Asignatura("Programación Orientada a Objetos 1 ñüÁÉÍÓÚ", 1, 1, 1);
		assertEquals("Programación Orientada a Objetos 1 ñüÁÉÍÓÚ", a1.getNombre());
		assertEquals(1, a1.getAnio());
		assertEquals(1, a1.getSemestre());
		assertEquals(1, a1.getHorasLect());

		Asignatura a2 = new Asignatura("Práctica Profesional", 6, 2, 200);
		assertEquals(6, a2.getAnio());
		assertEquals(2, a2.getSemestre());
		assertEquals(200, a2.getHorasLect());
	}

	@Test(expected = IllegalArgumentException.class)
	public void nombreNullLanzaExcepcion() {
		new Asignatura(null, 2, 1, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void nombreVacioLanzaExcepcion() {
		new Asignatura("   ", 2, 1, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void nombreConSimbolosNoPermitidosLanzaExcepcion() {
		new Asignatura("Matemática-I", 1, 1, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void anioMenorQueUnoLanzaExcepcion() {
		new Asignatura("Matemática I", 0, 1, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void anioMayorQueSeisLanzaExcepcion() {
		new Asignatura("Matemática I", 7, 1, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void semestreMenorQueUnoLanzaExcepcion() {
		new Asignatura("Matemática I", 1, 0, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void semestreMayorQueDosLanzaExcepcion() {
		new Asignatura("Matemática I", 1, 3, 64);
	}

	@Test(expected = IllegalArgumentException.class)
	public void horasMenorQueUnoLanzaExcepcion() {
		new Asignatura("Matemática I", 1, 1, 0);
	}

	@Test(expected = IllegalArgumentException.class)
	public void horasMayorQueDoscientasLanzaExcepcion() {
		new Asignatura("Matemática I", 1, 1, 201);
	}

	@Test
	public void equalsComparaNombreIgnorandoMayusculasAnioYSemestre() {
		Asignatura a1 = new Asignatura("Bases de Datos", 3, 2, 80);
		Asignatura a2 = new Asignatura("bases de datos", 3, 2, 64);
		Asignatura distintoSemestre = new Asignatura("Bases de Datos", 3, 1, 80);
		Asignatura distintoAnio = new Asignatura("Bases de Datos", 4, 2, 80);

		assertTrue(a1.equals(a1));
		assertTrue(a1.equals(a2));
		assertFalse(a1.equals(distintoSemestre));
		assertFalse(a1.equals(distintoAnio));
		assertFalse(a1.equals(null));
		assertFalse(a1.equals("Bases de Datos"));
	}

	@Test
	public void cloneCreaCopiaIndependienteConMismosDatos() {
		Asignatura original = new Asignatura("Redes", 5, 1, 64);
		Asignatura copia = original.clone();

		assertNotSame(original, copia);
		assertEquals(original, copia);
		assertEquals(original.getHorasLect(), copia.getHorasLect());

		copia.setNombre("Redes Avanzadas");
		assertEquals("Redes", original.getNombre());
	}
}
