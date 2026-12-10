package pruebas;

import static org.junit.Assert.*;

import org.junit.Test;

import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.Profesor;

public class ProfesorTestCase {

    private static final String CARNET = "96022950012";

    private Profesor crear(CargoConsejoDirectivo cargo) {
        return new Profesor(CARNET, "Roberto Alvarez", "Calle 101", 1250,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_AUXILIAR,
                "Universidad", "MES", cargo);
    }

    @Test
    public void creacionValidaGuardaTodosLosCampos() {
        Profesor p = crear(CargoConsejoDirectivo.NINGUNO);
        assertEquals(CARNET, p.getCarnetId());
        assertEquals("Roberto Alvarez", p.getNombre());
        assertEquals("Calle 101", p.getDireccion());
        assertEquals(1250.0, p.getSalarioBase(), 0.0001);
        assertEquals(CategoriaCientifica.DOCTOR, p.getCatCientifica());
        assertEquals(CategoriaDocente.PROFESOR_AUXILIAR, p.getCatDocente());
        assertEquals("Universidad", p.getCentroLaboral());
        assertEquals("MES", p.getOrganismo());
        assertEquals(CargoConsejoDirectivo.NINGUNO, p.getCargo());
    }

    @Test
    public void calcularSalarioSumaSalarioBaseYCategorias() {
        Profesor p = crear(CargoConsejoDirectivo.NINGUNO);
        double esperado = 1250
                + CategoriaCientifica.DOCTOR.getPago()          // 380
                + CategoriaDocente.PROFESOR_AUXILIAR.getPago(); // 300
        assertEquals(esperado, p.calcularSalario(), 0.0001);
        // Comprobación explícita: el cargo NO añade pago
        assertEquals(1250 + 380 + 300, p.calcularSalario(), 0.0001);
    }

    @Test
    public void calcularSalarioIgnoraCargo() {
        Profesor sin = crear(CargoConsejoDirectivo.NINGUNO);
        Profesor dir = crear(CargoConsejoDirectivo.DIRECTOR);
        assertEquals(sin.calcularSalario(), dir.calcularSalario(), 0.0001);
    }

    @Test
    public void isCargoDetectaCoincidencia() {
        Profesor p = crear(CargoConsejoDirectivo.DIRECTOR);
        assertTrue(p.isCargo(CargoConsejoDirectivo.DIRECTOR));
        assertFalse(p.isCargo(CargoConsejoDirectivo.SUBDIRECTOR_DOCENTE));
        assertFalse(p.isCargo(null));
    }

    @Test
    public void isSinCargoSoloConNinguno() {
        assertTrue(crear(CargoConsejoDirectivo.NINGUNO).isSinCargo());
        assertFalse(crear(CargoConsejoDirectivo.DIRECTOR).isSinCargo());
    }

    @Test
    public void predicadosDeCargoSonExcluyentes() {
        Profesor p = crear(CargoConsejoDirectivo.DIRECTOR);
        assertTrue(p.isDirector());
        assertFalse(p.isSubdirectorDocente());
        assertFalse(p.isSubirectorInvestigacionPosgrado());
        assertFalse(p.isSubirectorExtensionUniv());
        assertFalse(p.isJefeLaboratorio());
    }

    @Test
    public void cadaPredicadoCoincideConSuCargo() {
        assertTrue(crear(CargoConsejoDirectivo.SUBDIRECTOR_DOCENTE).isSubdirectorDocente());
        assertTrue(crear(CargoConsejoDirectivo.SUBDIRECTOR_INVESTIGACION_POSGRADO)
                .isSubirectorInvestigacionPosgrado());
        assertTrue(crear(CargoConsejoDirectivo.SUBDIRECTOR_EXTENSION_UNIVERSITARIA)
                .isSubirectorExtensionUniv());
        assertTrue(crear(CargoConsejoDirectivo.JEFE_LABORATORIO).isJefeLaboratorio());
    }

    @Test
    public void settersActualizanCategoriasCargoYCentro() {
        Profesor p = crear(CargoConsejoDirectivo.NINGUNO);
        p.setCatCientifica(CategoriaCientifica.MASTER);
        p.setCatDocente(CategoriaDocente.PROFESOR_TITULAR);
        p.setCargo(CargoConsejoDirectivo.JEFE_LABORATORIO);
        p.setCentroLaboral("UCI");
        p.setOrganismo("MINCOM");

        assertEquals(CategoriaCientifica.MASTER, p.getCatCientifica());
        assertEquals(CategoriaDocente.PROFESOR_TITULAR, p.getCatDocente());
        assertEquals(CargoConsejoDirectivo.JEFE_LABORATORIO, p.getCargo());
        assertEquals("UCI", p.getCentroLaboral());
        assertEquals("MINCOM", p.getOrganismo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setCatCientificaNullLanzaExcepcion() {
        crear(CargoConsejoDirectivo.NINGUNO).setCatCientifica(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void setCatDocenteNullLanzaExcepcion() {
        crear(CargoConsejoDirectivo.NINGUNO).setCatDocente(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void setCargoNullLanzaExcepcion() {
        crear(CargoConsejoDirectivo.NINGUNO).setCargo(null);
    }

    @Test
    public void cloneCreaCopiaIndependiente() {
        Profesor original = crear(CargoConsejoDirectivo.DIRECTOR);
        Profesor copia = original.clone();

        assertNotSame(original, copia);
        assertEquals(original.getCarnetId(), copia.getCarnetId());
        assertEquals(original.getNombre(), copia.getNombre());
        assertEquals(original.getCatCientifica(), copia.getCatCientifica());
        assertEquals(original.getCatDocente(), copia.getCatDocente());
        assertEquals(original.getCargo(), copia.getCargo());
        assertEquals(original.getCentroLaboral(), copia.getCentroLaboral());
        assertEquals(original.getOrganismo(), copia.getOrganismo());
        assertEquals(original.calcularSalario(), copia.calcularSalario(), 0.0001);

        copia.setNombre("Otro");
        assertEquals("Roberto Alvarez", original.getNombre());
    }
}