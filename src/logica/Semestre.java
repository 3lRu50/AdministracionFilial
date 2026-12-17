package logica;

import java.util.ArrayList;

public class Semestre {

	private int anio;
	private int numeroSemestre;
	private  ArrayList<Arrastre> gruposArrastre;

	public Semestre(int anio, int numero){

		setAnio(anio);
		setNumeroSemestre(numero);
		gruposArrastre = new ArrayList<Arrastre>();

	}


	public int getAnio(){
		return anio;
	}

	public void setAnio(int anio){

		if(anio < 1 || anio > 6)
			throw new IllegalArgumentException("Error.El año debe estar entre 1 y 6");

		this.anio = anio;
	}

	public int getNumeroSemestre(){
		return numeroSemestre;
	}

	public void setNumeroSemestre(int numero){

		if(numero != 1 && numero != 2)
			throw new IllegalArgumentException("Error.El número debe estar entre 1 y 2");

		this.numeroSemestre = numero;
	}

	public ArrayList<Arrastre> getGruposArrastre(){
		ArrayList<Arrastre> arrastres = new ArrayList<>();
		
		for(Arrastre a : gruposArrastre)
			arrastres.add( a.clone() );
		
		return arrastres;
	}

	public ArrayList<String> getGruposArrastreId(){

		ArrayList<String> ids = new ArrayList<String>();

		for(Arrastre a : gruposArrastre)
			ids.add(a.getId());

		return ids;
	}


	public void agregarEstudianteArrastres(Estudiante e,String a){

		PlanEstudio plan = PlanEstudio.getInstancia();

		if(plan.getSemestre(a) == numeroSemestre){

			boolean agregado = false;
			int i;

			for(i = 0; i < gruposArrastre.size() && !agregado; i++){

				if(a.equals((gruposArrastre.get(i)).getAsignatura())){
					agregado = true;
					gruposArrastre.get(i).agregarEstudiante(e);
				}		
			}
			if(!agregado){
				Arrastre g = new Arrastre(anio,a);
				g.agregarEstudiante(e);
				gruposArrastre.add(g);
			}
		}

	}

	public ArrayList<Arrastre> getRankingArrastres() {

		ArrayList<Arrastre> ranking = new ArrayList<>();


		for (Arrastre arr : gruposArrastre) {
			ranking.add(arr);
		}


		ordenarArrastres(ranking);


		return ranking;
	}

	private void ordenarArrastres(ArrayList<Arrastre> ranking) {

		for (int i = 0; i < ranking.size() - 1; i++) {

			for (int j = 0; j < ranking.size() - 1 - i; j++) {

				int cantidad1 = ranking.get(j).getCantEstudiantes();

				int cantidad2 = ranking.get(j + 1).getCantEstudiantes();

				if (cantidad1 < cantidad2) {

					Arrastre aux = ranking.get(j);

					ranking.set(j, ranking.get(j + 1));

					ranking.set(j + 1, aux);
				}
			}
		}
	}
	//estadisticas de notas

	public void estadisticasAsignaturaArrastre(EstadisticasAsignatura e, String asignatura) {
		boolean noEncontrado = true;

		for(int grupo = 0; grupo < gruposArrastre.size() && noEncontrado; grupo++){
			String asignaturaGrupo = gruposArrastre.get(grupo).getAsignatura();

			if(asignaturaGrupo.equalsIgnoreCase(asignatura)){
				gruposArrastre.get(grupo).estadisticasAsignaturaArrastres(e, asignatura);

				noEncontrado = false;
			}
		}
	}


	//eliminarEstudiante
	public void eliminarEstudiante(String id){
		for(Arrastre a : gruposArrastre)
			a.eliminarEstudiante(id);
	}


	public void eliminarAsignaturaArrastre(String asignatura) {
		boolean noEliminado = true;

		for(int grupo = 0; grupo < gruposArrastre.size() && noEliminado; grupo++){
			String asignaturaGrupo = gruposArrastre.get(grupo).getAsignatura();

			if(asignaturaGrupo.equalsIgnoreCase(asignatura)){
				gruposArrastre.get(grupo).eliminarArrastreEstudiantes();
				gruposArrastre.remove(grupo);
				noEliminado = false;
			}
		}
	}


	public void cambiarAsignaturaArrastre(String nombreV, String nombre) {

		boolean noCambiado = true;

		for(int grupo = 0; grupo < gruposArrastre.size() && noCambiado; grupo++){
			String asignaturaGrupo = gruposArrastre.get(grupo).getAsignatura();

			if(asignaturaGrupo.equalsIgnoreCase(nombreV)){
				gruposArrastre.get(grupo).setAsignatura(nombre);
				noCambiado = false;
			}
		}

	}


	public Grupo buscarGrupo(String nombre) {
		int i;
		Grupo g = null;
		for(i=0; i < gruposArrastre.size() && g == null;i++){
			if(gruposArrastre.get(i).getId().equals(nombre))
				g = gruposArrastre.get(i);
		}
		return g;
	}

}
