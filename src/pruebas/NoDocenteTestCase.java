package pruebas;

import static org.junit.Assert.*;

import org.junit.Test;

import enums.AreaLaboral;
import logica.NoDocente;

public class NoDocenteTestCase {

    private static final String CARNET = "96022950012";

    private NoDocente crear() {
        return new NoDocente(CARNET, "Rosa Martinez", "Calle 70", 800,
                AreaLaboral.SECRETARIA);
    }

    @Test
    public void creacionValidaGuardaTodosLosCampos() {
        NoDocente n = crear();
        assertEquals(CARNET, n.getCarnetId());
        assertEquals("Rosa Martinez", n.getNombre());
        assertEquals("Calle 70", n.getDireccion());
        assertEquals(800.0, n.getSalarioBase(), 0.0001);
        assertEquals(AreaLaboral.SECRETARIA, n.getAreaLaboral());
    }

    @Test
    public void calcularSalarioEsElSalarioBase() {
        assertEquals(800.0, crear().calcularSalario(), 0.0001);
    }

    @Test
    public void setAreaLaboralActualizaValor() {
        NoDocente n = crear();
        n.setAreaLaboral(AreaLaboral.BIBLIOTECA);
        assertEquals(AreaLaboral.BIBLIOTECA, n.getAreaLaboral());
    }

    @Test(expected = IllegalArgumentException.class)
    public void constructorConAreaNullLanzaExcepcion() {
        new NoDocente(CARNET, "Rosa", "Calle 1", 800, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void setAreaNullLanzaExcepcion() { crear().setAreaLaboral(null); }

    @Test
    public void cloneCreaCopiaIndependiente() {
        NoDocente original = new NoDocente(CARNET, "Rosa", "Calle 1", 800,
                AreaLaboral.LABORATORIO);
        NoDocente copia = original.clone();

        assertNotSame(original, copia);
        assertEquals(original.getCarnetId(), copia.getCarnetId());
        assertEquals(original.getSalarioBase(), copia.getSalarioBase(), 0.0001);
        assertEquals(original.getAreaLaboral(), copia.getAreaLaboral());

        copia.setNombre("Otro");
        assertEquals("Rosa", original.getNombre());
    }
}