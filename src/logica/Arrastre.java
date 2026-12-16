package logica;

public class Arrastre extends Grupo {

	private String arrastre;

	public Arrastre(int anio, String arrastre){

		super(anio);
		setAsignatura(arrastre);
		setId(String.format("Grupo arrastre de %s", arrastre));
		

	}

	public String getAsignatura(){

		return arrastre;
	}

	public void setAsignatura(String arrastre){

		PlanEstudio plan = PlanEstudio.getInstancia();
		if(!plan.existeAsignatura(arrastre))
			throw new IllegalArgumentException("Error.La asignatura es incorrecta");

		this.arrastre = arrastre;
	}


	
	
	public void eliminarArrastreEstudiantes() {
		quitarArrastreEstudiantes(arrastre);
	}

	//estadisticas arrastres
	
	public void estadisticasAsignaturaArrastres(EstadisticasAsignatura e, String asignatura){
		
		for(Estudiante est : getEstudiantes()){
			if(est.asignaturaEvaluada(asignatura)){
				e.sumarCursaron(1);
			if(!est.asignaturaAprobada(asignatura))
				e.sumarDesaprobados(1);
			}
			
		}
	}

	
	public Arrastre clone(){
		Arrastre grupo = new Arrastre(getAnio(), arrastre);
		
			for(Estudiante e : getEstudiantes())
				grupo.agregarEstudiante(e);
		
		return grupo;
	}
}
