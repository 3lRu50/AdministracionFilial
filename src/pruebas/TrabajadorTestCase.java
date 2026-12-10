package pruebas;

import static org.junit.Assert.*;

import org.junit.Test;

import logica.Trabajador;

public class TrabajadorTestCase {

    private static class TrabajadorDummy extends Trabajador {
        public TrabajadorDummy(String c, String n, String d, double s) {
            super(c, n, d, s);
        }
        @Override public Trabajador clone() {
            return new TrabajadorDummy(getCarnetId(), getNombre(), getDireccion(), getSalarioBase());
        }
    }

    private Trabajador nuevo(double salario) {
        return new TrabajadorDummy("96022950012", "Ana", "Calle 1", salario);
    }

    @Test
    public void creacionValidaGuardaSalario() {
        Trabajador t = nuevo(1000);
        assertEquals(1000.0, t.getSalarioBase(), 0.0001);
        assertEquals(1000.0, t.calcularSalario(), 0.0001);
    }

    @Test
    public void setSalarioBaseActualizaValor() {
        Trabajador t = nuevo(1000);
        t.setSalarioBase(2500);
        assertEquals(2500.0, t.getSalarioBase(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void salarioCeroLanzaExcepcion() { nuevo(0); }

    @Test(expected = IllegalArgumentException.class)
    public void salarioNegativoLanzaExcepcion() { nuevo(-1); }

    @Test(expected = IllegalArgumentException.class)
    public void setSalarioBaseCeroLanzaExcepcion() { nuevo(1000).setSalarioBase(0); }

    @Test
    public void cloneCreaCopiaIndependiente() {
        Trabajador original = nuevo(1000);
        Trabajador copia = original.clone();
        assertNotSame(original, copia);
        assertEquals(original.getCarnetId(), copia.getCarnetId());
        assertEquals(original.getSalarioBase(), copia.getSalarioBase(), 0.0001);
        copia.setSalarioBase(2000);
        assertEquals(1000.0, original.getSalarioBase(), 0.0001);
    }
}