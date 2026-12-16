package logica;

import java.util.ArrayList;

import enums.AreaLaboral;
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;

public class ColectivoTrabajadores {
	private ArrayList<Trabajador> trabajadores = new ArrayList<>();

	public double getTotalPagado(){
		double total = 0;

		for(Trabajador trabajador : trabajadores)
			total += trabajador.calcularSalario();

		return total;
	}

	public double getTotalPagoProfesores(){
		double total = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof Profesor)
				total += trabajador.calcularSalario();

		return total;
	}

	public double getTotalPagoNoDocentes(){
		double total = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof NoDocente)
				total += trabajador.calcularSalario();

		return total;
	}

	public ArrayList<String> profesoresMejorPagados(){
		ArrayList<String> mejoresPagados = new ArrayList<>();
		double mejorPago = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof Profesor){
				double pagoProfe = trabajador.calcularSalario();

				if(mejorPago == pagoProfe){
					mejoresPagados.add(trabajador.getNombre());
				}
				else if (mejorPago < pagoProfe){
					mejorPago = pagoProfe;
					mejoresPagados.clear();
					mejoresPagados.add(trabajador.getNombre());
				}

			}

		return mejoresPagados;		
	}

	public ArrayList<String> noDocentesMejorPagados(){
		ArrayList<String> mejoresPagados = new ArrayList<>();
		double mejorPago = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof NoDocente){
				double pagoNoDocente = trabajador.calcularSalario();

				if(mejorPago == pagoNoDocente){
					mejoresPagados.add(trabajador.getNombre());
				}
				else if (mejorPago < pagoNoDocente){
					mejorPago = pagoNoDocente;
					mejoresPagados.clear();
					mejoresPagados.add(trabajador.getNombre());
				}

			}

		return mejoresPagados;		
	}



	public void addProfesor(String id, String nombre, String direccion, double salarioBase, 
			CategoriaCientifica catCientifica, CategoriaDocente catDocente, String centroLaboral, 
			String organismo, CargoConsejoDirectivo cargo){
		if(!cargoDisponible(cargo))
			throw new IllegalArgumentException("Error.Ese cargo ya esta ocupado en Consejo");

		trabajadores.add(new Profesor(id, nombre, direccion, salarioBase, catCientifica, catDocente, centroLaboral, organismo, cargo));
	}

	public void addNoDocente(String id, String nombre, String direccion, double salarioBase, AreaLaboral areaLaboral){
		trabajadores.add(new NoDocente(id, nombre, direccion, salarioBase, areaLaboral));
	}


	public boolean carnetYaRegistrado(String carnet){
		boolean yaRegistrado = false;

		for(int trab = 0; trab < trabajadores.size() && !yaRegistrado; trab++)
			if(trabajadores.get(trab).carnetEs(carnet))
				yaRegistrado = true;

		return yaRegistrado;
	}


	public ArrayList<Profesor> getProfesores(){
		ArrayList<Profesor> profes = new ArrayList<>();

		for(Trabajador profe : trabajadores)
			if(profe instanceof Profesor)
				profes.add( ((Profesor) profe).clone());

		return profes;
	}

	public ArrayList<String> getNombreProfesores(){
		ArrayList<String> profes = new ArrayList<>();

		for(Trabajador profe : trabajadores)
			if(profe instanceof Profesor)
				profes.add(((Profesor) profe).getNombre());

		return profes;
	}
	public Profesor buscarProfesor(String nombre){
		Profesor p = null;
		int i;
		if(nombre != null){
			for(i = 0; i < trabajadores.size() && p == null; i++){
				if(trabajadores.get(i) instanceof Profesor){
				if(nombre.equalsIgnoreCase(trabajadores.get(i).getNombre()))
					p = (Profesor)trabajadores.get(i);
				}
			}
		}
		return p;
	}

	public ArrayList<NoDocente> getNoDocentes(){
		ArrayList<NoDocente> noDocentes = new ArrayList<>();

		for(Trabajador n : trabajadores)
			if(n instanceof NoDocente)
				noDocentes.add( ((NoDocente) n).clone() );

		return noDocentes;
	}

	public int getPosNoDocente(int enLista){
		int pos = -1;
		int cantNoDocentes = 0;

		for(int i = 0; i < trabajadores.size() && pos == -1; i++)
			if(trabajadores.get(i) instanceof NoDocente){
				if(cantNoDocentes == enLista)
					pos = i;

				cantNoDocentes++;
			}

		return pos;
	}
	public NoDocente getNoDocente(int enLista) {
	    int pos = getPosNoDocente(enLista);

	    if (pos == -1)
	        throw new IllegalArgumentException("ERROR: el no docente no existe");

	    return ((NoDocente) trabajadores.get(pos)).clone();
	}

	public int getPosProfesor(int enLista){
		validarPosicion(enLista);
		
		int pos = -1;
		int cantNoDocentes = 0;

		for(int i = 0; i < trabajadores.size() && pos == -1; i++)
			if(trabajadores.get(i) instanceof Profesor){
				if(cantNoDocentes == enLista)
					pos = i;

				cantNoDocentes++;
			}

		return pos;
	}
	
	public boolean posicionEnRango(int pos){
		boolean posicionValida = true;
		
		if(pos < 0 || pos > trabajadores.size())
			posicionValida = false;
		
		return posicionValida;
	}

	public void validarPosicion(int pos){
		if(!posicionEnRango(pos))
			throw new IllegalArgumentException("ERROR: los trabajadores deben estar entre 0 y "+ (trabajadores.size() -1) );
	}
	
	public Profesor getProfesor(int enLista) {
		int pos = getPosProfesor(enLista);

		if (pos == -1)
			throw new IllegalArgumentException("ERROR: el profesor no existe");

		return ((Profesor) trabajadores.get(pos)).clone();
	}


	public void eliminarNoDocente(int noDocente) {
		int pos = getPosNoDocente(noDocente);

		if(pos == -1)
			throw new IllegalArgumentException("ERROR: el no docente no existe");

		trabajadores.remove(pos);
	}

	public void cambiarNoDocente(NoDocente noDocenteModificar, String idTexto,String nombreTexto, String direccion, double salario, AreaLaboral areaLaboral) {

		int pos = -1;
		boolean encontrado = false;
		for(int i = 0; i < trabajadores.size() && !encontrado; i++){
			if(noDocenteModificar.getCarnetId().equals(trabajadores.get(i).getCarnetId())){
				 pos = i;
				encontrado = true;
			}
		}
		 new NoDocente(idTexto, nombreTexto, direccion,salario,areaLaboral);
		
		if(!encontrado)
			  throw new IllegalArgumentException("El trabajador no existe.");
		
	NoDocente realN = (NoDocente)trabajadores.get(pos);
		realN.setNombre(nombreTexto);
		realN.setCarnetId(idTexto);
		realN.setDireccion(direccion);
		realN.setSalarioBase(salario);
		realN.setAreaLaboral(areaLaboral);
		

	}
	
	public void cambiarProfesor(Profesor profesorModificar, String idTexto, String nombreTexto, String direccion, double salario,CategoriaCientifica catCientifica, CategoriaDocente catDocente, String centroLaboral, String organismo, CargoConsejoDirectivo cargo) {

		int pos = -1;
		boolean encontrado = false;
		for(int i = 0; i < trabajadores.size() && !encontrado; i++){
			if(trabajadores.get(i) instanceof Profesor && profesorModificar.getCarnetId().equals(trabajadores.get(i).getCarnetId())){
				pos = i;
				encontrado = true;
			}
		}

		if(!encontrado)
			throw new IllegalArgumentException("El profesor no existe.");

		new Profesor(idTexto, nombreTexto, direccion, salario, catCientifica, catDocente, centroLaboral, organismo, cargo);
		Profesor realP = (Profesor) trabajadores.get(pos);

		if(cargo != CargoConsejoDirectivo.NINGUNO){
			for(Trabajador t : trabajadores)
				if(t != realP && t instanceof Profesor && ((Profesor) t).isCargo(cargo))
					throw new IllegalArgumentException("Error.Ese cargo ya esta ocupado en Consejo");
		}

		realP.setNombre(nombreTexto);
		realP.setCarnetId(idTexto);
		realP.setDireccion(direccion);
		realP.setSalarioBase(salario);
		realP.setCatCientifica(catCientifica);
		realP.setCatDocente(catDocente);
		realP.setCentroLaboral(centroLaboral);
		realP.setOrganismo(organismo);
		realP.setCargo(cargo);
	}

	public String eliminarProfesor(int profe) {
		int pos = getPosProfesor(profe);

		if(pos == -1)
			throw new IllegalArgumentException("ERROR: el profesor no existe");

		return trabajadores.remove(pos).getNombre();
	}

	public ArrayList<String> getProfesoresSinCargo() {
		ArrayList<String> sinCargo = new ArrayList<>();

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isSinCargo())
				sinCargo.add(t.getNombre());

		return sinCargo;
	}

	public String getDirector() {
		String director = "No hay";

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isDirector())
				director = t.getNombre();

		return director;
	}

	public String getSubdirDocente() {
		String subdirector = "No hay";

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isSubdirectorDocente())
				subdirector = t.getNombre();

		return subdirector;
	}

	public String getSubdirInvestigacionPosgrado() {
		String subdirector = "No hay";

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isSubirectorInvestigacionPosgrado())
				subdirector = t.getNombre();

		return subdirector;

	}

	public String getSubdirExtensionUniv() {
		String subdirector = "No hay";

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isSubirectorExtensionUniv())
				subdirector = t.getNombre();

		return subdirector;

	}

	public String getJefeLaboratorios() {
		String jefe = "No hay";

		for(Trabajador t : trabajadores)
			if(t instanceof Profesor && ((Profesor) t).isJefeLaboratorio())
				jefe = t.getNombre();

		return jefe;

	}


	public boolean hayDirector(){
		boolean noHay = true;

		for(int i = 0; i < trabajadores.size() && noHay; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isDirector())
				noHay = false;
		}

		return !noHay;
	}

	public boolean haySubirectorDocente(){
		boolean noHay = true;

		for(int i = 0; i < trabajadores.size() && noHay; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isSubdirectorDocente())
				noHay = false;
		}

		return !noHay;
	}

	public boolean haySubirectorExtensionUniv(){
		boolean noHay = true;

		for(int i = 0; i < trabajadores.size() && noHay; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isSubirectorExtensionUniv())
				noHay = false;
		}

		return !noHay;
	}

	public boolean haySubirectorInvestigacionPosg(){
		boolean noHay = true;

		for(int i = 0; i < trabajadores.size() && noHay; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isSubirectorInvestigacionPosgrado())
				noHay = false;
		}

		return !noHay;
	}

	public boolean hayJefeLaboratorio(){
		boolean noHay = true;

		for(int i = 0; i < trabajadores.size() && noHay; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isJefeLaboratorio())
				noHay = false;
		}

		return !noHay;
	}


	public boolean cargoDisponible(CargoConsejoDirectivo cargo){
		boolean cargoDisp = true;

		for(int i = 0; i < trabajadores.size() && cargoDisp; i++){
			Trabajador t = trabajadores.get(i);

			if(t instanceof Profesor && ((Profesor) t).isCargo(cargo) && ((Profesor) t).getCargo() != CargoConsejoDirectivo.NINGUNO)
				cargoDisp = false;
		}
		return cargoDisp;
	}




	//reportes
	public ArrayList<Trabajador> trabajadoresMayorSalario(){
		ArrayList<Trabajador> mejorPagados = new ArrayList<>();
		double mayorSalario = 0;

		for(Trabajador t : trabajadores){
			double salario = t.calcularSalario();


			if(mayorSalario == salario)
				mejorPagados.add( t.clone() );
			else if(mayorSalario < salario){
				mayorSalario = salario;
				mejorPagados.clear();
				mejorPagados.add( t.clone() );
			}
		}

		return mejorPagados;
	}

		public boolean hayProfesores() {
			boolean noHay = true;
			
			for(int i = 0; i < trabajadores.size() && noHay; i++)
				if(trabajadores.get(i) instanceof Profesor)
					noHay = false;
			
			return !noHay;
	}




}
