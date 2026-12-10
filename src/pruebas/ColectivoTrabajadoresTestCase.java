package pruebas;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import enums.AreaLaboral;
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.ColectivoTrabajadores;
import logica.NoDocente;
import logica.Profesor;
import logica.Trabajador;

public class ColectivoTrabajadoresTestCase {

    private ColectivoTrabajadores colectivo;

    // Carnets válidos (fecha 29/02/1996 + dígito de siglo + secuencia)
    private static final String C1 = "96022950012";
    private static final String C2 = "96022940012";
    private static final String C3 = "96022930012";
    @Before
    public void setUp() { colectivo = new ColectivoTrabajadores(); }

    private void prof(String carnet, String nombre, double salario,
            CategoriaCientifica cc, CategoriaDocente cd, CargoConsejoDirectivo cargo) {
        colectivo.addProfesor(carnet, nombre, "Dir", salario, cc, cd, "U", "MES", cargo);
    }

    private void noDoc(String carnet, String nombre, double salario, AreaLaboral area) {
        colectivo.addNoDocente(carnet, nombre, "Dir", salario, area);
    }

    // ---------- add ----------

    @Test
    public void addProfesorYNoDocenteLosRegistra() {
        prof(C1, "P", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);
        noDoc(C2, "ND", 500, AreaLaboral.SECRETARIA);

        assertEquals(1, colectivo.getProfesores().size());
        assertEquals(1, colectivo.getNoDocentes().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void addProfesorConCargoYaOcupadoLanzaExcepcion() {
        prof(C1, "A", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
        prof(C2, "B", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
    }

    @Test
    public void variosProfesoresConNingunoSonPermitidos() {
        prof(C1, "A", 1000, CategoriaCientifica.MASTER,
                CategoriaDocente.ASISTENTE, CargoConsejoDirectivo.NINGUNO);
        prof(C2, "B", 1000, CategoriaCientifica.MASTER,
                CategoriaDocente.ASISTENTE, CargoConsejoDirectivo.NINGUNO);
        assertEquals(2, colectivo.getProfesores().size());
    }

    // ---------- carnetYaRegistrado ----------

    @Test
    public void carnetYaRegistradoDetectaTrabajadores() {
        prof(C1, "P", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);
        noDoc(C2, "ND", 500, AreaLaboral.SECRETARIA);

        assertTrue(colectivo.carnetYaRegistrado(C1));
        assertTrue(colectivo.carnetYaRegistrado(C2));
        assertFalse(colectivo.carnetYaRegistrado(C3));
    }

    // ---------- get / getPos ----------

    @Test
    public void getProfesorYNoDocentePorIndice() {
        prof(C1, "P", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);
        noDoc(C2, "ND", 500, AreaLaboral.SECRETARIA);

        assertEquals("P", colectivo.getProfesor(0).getNombre());
        assertEquals("ND", colectivo.getNoDocente(0).getNombre());
        assertEquals(0, colectivo.getPosProfesor(0));
        assertEquals(1, colectivo.getPosNoDocente(0)); // posición global en trabajadores
    }

    @Test(expected = IllegalArgumentException.class)
    public void getProfesorFueraDeRangoLanzaExcepcion() { colectivo.getProfesor(0); }

    @Test(expected = IllegalArgumentException.class)
    public void getNoDocenteFueraDeRangoLanzaExcepcion() { colectivo.getNoDocente(0); }

    // ---------- eliminar ----------

    @Test
    public void eliminarProfesorYNoDocente() {
        prof(C1, "P", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);
        noDoc(C2, "ND", 500, AreaLaboral.SECRETARIA);

        assertEquals("P", colectivo.eliminarProfesor(0));
        assertEquals(0, colectivo.getProfesores().size());
        colectivo.eliminarNoDocente(0);
        assertEquals(0, colectivo.getNoDocentes().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void eliminarProfesorFueraDeRangoLanzaExcepcion() {
        colectivo.eliminarProfesor(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void eliminarNoDocenteFueraDeRangoLanzaExcepcion() {
        colectivo.eliminarNoDocente(0);
    }

    // ---------- cargos ----------

    @Test
    public void hayDirectorYGetterDevuelvenNombre() {
        assertFalse(colectivo.hayDirector());
        prof(C1, "Dir", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
        assertTrue(colectivo.hayDirector());
        assertEquals("Dir", colectivo.getDirector());
    }

    @Test
    public void gettersDeCargoSinOcuparDevuelvenNoHay() {
        assertEquals("No hay", colectivo.getDirector());
        assertEquals("No hay", colectivo.getSubdirDocente());
        assertEquals("No hay", colectivo.getSubdirInvestigacionPosgrado());
        assertEquals("No hay", colectivo.getSubdirExtensionUniv());
        assertEquals("No hay", colectivo.getJefeLaboratorios());
    }

    @Test
    public void hayXDevuelveTrueSoloCuandoCorresponde() {
        prof(C1, "Dir", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);

        assertTrue(colectivo.hayDirector());
        assertFalse(colectivo.haySubirectorDocente());
        assertFalse(colectivo.haySubirectorInvestigacionPosg());
        assertFalse(colectivo.haySubirectorExtensionUniv());
        assertFalse(colectivo.hayJefeLaboratorio());
    }

    @Test
    public void getProfesoresSinCargoSoloIncluyeNinguno() {
        prof(C1, "Dir", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
        prof(C2, "SinCargo", 1000, CategoriaCientifica.MASTER,
                CategoriaDocente.ASISTENTE, CargoConsejoDirectivo.NINGUNO);

        ArrayList<String> sin = colectivo.getProfesoresSinCargo();
        assertEquals(1, sin.size());
        assertEquals("SinCargo", sin.get(0));
    }

    @Test
    public void cargoDisponibleFalseSiOcupado() {
        assertTrue(colectivo.cargoDisponible(CargoConsejoDirectivo.DIRECTOR));
        prof(C1, "Dir", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
        assertFalse(colectivo.cargoDisponible(CargoConsejoDirectivo.DIRECTOR));
        assertTrue(colectivo.cargoDisponible(CargoConsejoDirectivo.JEFE_LABORATORIO));
    }

    // ---------- totales (con fórmulas reales) ----------

    @Test
    public void totalesSeparanProfesYNoDocentes() {
        noDoc(C1, "ND uno", 500, AreaLaboral.SECRETARIA);
        noDoc(C2, "ND dos", 700, AreaLaboral.BIBLIOTECA);
        prof(C3, "P uno", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);

        double totalNoDoc = 1200.0;
        double totalProfe = 1000 + 380 + 540; // DOCTOR + PROFESOR_TITULAR

        assertEquals(totalNoDoc, colectivo.getTotalPagoNoDocentes(), 0.0001);
        assertEquals(totalProfe, colectivo.getTotalPagoProfesores(), 0.0001);
        assertEquals(totalNoDoc + totalProfe, colectivo.getTotalPagado(), 0.0001);
    }

    @Test
    public void totalesVaciosSonCero() {
        assertEquals(0.0, colectivo.getTotalPagado(), 0.0001);
        assertEquals(0.0, colectivo.getTotalPagoProfesores(), 0.0001);
        assertEquals(0.0, colectivo.getTotalPagoNoDocentes(), 0.0001);
    }

    // ---------- rankings ----------

    @Test
    public void profesoresMejorPagadosDevuelveAlDeMayorSalario() {
        prof(C1, "Pobre", 100, CategoriaCientifica.NINGUNA,
                CategoriaDocente.INSTRUCTOR, CargoConsejoDirectivo.NINGUNO);
        prof(C2, "Rico", 5000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.NINGUNO);

        ArrayList<String> mejores = colectivo.profesoresMejorPagados();
        assertEquals(1, mejores.size());
        assertEquals("Rico", mejores.get(0));
    }

    @Test
    public void profesoresMejorPagadosEmpateDevuelveVarios() {
        prof(C1, "A", 1000, CategoriaCientifica.NINGUNA,
                CategoriaDocente.INSTRUCTOR, CargoConsejoDirectivo.NINGUNO);
        prof(C2, "B", 1000, CategoriaCientifica.NINGUNA,
                CategoriaDocente.INSTRUCTOR, CargoConsejoDirectivo.NINGUNO);

        ArrayList<String> mejores = colectivo.profesoresMejorPagados();
        assertEquals(2, mejores.size());
        assertTrue(mejores.contains("A"));
        assertTrue(mejores.contains("B"));
    }

    @Test
    public void noDocentesMejorPagadosFunciona() {
        noDoc(C1, "ND uno", 500, AreaLaboral.SECRETARIA);
        noDoc(C2, "ND dos", 900, AreaLaboral.LABORATORIO);

        ArrayList<String> mejores = colectivo.noDocentesMejorPagados();
        assertEquals(1, mejores.size());
        assertEquals("ND dos", mejores.get(0));
    }

    @Test
    public void rankingsVaciosDevuelvenListaVacia() {
        assertTrue(colectivo.profesoresMejorPagados().isEmpty());
        assertTrue(colectivo.noDocentesMejorPagados().isEmpty());
        assertTrue(colectivo.trabajadoresMayorSalario().isEmpty());
    }

    @Test
    public void trabajadoresMayorSalarioMezclaTiposYClona() {
        noDoc(C1, "ND", 2000, AreaLaboral.SECRETARIA);
        prof(C2, "P", 100, CategoriaCientifica.NINGUNA,
                CategoriaDocente.INSTRUCTOR, CargoConsejoDirectivo.NINGUNO);

        ArrayList<Trabajador> mejores = colectivo.trabajadoresMayorSalario();
        assertEquals(1, mejores.size());
        assertEquals("ND", mejores.get(0).getNombre());

        // El clon no debe afectar al original
        mejores.get(0).setNombre("Mutado");
        assertEquals("ND", colectivo.getNoDocente(0).getNombre());
    }

    // ---------- cambiar ----------

    @Test
    public void cambiarNoDocenteActualizaDatos() {
        noDoc(C1, "Original", 500, AreaLaboral.SECRETARIA);
        NoDocente nd = colectivo.getNoDocente(0);

        colectivo.cambiarNoDocente(nd, C2, "Nuevo", "Dir2", 700, AreaLaboral.BIBLIOTECA);

        NoDocente act = colectivo.getNoDocente(0);
        assertEquals(C2, act.getCarnetId());
        assertEquals("Nuevo", act.getNombre());
        assertEquals("Dir2", act.getDireccion());
        assertEquals(700.0, act.getSalarioBase(), 0.0001);
        assertEquals(AreaLaboral.BIBLIOTECA, act.getAreaLaboral());
    }

    @Test(expected = IllegalArgumentException.class)
    public void cambiarNoDocenteInexistenteLanzaExcepcion() {
        NoDocente fantasma = new NoDocente(C1, "Fantasma", "Dir", 500,
                AreaLaboral.SECRETARIA);
        colectivo.cambiarNoDocente(fantasma, C2, "X", "Y", 100, AreaLaboral.BIBLIOTECA);
    }

    @Test
    public void cambiarProfesorActualizaDatos() {
        prof(C1, "Original", 1000, CategoriaCientifica.MASTER,
                CategoriaDocente.ASISTENTE, CargoConsejoDirectivo.NINGUNO);
        Profesor p = colectivo.getProfesor(0);

        colectivo.cambiarProfesor(p, C2, "Nuevo", "Dir2", 2000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "OtraU", "OTRO", CargoConsejoDirectivo.JEFE_LABORATORIO);

        Profesor act = colectivo.getProfesor(0);
        assertEquals("Nuevo", act.getNombre());
        assertEquals(C2, act.getCarnetId());
        assertEquals(2000.0, act.getSalarioBase(), 0.0001);
        assertEquals(CategoriaCientifica.DOCTOR, act.getCatCientifica());
        assertEquals(CategoriaDocente.PROFESOR_TITULAR, act.getCatDocente());
        assertEquals(CargoConsejoDirectivo.JEFE_LABORATORIO, act.getCargo());
        assertEquals("OtraU", act.getCentroLaboral());
        assertEquals("OTRO", act.getOrganismo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void cambiarProfesorInexistenteLanzaExcepcion() {
        Profesor fantasma = new Profesor(C1, "Fantasma", "Dir", 1000,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        colectivo.cambiarProfesor(fantasma, C2, "X", "Y", 2000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
    }

    @Test(expected = IllegalArgumentException.class)
    public void cambiarProfesorACargoYaOcupadoLanzaExcepcion() {
        prof(C1, "Dir", 1000, CategoriaCientifica.DOCTOR,
                CategoriaDocente.PROFESOR_TITULAR, CargoConsejoDirectivo.DIRECTOR);
        prof(C2, "Otro", 1000, CategoriaCientifica.MASTER,
                CategoriaDocente.ASISTENTE, CargoConsejoDirectivo.NINGUNO);
        Profesor otro = colectivo.getProfesor(1);

        colectivo.cambiarProfesor(otro, C2, "Otro", "Dir", 1000,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.DIRECTOR);
    }
}