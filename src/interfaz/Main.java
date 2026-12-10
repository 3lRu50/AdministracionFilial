package interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Main extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	Image imagen;

	public Main() {

		setLayout(new BorderLayout());

		ImageIcon icono = new ImageIcon( getClass().getResource("/imagenes/Presentacion.png"));

		imagen = icono.getImage().getScaledInstance(1280, 720, Image.SCALE_SMOOTH);

	}
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
	}

}
