package logica;

public class Evaluacion {
	public final static int MAX_NOTA = 5;
	public final static int MIN_NOTA = 2;

	private String asignatura;
	private int nota1;
	private int nota2;
	private boolean abonado;

	//deberia haber una jerarquia de herencia con evaluacion?
	public Evaluacion(String asignatura, int pruebaFinal, int revalorizacion) {
		Persona.stringValido("asignatura", asignatura);

		validacionNotaEnRango(pruebaFinal, "prueba final", MIN_NOTA, MAX_NOTA-1);
		validacionNotaEnRango(revalorizacion, "revalorizaci\u00F3n", MIN_NOTA, MAX_NOTA);

		this.asignatura = asignatura;
		this.nota1 = pruebaFinal;
		this.nota2 = revalorizacion;
	}

	public Evaluacion(String asignatura, int notaFinal){
		Persona.stringValido("asignatura", asignatura);
		validacionNotaEnRango(notaFinal, "nota final", MIN_NOTA+1, MAX_NOTA);

		
		this.asignatura = asignatura;
		nota1 = notaFinal;
	}
	
	public Evaluacion(String asignatura){
		Persona.stringValido("asignatura", asignatura);
		
		this.asignatura = asignatura;
		abonado = true;
		nota1 = 5;
	}
	
	public void setAsignatura(String asignatura){
		Persona.stringValido("asignatura", asignatura);
		this.asignatura = asignatura;
	}




	public final String getAsignatura(){
		return asignatura;
	}


	public static boolean notaValida(int nota,int min, int max){
		boolean notaValida = true;

		if(nota > max || nota < min)
			notaValida = false;

		return notaValida;
	}

	private static void validacionNotaEnRango(int nota, String tipoNota, int min, int max){
		if(!notaValida(nota, min, max))
			throw new IllegalArgumentException("ERROR: la nota de "+ tipoNota +" debe ser un número entero entre "+ min +" y "+ max + "(" + nota +")");
	}



	public boolean isAprobadoPF() {
		boolean si = false;

		if(nota1 > 2)
			si = true;

		return si;
	}

	public boolean isAprobadoRe() {
		boolean si = false;

		if(nota2 > 2)
			si = true;

		return si;
	}

	public boolean fueSubirNotas() {
		boolean si = false;

		if(nota1 > 2 && nota2 != 0)
			si = true;

		return si;
	}

	public boolean isMundialista() {
		boolean si = false;

		if(nota1 == 2 && nota2 == 2)
			si = true;

		return si;
	}

	public boolean isAbonado() {
		return abonado;
	}

	public boolean isAprobado() {
		boolean si = false;

		if(nota1 > 2 || nota2 > 2)
			si = true;

		return si;
	}


	public int getNotaFinal(){
		int nota = 2;

		if(nota1 > 2)
			nota = nota1;
		else if(nota2 > 2)
			nota = nota2;

		return nota;
	}

	public int getNota1(){
		return nota1;
	}
	public int getNota2(){
		return nota2;
	}

	public Evaluacion clone(){
		Evaluacion e;

		if(abonado)
			e = new Evaluacion(asignatura);
		else if(nota2 == 0)
			e = new Evaluacion(asignatura, nota1);
		else 
			e = new Evaluacion(asignatura, nota1, nota2);
		
		return e;
	}

	public void modificarEvaluacion(String asig, int notaF, int notaR, boolean abon) {
		
		 Persona.stringValido("asignatura", asig);

		    if (abon) {
		        this.asignatura = asig;
		        this.nota1 = 5;
		        this.nota2 = 0;
		        this.abonado = true;

		    } else if (notaR == 0) {
		        validacionNotaEnRango(nota1, "nota final", 3, MAX_NOTA);

		        this.asignatura = asig;
		        this.nota1 = notaF;
		        this.nota2 = 0;
		        this.abonado = false;

		    } else {
		        validacionNotaEnRango(notaF, "prueba final", MIN_NOTA, MAX_NOTA - 1);
		        validacionNotaEnRango(notaR, "revalorización", MIN_NOTA, MAX_NOTA);

		        this.asignatura = asig;
		        this.nota1 = notaF;
		        this.nota2 = notaR;
		        this.abonado = false;
		    }
	}

}
