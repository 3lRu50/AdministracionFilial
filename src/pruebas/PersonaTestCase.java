package pruebas;

import static org.junit.Assert.*;

import org.junit.Test;

import logica.Persona;

public class PersonaTestCase {

    private static class PersonaDummy extends Persona {
        public PersonaDummy(String carnetId, String nombre, String direccion) {
            super(carnetId, nombre, direccion);
        }
    }

    private Persona nueva() {
        return new PersonaDummy("96022950012", "Juan Perez", "Calle 1");
    }

    @Test
    public void creacionValidaGuardaDatos() {
        Persona p = nueva();
        assertEquals("96022950012", p.getCarnetId());
        assertEquals("Juan Perez", p.getNombre());
        assertEquals("Calle 1", p.getDireccion());
    }

    @Test
    public void setNombreHaceTrimAntesDeAsignar() {
        Persona p = nueva();
        p.setNombre("  Maria Lopez  ");
        assertEquals("Maria Lopez", p.getNombre());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setNombreConNumerosLanzaExcepcion() { nueva().setNombre("Juan123"); }

    @Test(expected = IllegalArgumentException.class)
    public void setNombreConGuionLanzaExcepcion() { nueva().setNombre("Juan-Perez"); }

    @Test(expected = IllegalArgumentException.class)
    public void setNombreNullLanzaExcepcion() { nueva().setNombre(null); }

    @Test(expected = IllegalArgumentException.class)
    public void setNombreVacioLanzaExcepcion() { nueva().setNombre("   "); }

    @Test(expected = IllegalArgumentException.class)
    public void setDireccionNullLanzaExcepcion() { nueva().setDireccion(null); }

    @Test(expected = IllegalArgumentException.class)
    public void setDireccionVaciaLanzaExcepcion() { nueva().setDireccion("   "); }

    @Test
    public void setCarnetIdReemplazaConCarnetValido() {
        Persona p = nueva();
        p.setCarnetId("96022950012");
        assertEquals("96022950012", p.getCarnetId());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setCarnetIdInvalidoLanzaExcepcion() { nueva().setCarnetId("123"); }

    @Test
    public void carnetEsComparaCorrectamente() {
        Persona p = nueva();
        assertTrue(p.carnetEs("96022950012"));
        assertFalse(p.carnetEs("96022950099"));
        assertFalse(p.carnetEs(null));
    }
}