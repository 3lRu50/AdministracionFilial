package pruebas;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import logica.Estudiante;
import logica.Evaluacion;
import logica.Grupo;

public class GrupoTestCase {

    private Grupo grupo;
    private static final String C1 = "80010100001";
    private static final String C2 = "81020200002";

    @Before
    public void setUp() {
        grupo = new Grupo(1);
    }

    private Estudiante est(String carnet, String nombre) {
        return new Estudiante(carnet, nombre, "Calle 1", "U", "MES", "", "");
    }

    // ---------- creación e id ----------

    @Test
    public void creacionValidaGuardaAnioYIdConPrefijo() {
        assertEquals(1, grupo.getAnio());
        assertNotNull(grupo.getId());
        assertTrue(grupo.getId().startsWith("IF-"));
        assertEquals(0, grupo.getCantEstudiantes());
    }

    @Test
    public void idsSonUnicosEntreGrupos() {
        Grupo g1 = new Grupo(1);
        Grupo g2 = new Grupo(1);
        assertNotEquals(g1.getId(), g2.getId());
    }

    @Test(expected = IllegalArgumentException.class)
    public void anioCeroLanzaExcepcion() {
        new Grupo(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void anioSieteLanzaExcepcion() {
        new Grupo(7);
    }

    @Test
    public void setAnioValidoActualiza() {
        grupo.setAnio(5);
        assertEquals(5, grupo.getAnio());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setAnioInvalidoLanzaExcepcion() {
        grupo.setAnio(0);
    }

    // ---------- agregar / get estudiantes ----------

    @Test
    public void agregarEstudianteIncrementaCantidad() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        assertEquals(1, grupo.getCantEstudiantes());
    }

    @Test
    public void getEstudianteDevuelveClonNoReferencia() {
        grupo.agregarEstudiante(est(C1, "Juan"));

        Estudiante clon = grupo.getEstudiante(0);
        Estudiante real = grupo.getEstudianteReal(0);

        assertNotSame(clon, real);
        assertEquals(real.getCarnetId(), clon.getCarnetId());

        clon.setNombre("Mutado");
        assertEquals("Juan", grupo.getNombreEstudiante(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void getEstudianteEnGrupoVacioLanzaExcepcion() {
        grupo.getEstudiante(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getEstudianteFueraDeRangoLanzaExcepcion() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.getEstudiante(1);
    }

    @Test
    public void getEstudiantesDevuelveClones() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        ArrayList<Estudiante> lista = grupo.getEstudiantes();

        assertEquals(1, lista.size());
        lista.get(0).setNombre("Mutado");
        assertEquals("Juan", grupo.getNombreEstudiante(0));
    }

    @Test
    public void getNombreEstudianteDevuelveNombreCorrecto() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        assertEquals("Juan", grupo.getNombreEstudiante(0));
    }

    @Test
    public void getNombreEstudiantesDevuelveTodos() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEstudiante(est(C2, "Maria"));

        ArrayList<String> nombres = grupo.getNombreEstudiantes();
        assertEquals(2, nombres.size());
        assertTrue(nombres.contains("Juan"));
        assertTrue(nombres.contains("Maria"));
    }

    // ---------- existeId / getPosEstudiante ----------

    @Test
    public void existeIdDetectaCorrectamente() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        assertTrue(grupo.existeId(C1));
        assertFalse(grupo.existeId(C2));
    }

    @Test
    public void getPosEstudianteDevuelveIndiceOMenosUno() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEstudiante(est(C2, "Maria"));

        assertEquals(0, grupo.getPosEstudiante(C1));
        assertEquals(1, grupo.getPosEstudiante(C2));
        assertEquals(-1, grupo.getPosEstudiante("99999999999"));
    }

    // ---------- eliminar ----------

    @Test
    public void eliminarPorPosicionDevuelveEstudianteEliminado() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        Estudiante eliminado = grupo.eliminarEstudiante(0);

        assertEquals("Juan", eliminado.getNombre());
        assertEquals(0, grupo.getCantEstudiantes());
    }

    @Test
    public void eliminarPorIdFunciona() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEstudiante(est(C2, "Maria"));

