package logica;

public class EstadisticasAsignatura {
	private int desaprobados;
	private int cursaron;


	public double getPorcentaje(){

		double porciento = 0;

		if (cursaron != 0)
			porciento = (desaprobados * 100.0) / cursaron;

		return  porciento;

	}
	
	public int sumarDesaprobados(int i) {
		return desaprobados + i;
	}

	public int sumarCursaron(int i) {
		return cursaron + i;
	}

	public int getDesaprobados() {
		return desaprobados;
	}

	public int getCursaron() {
		return cursaron;
	}
}
