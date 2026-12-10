package interfaz;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.SystemColor;

import javax.swing.SwingConstants;

import java.awt.Font;

import logica.Filial;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class ConsejoDireccion extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public ConsejoDireccion() {
		setLayout(new BorderLayout(0, 0));
		
		JLabel lblNewLabel = new JLabel("Consejo de direcci\u00F3n");
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 65));
		lblNewLabel.setOpaque(true);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setHorizontalTextPosition(SwingConstants.CENTER);
		lblNewLabel.setBackground(SystemColor.textHighlight);
		add(lblNewLabel, BorderLayout.NORTH);
		
		JPanel panel = new JPanel();
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new GridLayout(5, 1, 0, 0));
		
		JLabel lblDirector = new JLabel("Director: " + Filial.getInstancia().getDirector());
		panel.add(lblDirector);
		lblDirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblDirector.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblSubirector = new JLabel("SubDi. Docente\r\n: " + Filial.getInstancia().getSubdirectorDocente());
		panel.add(lblSubirector);
		lblSubirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirector.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblSubirectorDeInvestigaciones = new JLabel("SubDi. de Investigaciones y Posgrados: " + Filial.getInstancia().getSubdirInvestigacionPosgrado());
		panel.add(lblSubirectorDeInvestigaciones);
		lblSubirectorDeInvestigaciones.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirectorDeInvestigaciones.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblSubdiExtensinUniversitaria = new JLabel("SubDi. Extensi\u00F3n Universitaria: " + Filial.getInstancia().getSubdirExtensionUniv());
		panel.add(lblSubdiExtensinUniversitaria);
		lblSubdiExtensinUniversitaria.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubdiExtensinUniversitaria.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblJefeDeLaboratorio = new JLabel("Jefe de Laboratorio: " + Filial.getInstancia().getJefeLaboratorios());
		panel.add(lblJefeDeLaboratorio);
		lblJefeDeLaboratorio.setHorizontalAlignment(SwingConstants.CENTER);
		lblJefeDeLaboratorio.setFont(new Font("Tahoma", Font.BOLD, 13));

	}
	
	
}
