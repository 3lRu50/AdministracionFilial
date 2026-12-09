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
	
	public void sumarDesaprobados(int i) {
		 desaprobados += i;
	}

	public void sumarCursaron(int i) {
		 cursaron +=  i;
	}

	public int getDesaprobados() {
		return desaprobados;
	}

	public int getCursaron() {
		return cursaron;
	}
}
