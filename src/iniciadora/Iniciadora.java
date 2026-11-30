package iniciadora;


import interfaz.Principal;

import java.awt.EventQueue;
import pruebas.Inicializar;
public class Iniciadora {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {

			    Inicializar.inicializar();
				try {
					Principal frame = new Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
