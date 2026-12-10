package pruebas;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import logica.CarnetIdentidad;

import org.junit.Test;

public class CarnetIdentidadTestCase {

    private static final DateTimeFormatter AAMMDD = DateTimeFormatter.ofPattern("yyMMdd");

    /**
     * Construye un carnet de 11 dígitos: yyMMdd + digitoSiglo + secuencia(4).
     * El dígito de siglo se interpreta así en la implementación:
     *   0-5 -> siglo 19 (19xx)
     *   6-8 -> siglo 20 (20xx)
     *   9   -> siglo 18 (18xx)
     */
    private String construirCarnet(LocalDate fechaNacimiento, int digitoSiglo, String secuencia) {
        return fechaNacimiento.format(AAMMDD) + digitoSiglo + secuencia;
    }

    // ---------- casos válidos ----------

    @Test
    public void carnetValidoSiglo20MayorDe16() {
        // 29/02/1996 (bisiesto), dígito 5 -> siglo 19 -> año 1996
        CarnetIdentidad ci = new CarnetIdentidad("96022950012");
        assertEquals("96022950012", ci.getCarnetIdentidad());
        assertEquals("96022950012", ci.toString());
        assertTrue(ci.equals("96022950012"));
    }

    @Test
    public void carnetValidoSiglo18() {
        // Dígito 9 -> siglo 18 -> año 1890. Persona con >16 años, pasa la validación.
        CarnetIdentidad ci = new CarnetIdentidad("90010190001");
        assertEquals("90010190001", ci.getCarnetIdentidad());
    }

    @Test
    public void carnetValidoSiglo21MayorDe16() {
        // 15/05/2005, dígito 6 -> siglo 20 -> año 2005
        CarnetIdentidad ci = new CarnetIdentidad("05051560012");
        assertEquals("05051560012", ci.getCarnetIdentidad());
    }

    @Test
    public void carnetExactamente16AniosHoyEsValido() {
        LocalDate hoy = LocalDate.now();
        LocalDate cumpleHoy16 = hoy.minusYears(16);
        int siglo = (cumpleHoy16.getYear() >= 2000) ? 6 : 0;
        String carnet = construirCarnet(cumpleHoy16, siglo, "0001");

        CarnetIdentidad ci = new CarnetIdentidad(carnet);
        assertEquals(carnet, ci.getCarnetIdentidad());
    }

    // ---------- casos inválidos ----------

    @Test(expected = IllegalArgumentException.class)
    public void carnetMenorDe16AniosLanzaExcepcion() {
        LocalDate hoy = LocalDate.now();
        LocalDate cumpleManana16 = hoy.minusYears(16).plusDays(1);
        int siglo = (cumpleManana16.getYear() >= 2000) ? 6 : 0;
        String carnet = construirCarnet(cumpleManana16, siglo, "0001");

        new CarnetIdentidad(carnet);
    }

    @Test(expected = IllegalArgumentException.class)
    public void carnetNullLanzaExcepcion() {
        new CarnetIdentidad(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void carnetVacioOEspaciosLanzaExcepcion() {
        new CarnetIdentidad("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void carnetLongitudIncorrectaLanzaExcepcion() {
        new CarnetIdentidad("9602296001"); // 10 dígitos
    }

    @Test(expected = IllegalArgumentException.class)
    public void carnetConLetrasLanzaExcepcion() {
        new CarnetIdentidad("9602296001A");
    }

    @Test(expected = IllegalArgumentException.class)
    public void fechaInvalidaEnCarnetLanzaExcepcion() {
        // 30 de febrero no existe
        new CarnetIdentidad("96023060001");
    }

    @Test(expected = IllegalArgumentException.class)
    public void anioBisiestoInvalidoEnCarnetLanzaExcepcion() {
        // 1995 no es bisiesto -> 29 de febrero inválido
        new CarnetIdentidad("95022960001");
    }

    // ---------- equals(String) ----------

    @Test
    public void equalsStringDevuelveFalseCuandoNoCoincide() {
        CarnetIdentidad ci = new CarnetIdentidad("96022950012");
        assertFalse(ci.equals("96022950099"));
    }

    @Test
    public void equalsStringConNullDevuelveFalse() {
        // CORREGIDO: la implementación es "carnet != null && carnet.equals(numero)",
        // por lo que con null devuelve false, NO lanza excepción.
        CarnetIdentidad ci = new CarnetIdentidad("96022950012");
        assertFalse(ci.equals((String) null));
    }
}