package interfaz;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.SwingConstants;

import java.awt.Font;

import static interfaz.Principal.*;

public class GraficoPastel extends JPanel {
	private static final long serialVersionUID = 1L;

	private double porciento;
	private String texto;
	private JLabel etiqueta;
	
	/**
	 * Create the panel.
	 */
	public GraficoPastel(String texto){
		setSize(500,500);
		setLayout(new BorderLayout(0, 0));
		setVisible(true);
		
		
		etiqueta = new JLabel();
		etiqueta.setOpaque(true);
		setTexto(texto);
		etiqueta.setFont(new Font("Tahoma", Font.BOLD, 12));
		etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
		add(etiqueta, BorderLayout.SOUTH);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		setBackground(fondo);
		g.setColor(etiquetas);
		g.fillOval(0, 0, getWidth(), getHeight());
		g.setColor(letra);
		g.fillArc(0, 0, getWidth(), getHeight(), 0, (int) (porciento * 3.6));

		g.setColor(Color.BLACK);
		g.drawOval(0, 0, getWidth(), getHeight());
	}


	public final void setPorciento(double porciento) {
		if(porciento >  100 || porciento < 0)
			throw new IllegalArgumentException("ERROR: el porciento debe estar entre 0 y 100");

		this.porciento = porciento;
	}

	public final void setTexto(String texto){
		texto = texto.trim();
		if(!texto.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑüÜ ]+"))
			throw new IllegalArgumentException("ERROR: el texto debe tener solo letras o números("+ texto + ")");
			
		this.texto = texto;
	}

	public final void actualizarEtiqueta(){
		etiqueta.setText(texto +": "+ porciento +"%");
	}
	
}
