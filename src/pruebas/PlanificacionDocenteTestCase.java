package pruebas;

import static org.junit.Assert.*;

import org.junit.Test;

import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.Asignatura;
import logica.Grupo;
import logica.PlanificacionDocente;
import logica.Profesor;

public class PlanificacionDocenteTestCase {

    private static final String CARNET = "80010100001";

    private Profesor profe() {
        return new Profesor(CARNET, "Roberto", "Calle 1", 1000,
                CategoriaCientifica.DOCTOR, CategoriaDocente.PROFESOR_TITULAR,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
    }

    private Asignatura asig() {
        return new Asignatura("Matematicas I", 1, 1, 64);
    }

    private Grupo grupo() {
        return new Grupo(1);
    }

    @Test
    public void creacionValidaGuardaReferencias() {
        Profesor p = profe();
        Asignatura a = asig();
        Grupo g = grupo();

        PlanificacionDocente plan = new PlanificacionDocente(p, a, g);

        assertSame(p, plan.getProfesor());
        assertSame(a, plan.getAsignatura());
        assertSame(g, plan.getGrupo());
    }

    @Test
    public void settersReemplazanReferencias() {
        PlanificacionDocente plan = new PlanificacionDocente(profe(), asig(), grupo());

        Profesor p2 = new Profesor("81020200002", "Marta", "Calle 2", 1100,
                CategoriaCientifica.MASTER, CategoriaDocente.ASISTENTE,
                "U", "MES", CargoConsejoDirectivo.NINGUNO);
        Asignatura a2 = new Asignatura("Programacion I", 1, 2, 80);
        Grupo g2 = new Grupo(2);

        plan.setProfesor(p2);
        plan.setAsignatura(a2);
        plan.setGrupo(g2);

        assertSame(p2, plan.getProfesor());
        assertSame(a2, plan.getAsignatura());
        assertSame(g2, plan.getGrupo());
    }

    @Test
    public void settersAceptanNullSinValidar() {
        // PlanificacionDocente no valida null en sus setters;
        // la validación está en Anio.crearPlanificacion.
        PlanificacionDocente plan = new PlanificacionDocente(profe(), asig(), grupo());
        plan.setProfesor(null);
        plan.setAsignatura(null);
        plan.setGrupo(null);

        assertNull(plan.getProfesor());
        assertNull(plan.getAsignatura());
        assertNull(plan.getGrupo());
    }
}