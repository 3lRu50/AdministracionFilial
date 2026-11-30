package logica;

public abstract class Trabajador extends Persona {
	private double salarioBase;

	public Trabajador(String carnetId, String nombre, String direccion, double salarioBase) {
		super(carnetId, nombre, direccion);
		setSalarioBase(salarioBase);
	}

	//deberia usar BigDecimal como dice el deitel?
	public final void setSalarioBase(double salarioBase) {
		if(salarioBase <= 0)
			throw new IllegalArgumentException("ERROR: el salario de un trabajador debe ser positivo ("+ salarioBase +")");
		
		this.salarioBase = salarioBase;
	}
	
	public final double getSalarioBase(){
		return salarioBase;
	}
	
	public double calcularSalario(){
		return salarioBase;
	}
	
	public abstract Trabajador clone();
}
