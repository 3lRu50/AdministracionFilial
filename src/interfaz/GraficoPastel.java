package interfaz;

import java.awt.Graphics;
import java.awt.SystemColor;

import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import javax.swing.SwingConstants;

import java.awt.Font;

public class GraficoPastel extends JPanel {
	private static final long serialVersionUID = 1L;

	private double porciento;
	private JLabel etiqueta;
	
	/**
	 * Create the panel.
	 */
	public GraficoPastel(String texto, double porciento){
		setPorciento(porciento);
		setSize(500,500);
		setLayout(new BorderLayout(0, 0));
		setVisible(true);
		
		
		etiqueta = new JLabel();
		setTexto(texto);
		etiqueta.setFont(new Font("Tahoma", Font.PLAIN, 25));
		etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
		add(etiqueta, BorderLayout.SOUTH);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paint(g);
		
			
		g.setColor(SystemColor.textHighlight);
		g.fillArc(0, 0, getWidth(), getHeight(), 0, (int) (porciento * 3.6));
	}


	public final void setPorciento(double porciento) {
		if(porciento >  100 || porciento < 0)
			throw new IllegalArgumentException("ERROR: el porciento debe estar entre 0 y 100");
			
		revalidate();
		repaint();
	}

	public final void setTexto(String texto){
		texto = texto.trim();
		if(!texto.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑüÜ ]+"))
			throw new IllegalArgumentException("ERROR: el texto debe tener solo letras o números("+ texto + ")");
			
		etiqueta.setText(texto);
	}

	
	
}
