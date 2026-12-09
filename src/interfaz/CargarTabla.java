package interfaz;

import logica.Filial;

public interface CargarTabla {
	Filial filial = Filial.getInstancia();
	
	void cargarTabla();
}
