package pruebas;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Test;

import logica.Estudiante;
import logica.Evaluacion;

public class EstudianteTestCase {

    private static final String CARNET = "80010100001";

    private Estudiante crear() {
        return new Estudiante(CARNET, "Juan Perez", "Calle 1",
                "Universidad", "MES", "", "");
    }

    private Estudiante crearConArrastres(String a1, String a2) {
        return new Estudiante(CARNET, "Juan Perez", "Calle 1",
                "Universidad", "MES", a1, a2);
    }

    // ---------- creación ----------

    @Test
    public void creacionValidaGuardaDatos() {
        Estudiante e = crear();
        assertEquals(CARNET, e.getCarnetId());
        assertEquals("Juan Perez", e.getNombre());
        assertEquals("Calle 1", e.getDireccion());
        assertEquals("Universidad", e.getCentroLaboral());
        assertEquals("MES", e.getOrganismo());
        assertEquals("", e.getArrastre1());
        assertEquals("", e.getArrastre2());
    }

    @Test
    public void arrastresNullSeConviertenEnCadenaVacia() {
        Estudiante e = crearConArrastres(null, null);
        assertEquals("", e.getArrastre1());
        assertEquals("", e.getArrastre2());
    }

    @Test
    public void arrastresConEspaciosSeConviertenEnCadenaVacia() {
        Estudiante e = crearConArrastres("   ", "   ");
        assertEquals("", e.getArrastre1());
        assertEquals("", e.getArrastre2());
    }

    @Test
    public void arrastresValidosSeGuardan() {
        Estudiante e = crearConArrastres("Matematicas I", "Programacion I");
        assertEquals("Matematicas I", e.getArrastre1());
        assertEquals("Programacion I", e.getArrastre2());
    }

    @Test
    public void getArrastresDevuelveSoloLosNoVacios() {
        assertEquals(0, crear().getArrastres().size());
        assertEquals(1, crearConArrastres("Matematicas I", "").getArrastres().size());
        assertEquals(2, crearConArrastres("Matematicas I", "Programacion I").getArrastres().size());
    }

    // ---------- centro laboral ----------

    @Test
    public void settersDeCentroLaboralYOrganismoFuncionan() {
        Estudiante e = crear();
        e.setCentroLaboral("UCI");
        e.setOrganismo("MINCOM");
        assertEquals("UCI", e.getCentroLaboral());
        assertEquals("MINCOM", e.getOrganismo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void setCentroLaboralVacioLanzaExcepcion() {
        crear().setCentroLaboral("   ");
    }

    // ---------- evaluaciones ----------

    @Test
    public void agregarEvaluacion1raConvoGuardaNota() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);

        assertTrue(e.asignaturaEvaluada("Programacion I"));
        assertEquals(1, e.getEvaluaciones().size());
        Evaluacion ev = e.getEvaluacion(0);
        assertEquals(4, ev.getNota1());
        assertEquals(0, ev.getNota2());
    }

    @Test
    public void agregarEvaluacion2daConvoGuardaNotas() {
        Estudiante e = crear();
        e.agregarEvaluacion2daConvo("Programacion I", 2, 4);

        Evaluacion ev = e.getEvaluacion(0);
        assertEquals(2, ev.getNota1());
        assertEquals(4, ev.getNota2());
    }

    @Test
    public void agregarEvaluacionAbonadaGuardaComoAbonada() {
        Estudiante e = crear();
        e.agregarEvaluacionAbonada("Programacion I");

        Evaluacion ev = e.getEvaluacion(0);
        assertTrue(ev.isAbonado());
        assertEquals(5, ev.getNota1());
    }

