package interfaz;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.SystemColor;

import javax.swing.SwingConstants;

import java.awt.Font;

import logica.Filial;

public class ConsejoDireccion extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public ConsejoDireccion() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Consejo de direcci\u00F3n");
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 20));
		lblNewLabel.setOpaque(true);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setHorizontalTextPosition(SwingConstants.CENTER);
		lblNewLabel.setBackground(SystemColor.textHighlight);
		lblNewLabel.setBounds(0, 0, 700, 47);
		add(lblNewLabel);
		
		JLabel lblDirector = new JLabel("Director: " + Filial.getInstancia().getDirector());
		lblDirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblDirector.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDirector.setBounds(50, 80, 600, 50);
		add(lblDirector);
		
		JLabel lblSubirector = new JLabel("SubDi. Docente\r\n: " + Filial.getInstancia().getSubdirectorDocente());
		lblSubirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirector.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblSubirector.setBounds(50, 150, 600, 50);
		add(lblSubirector);
		
		JLabel lblSubirectorDeInvestigaciones = new JLabel("SubDi. de Investigaciones y Posgrados: " + Filial.getInstancia().getSubdirInvestigacionPosgrado());
		lblSubirectorDeInvestigaciones.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirectorDeInvestigaciones.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblSubirectorDeInvestigaciones.setBounds(50, 220, 600, 50);
		add(lblSubirectorDeInvestigaciones);
		
		JLabel lblSubdiExtensinUniversitaria = new JLabel("SubDi. Extensi\u00F3n Universitaria: " + Filial.getInstancia().getSubdirExtensionUniv());
		lblSubdiExtensinUniversitaria.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubdiExtensinUniversitaria.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblSubdiExtensinUniversitaria.setBounds(50, 290, 600, 50);
		add(lblSubdiExtensinUniversitaria);
		
		JLabel lblJefeDeLaboratorio = new JLabel("Jefe de Laboratorio: " + Filial.getInstancia().getJefeLaboratorios());
		lblJefeDeLaboratorio.setHorizontalAlignment(SwingConstants.CENTER);
		lblJefeDeLaboratorio.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblJefeDeLaboratorio.setBounds(50, 360, 600, 50);
		add(lblJefeDeLaboratorio);

	}
	
	
}
