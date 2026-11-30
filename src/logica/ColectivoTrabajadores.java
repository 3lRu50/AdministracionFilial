package logica;

import java.util.ArrayList;

import util.AuxilarReporteTrabajadores;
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
				total += ((Profesor) trabajador).calcularSalario();

		return total;
	}

	public double getTotalPagoNoDocentes(){
		double total = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof NoDocente)
				total += ((NoDocente) trabajador).calcularSalario();

		return total;
	}

	public ArrayList<String> profesoresMejorPagados(){
		ArrayList<String> mejoresPagados = new ArrayList<>();
		double mejorPago = 0;

		for(Trabajador trabajador : trabajadores)
			if(trabajador instanceof Profesor){
				double pagoProfe = ((Profesor) trabajador).calcularSalario();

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
				double pagoNoDocente = ((NoDocente) trabajador).calcularSalario();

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
			CategoriaCientifica catCientifica, CategoriaDocente catDocente, String organismo, 
			String centroLaboral, CargoConsejoDirectivo cargo){
		if(cargoDisponible(cargo)){
		trabajadores.add(new Profesor(id, nombre, direccion, salarioBase, catCientifica, catDocente, centroLaboral, organismo, cargo));
		}else{
			throw new IllegalArgumentException("Error.Ese cargo ya esta ocupado en Consejo");
		}
			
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
				profes.add((Profesor) profe);

		return profes;
	}


	public ArrayList<NoDocente> getNoDocentes(){
		ArrayList<NoDocente> noDocentes = new ArrayList<>();

		for(Trabajador n : trabajadores)
			if(n instanceof NoDocente)
				noDocentes.add((NoDocente) n);

		return noDocentes;
	}

	public int getPosNoDocente(int enLista){
		int pos = -1;
		int cantNoDocentes = 0;

		for(int i = 0; i < trabajadores.size() && pos == -1; i++)
			if(trabajadores.get(i) instanceof NoDocente){
				if(cantNoDocentes-1 == enLista)
					pos = i;

				cantNoDocentes++;
			}

		return pos;
	}

	public int getPosProfesor(int enLista){
		int pos = -1;
		int cantNoDocentes = 0;

		for(int i = 0; i < trabajadores.size() && pos == -1; i++)
			if(trabajadores.get(i) instanceof Profesor){
				if(cantNoDocentes-1 == enLista)
					pos = i;

				cantNoDocentes++;
			}

		return pos;
	}


	public void eliminarNoDocente(int noDocente) {
		int pos = getPosNoDocente(noDocente);

		if(pos == -1)
			throw new IllegalArgumentException("ERROR: el no docente no existe");

		trabajadores.remove(pos);
	}

	public void eliminarProfesor(int profe) {
		int pos = getPosNoDocente(profe);

		if(pos == -1)
			throw new IllegalArgumentException("ERROR: el profesor no existe");

		trabajadores.remove(pos);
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
	
<<<<<<< HEAD
	public boolean cargoDisponible(CargoConsejoDirectivo cargo){
		boolean cargoDisp = true;
		
		for(int i = 0; i < trabajadores.size() && cargoDisp; i++){
			Trabajador t = trabajadores.get(i);
			
			if(t instanceof Profesor && ((Profesor) t).isCargo(cargo))
				cargoDisp = false;
		}
		return cargoDisp;
	}
	
=======
	
	
	//reportes
	public AuxilarReporteTrabajadores trabajadoresMayorSalario(){
		ArrayList<String> mejorPagados = new ArrayList<String>();
		double mayorSalario = 0;
		
		for(Trabajador t : trabajadores){
			double salario = t.calcularSalario();
			
			
			if(mayorSalario == salario)
				mejorPagados.add(t.getNombre());
			else if(mayorSalario < salario){
				mayorSalario = salario;
				mejorPagados.clear();
				mejorPagados.add(t.getNombre());
			}
		}
		
		return new AuxilarReporteTrabajadores(trabajadores, mayorSalario);
	}
>>>>>>> eeb98a3592532e739ebd3011eb7f243965298ec1
}