        grupo.eliminarEstudiante(C1);
        assertEquals(1, grupo.getCantEstudiantes());
        assertEquals("Maria", grupo.getNombreEstudiante(0));
    }

    @Test
    public void eliminarPorIdInexistenteNoHaceNada() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.eliminarEstudiante("99999999999");
        assertEquals(1, grupo.getCantEstudiantes());
    }

    // ---------- evaluaciones ----------

    @Test
    public void agregarEvaluacion1raConvoDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "Programacion I");

        ArrayList<Evaluacion> evs = grupo.getEvaluacionesEstudiante(0);
        assertEquals(1, evs.size());
        assertEquals(4, evs.get(0).getNota1());
    }

    @Test
    public void agregarEvaluacion2daConvoDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion2daConvo(0, 2, 4, "Programacion I");

        Evaluacion ev = grupo.getEvaluacionesEstudiante(0).get(0);
        assertEquals(2, ev.getNota1());
        assertEquals(4, ev.getNota2());
    }

    @Test
    public void agregarEvaluacionAbonadaDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacionAbonada(0, "Programacion I");

        assertTrue(grupo.getEvaluacionesEstudiante(0).get(0).isAbonado());
    }

    @Test
    public void eliminarEvaluacionFunciona() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "A");
        grupo.agregarEvaluacion1raConvo(0, 5, "B");

        grupo.eliminarEvaluacion(0, 0);
        assertEquals(1, grupo.getEvaluacionesEstudiante(0).size());
    }

    @Test
    public void eliminarEvaluacionesAsignaturaEliminaTodasLasCoincidencias() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEstudiante(est(C2, "Maria"));
        grupo.agregarEvaluacion1raConvo(0, 4, "A");
        grupo.agregarEvaluacion1raConvo(1, 5, "A");

        grupo.eliminarEvaluacionesAsignatura("A");
        assertEquals(0, grupo.getEvaluacionesEstudiante(0).size());
        assertEquals(0, grupo.getEvaluacionesEstudiante(1).size());
    }

    @Test
    public void cambiarEvaluacionesAsignaturaRenombra() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "Vieja");

        grupo.cambiarEvaluacionesAsignatura("Vieja", "Nueva");
        assertEquals("Nueva", grupo.getEvaluacionesEstudiante(0).get(0).getAsignatura());
    }

    // ---------- reportes de asignaturas ----------

    @Test
    public void getAsignaturasAprobadas1raConvoDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "A");
        grupo.agregarEvaluacion2daConvo(0, 2, 2, "B");

        ArrayList<String> aprobadas = grupo.getAsignaturasAprobadas1raConvo(0);
        assertEquals(1, aprobadas.size());
        assertTrue(aprobadas.contains("A"));
    }

    @Test
    public void getAsignaturasAEvaluarDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "A");

        ArrayList<String> pendientes = new ArrayList<>();
        pendientes.add("A");
        pendientes.add("B");

        ArrayList<String> resultado = grupo.getAsignaturasAEvaluar(0, pendientes);
        assertEquals(1, resultado.size());
        assertEquals("B", resultado.get(0));
    }

    // ---------- modificar estudiante ----------

    @Test
    public void modificarEstudianteActualizaCampos() {
        grupo.agregarEstudiante(est(C1, "Juan"));

        grupo.modificarEstudiante(0, C2, "Maria", "Calle 2", "UCI", "MINCOM",
                "Matematicas I", "Programacion I");

        Estudiante e = grupo.getEstudiante(0);
        assertEquals(C2, e.getCarnetId());
        assertEquals("Maria", e.getNombre());
        assertEquals("Calle 2", e.getDireccion());
        assertEquals("UCI", e.getCentroLaboral());
        assertEquals("MINCOM", e.getOrganismo());
        assertEquals("Matematicas I", e.getArrastre1());
        assertEquals("Programacion I", e.getArrastre2());
    }

    // ---------- modificar evaluacion ----------

    @Test
    public void modificarEvaluacionDelegaEnEstudiante() {
        grupo.agregarEstudiante(est(C1, "Juan"));
        grupo.agregarEvaluacion1raConvo(0, 4, "Programacion I");

        grupo.modificarEvaluacion(0, "Programacion I", "Programacion I", 2, 4, false);

        Evaluacion ev = grupo.getEvaluacionesEstudiante(0).get(0);
        assertEquals(2, ev.getNota1());
        assertEquals(4, ev.getNota2());
    }

    // ---------- quitarArrastreEstudiantes ----------

    @Test
    public void quitarArrastreEstudiantesLimpiaCoincidencias() {
        grupo.agregarEstudiante(new Estudiante(C1, "Juan", "Calle 1", "U", "MES",
                "Matematicas I", "Programacion I"));

        grupo.quitarArrastreEstudiantes("Matematicas I");

        Estudiante e = grupo.getEstudiante(0);
        assertEquals("", e.getArrastre1());
        assertEquals("Programacion I", e.getArrastre2());
    }
}