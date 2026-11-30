package util;

import java.util.ArrayList;

import logica.Trabajador;

public class AuxilarReporteTrabajadores {
	private ArrayList<Trabajador> trabajadores = new ArrayList<>();
	private double salario;
	
	public AuxilarReporteTrabajadores(ArrayList<Trabajador> trabajadores, double salario) {
		if(trabajadores == null)
			throw new IllegalArgumentException("ERROR: se esperaba una lista de trabajadores");
		if(salario < 0)
			throw new IllegalArgumentException("ERROR: el salario no puede ser negativo");
		
		this.salario = salario;
		this.trabajadores = trabajadores;
	}

	public ArrayList<Trabajador> getTrabajadores(){
		return trabajadores;
	}
	
	public double getMayorSalario(){return salario;}
}
