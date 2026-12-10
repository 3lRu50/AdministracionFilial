package pruebas;
import static org.junit.Assert.*;
import logica.CentroLaboral;

import org.junit.Test;

public class CentroLaboralTestCase {

	@Test
	public void creacionYGettersValidos() {
		CentroLaboral centro = new CentroLaboral("CUJAE", "MES");

		assertEquals("CUJAE", centro.getCentroLaboral());
		assertEquals("MES", centro.getOrganismo());
	}

	@Test
	public void settersActualizanValoresValidos() {
		CentroLaboral centro = new CentroLaboral("CUJAE", "MES");

		centro.setCentroLaboral("UCI");
		centro.setOrganismo("MINCOM");

		assertEquals("UCI", centro.getCentroLaboral());
		assertEquals("MINCOM", centro.getOrganismo());
	}

	@Test(expected = IllegalArgumentException.class)
	public void constructorConCentroLaboralNullLanzaExcepcion() {
		new CentroLaboral(null, "MES");
	}

	@Test(expected = IllegalArgumentException.class)
	public void constructorConCentroLaboralVacioLanzaExcepcion() {
		new CentroLaboral("   ", "MES");
	}

	@Test(expected = IllegalArgumentException.class)
	public void constructorConOrganismoNullLanzaExcepcion() {
		new CentroLaboral("CUJAE", null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void constructorConOrganismoVacioLanzaExcepcion() {
		new CentroLaboral("CUJAE", "");
	}

	@Test(expected = IllegalArgumentException.class)
	public void setCentroLaboralInvalidoLanzaExcepcion() {
		CentroLaboral centro = new CentroLaboral("CUJAE", "MES");
		centro.setCentroLaboral("  ");
	}

	@Test(expected = IllegalArgumentException.class)
	public void setOrganismoInvalidoLanzaExcepcion() {
		CentroLaboral centro = new CentroLaboral("CUJAE", "MES");
		centro.setOrganismo(null);
	}
}