    @Test(expected = IllegalArgumentException.class)
    public void agregarEvaluacionDuplicadaLanzaExcepcion() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);
        e.agregarEvaluacion1raConvo("Programacion I", 5);
    }

    @Test
    public void asignaturaEvaluadaEsCaseInsensitive() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);
        assertTrue(e.asignaturaEvaluada("programacion i"));
        assertFalse(e.asignaturaEvaluada("Matematicas I"));
    }

    // ---------- reportes de aprobadas ----------

    @Test
    public void getAprobadasIncluyeSoloAprobadas() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Aprobada", 4);
        e.agregarEvaluacion2daConvo("Mundialista", 2, 2);

        ArrayList<String> aprobadas = e.getAprobadas();
        assertEquals(1, aprobadas.size());
        assertTrue(aprobadas.contains("Aprobada"));
    }

    @Test
    public void getAprobadas1raY2daConvoSeparanCorrectamente() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("PF", 4);        // aprobada en PF
        e.agregarEvaluacion2daConvo("Re", 2, 4);     // aprobada en Re

        assertTrue(e.getAsignaturasAprobadas1raConvo().contains("PF"));
        assertFalse(e.getAsignaturasAprobadas1raConvo().contains("Re"));
        assertTrue(e.getAsignaturasAprobadas2daConvo().contains("Re"));
        assertFalse(e.getAsignaturasAprobadas2daConvo().contains("PF"));
    }

    @Test
    public void getAbonadasYGetMundialesFuncionan() {
        Estudiante e = crear();
        e.agregarEvaluacionAbonada("Abonada");
        e.agregarEvaluacion2daConvo("Mundial", 2, 2);

        assertTrue(e.getAsignaturasAbonadas().contains("Abonada"));
        assertTrue(e.getAsignaturasAMundial().contains("Mundial"));
    }

    @Test
    public void asignaturaAprobadaEsCaseInsensitive() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);
        assertTrue(e.asignaturaAprobada("programacion i"));
        assertFalse(e.asignaturaAprobada("Matematicas I"));
    }

    // ---------- eliminar / cambiar evaluaciones ----------

    @Test
    public void eliminarEvaluacionPorPosicion() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("A", 4);
        e.agregarEvaluacion1raConvo("B", 5);

        e.eliminarEvalucion(0);
        assertEquals(1, e.getEvaluaciones().size());
        assertEquals("B", e.getEvaluacion(0).getAsignatura());
    }

    @Test
    public void eliminarEvaluacionPorAsignatura() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("A", 4);
        e.agregarEvaluacion1raConvo("B", 5);

        e.eliminarEvalucion("A");
        assertEquals(1, e.getEvaluaciones().size());
        assertEquals("B", e.getEvaluacion(0).getAsignatura());
    }

    @Test(expected = IllegalArgumentException.class)
    public void eliminarEvaluacionFueraDeRangoLanzaExcepcion() {
        crear().eliminarEvalucion(0);
    }

    @Test
    public void cambiarEvaluacionRenombraAsignatura() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Vieja", 4);
        e.cambiarEvalucion("Vieja", "Nueva");

        assertTrue(e.asignaturaEvaluada("Nueva"));
        assertFalse(e.asignaturaEvaluada("Vieja"));
    }

    // ---------- modificar evaluacion ----------

    @Test
    public void modificarEvaluacionCambiaNotas() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);

        e.modificarEvaluacion("Programacion I", "Programacion I", 2, 4, false);

        Evaluacion ev = e.getEvaluacion(0);
        assertEquals(2, ev.getNota1());
        assertEquals(4, ev.getNota2());
        assertFalse(ev.isAbonado());
    }

    @Test(expected = IllegalArgumentException.class)
    public void modificarEvaluacionConAsignaturaVaciaLanzaExcepcion() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);
        e.modificarEvaluacion("", "Programacion I", 4, 0, false);
    }

    @Test(expected = IllegalArgumentException.class)
    public void modificarEvaluacionInexistenteLanzaExcepcion() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("Programacion I", 4);
        e.modificarEvaluacion("Matematicas I", "Matematicas I", 4, 0, false);
    }

    // ---------- getAsignaturasAEvaluar ----------

    @Test
    public void getAsignaturasAEvaluarQuitaLasYaEvaluadas() {
        Estudiante e = crear();
        e.agregarEvaluacion1raConvo("A", 4);
        e.agregarEvaluacion1raConvo("B", 5);

        ArrayList<String> pendientes = new ArrayList<>();
        pendientes.add("A");
        pendientes.add("B");
        pendientes.add("C");

        ArrayList<String> resultado = e.getAsignaturasAEvaluar(pendientes);
        assertEquals(1, resultado.size());
        assertEquals("C", resultado.get(0));
    }

    // ---------- clone ----------

    @Test
    public void cloneCreaCopiaIndependienteConEvaluaciones() {
        Estudiante original = crearConArrastres("Matematicas I", "Programacion I");
        original.agregarEvaluacion1raConvo("A", 4);

        Estudiante copia = original.clone();

        assertNotSame(original, copia);
        assertEquals(original.getCarnetId(), copia.getCarnetId());
        assertEquals(original.getNombre(), copia.getNombre());
        assertEquals(original.getArrastre1(), copia.getArrastre1());
        assertEquals(original.getArrastre2(), copia.getArrastre2());

        // AHORA clone() SÍ copia las evaluaciones
        assertEquals(1, copia.getEvaluaciones().size());
        assertEquals("A", copia.getEvaluacion(0).getAsignatura());
        assertEquals(4, copia.getEvaluacion(0).getNota1());

        // Independencia: getEvaluacion devuelve clon, así que mutar no afecta
        copia.getEvaluacion(0).setAsignatura("B");
        assertEquals("A", original.getEvaluacion(0).getAsignatura());

        copia.setNombre("Otro");
        assertEquals("Juan Perez", original.getNombre());
    }
}