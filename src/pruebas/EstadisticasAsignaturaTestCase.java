package pruebas;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import logica.EstadisticasAsignatura;

public class EstadisticasAsignaturaTestCase {

	private EstadisticasAsignatura estadisticas;

	@Before
	public void setUp() {
		estadisticas = new EstadisticasAsignatura();
	}

	@Test
	public void estadoInicialEsCero() {
		assertEquals(0, estadisticas.getCursaron());
		assertEquals(0, estadisticas.getDesaprobados());
		assertEquals(0.0, estadisticas.getPorcentaje(), 0.0001);
	}

	@Test
	public void sumarCursaronYDesaprobadosAcumulaCorrectamente() {
		estadisticas.sumarCursaron(10);
		estadisticas.sumarCursaron(5);
		estadisticas.sumarDesaprobados(2);
		estadisticas.sumarDesaprobados(1);

		assertEquals(15, estadisticas.getCursaron());
		assertEquals(3, estadisticas.getDesaprobados());
		assertEquals(20.0, estadisticas.getPorcentaje(), 0.0001);
	}

	@Test
	public void porcentajeCuandoTodosApruebanEsCero() {
		estadisticas.sumarCursaron(12);
		assertEquals(0.0, estadisticas.getPorcentaje(), 0.0001);
	}

	@Test
	public void porcentajeCuandoTodosDesapruebanEsCien() {
		estadisticas.sumarCursaron(8);
		estadisticas.sumarDesaprobados(8);
		assertEquals(100.0, estadisticas.getPorcentaje(), 0.0001);
	}
}