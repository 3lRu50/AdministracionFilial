package util;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.Color;
import java.awt.Component;

public class ManejadorColorSobreComponente extends MouseAdapter{
	private Color   fondo, fondoViejo,
					letras, letrasViejas;
	
	public ManejadorColorSobreComponente(Color fondo, Color letras) {
		this.fondo = fondo;
		this.letras = letras;
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		Component boton = e.getComponent();
		
		fondoViejo = boton.getBackground();
		letrasViejas = boton.getForeground();
		
		boton.setBackground(fondo);
		boton.setForeground(letras);
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		Component boton = e.getComponent();
		
		boton.setBackground(fondoViejo);
		boton.setForeground(letrasViejas);
	}

}
