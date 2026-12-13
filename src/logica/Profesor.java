package logica;

import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;

public class Profesor extends Trabajador {
	private CategoriaCientifica catCientifica;
	private CategoriaDocente catDocente;
	private CargoConsejoDirectivo cargo;
	private CentroLaboral centro;

	public Profesor(String carnetId, String nombre, String direccion, double salarioBase, 
			CategoriaCientifica catCientifica,CategoriaDocente catDocente,
			String centroLaboral, String organismo, CargoConsejoDirectivo cargo) {
		super(carnetId, nombre, direccion, salarioBase);
		
		setCargo(cargo);
		setCatDocente(catDocente);
		setCatCientifica(catCientifica);
		centro = new CentroLaboral(centroLaboral, organismo);
	}
	
	
	
	
	
	
	
	public final String getCentroLaboral() {
		return centro.getCentroLaboral();
	}




	public final void setCentroLaboral(String centroLaboral) {
		centro.setCentroLaboral(centroLaboral);
	}




	public final String getOrganismo() {
		return centro.getOrganismo();
	}



	public final void setOrganismo(String organismo) {
		centro.setOrganismo(organismo);
	}







	public final CategoriaCientifica getCatCientifica() {
		return catCientifica;
	}




	public final void setCatCientifica(CategoriaCientifica catCientifica) {
		if(catCientifica == null)
			throw new IllegalArgumentException("ERROR: fue ingresada una instancia null de CategoriaCientifica");
		
		this.catCientifica = catCientifica;
	}




	public final CategoriaDocente getCatDocente() {
		return catDocente;
	}




	public final void setCatDocente(CategoriaDocente catDocente) {
		if(catDocente == null)
			throw new IllegalArgumentException("ERROR: fue ingresada una instancia null de CategoriaDocente");
		
		this.catDocente = catDocente;
	}


	
	


	public final CargoConsejoDirectivo getCargo() {
		return cargo;
	}




	public final void setCargo(CargoConsejoDirectivo cargo) {
		if(cargo == null)
			throw new IllegalArgumentException("ERROR: fue ingresada una instancia null de CargoConsejoDirectivo");
		
		this.cargo = cargo;
	}
	
	
	
	public boolean isDirector(){
		return cargo == CargoConsejoDirectivo.DIRECTOR;
	}

	public boolean isSubdirectorDocente(){
		return cargo == CargoConsejoDirectivo.SUBDIRECTOR_DOCENTE;
	}
	
	public boolean isSubirectorInvestigacionPosgrado(){
		return cargo == CargoConsejoDirectivo.SUBDIRECTOR_INVESTIGACION_POSGRADO;
	}
	
	public boolean isSubirectorExtensionUniv(){
		return cargo == CargoConsejoDirectivo.SUBDIRECTOR_EXTENSION_UNIVERSITARIA;
	}
	
	public boolean isJefeLaboratorio(){
		return cargo == CargoConsejoDirectivo.JEFE_LABORATORIO;
	}
	
	public boolean isSinCargo(){
		return cargo == CargoConsejoDirectivo.NINGUNO;
	}

	public boolean isCargo(CargoConsejoDirectivo cargo){
		return this.cargo == cargo;
	}

	@Override
	public double calcularSalario(){
		return super.calcularSalario() + catCientifica.getPago() + catDocente.getPago();
	}
	
	public Profesor clone(){
		return new Profesor(getCarnetId(), getNombre(), getDireccion(), getSalarioBase(), catCientifica, catDocente, getCentroLaboral(), getOrganismo(), cargo);
	}
	@Override
	public String toString(){
		return getNombre();
	}	
	
}
