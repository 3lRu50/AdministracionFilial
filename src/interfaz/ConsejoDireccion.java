package interfaz;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.SystemColor;

import javax.swing.SwingConstants;

import java.awt.Font;

import logica.Filial;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.border.TitledBorder;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.UIManager;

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
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(UIManager.getColor("Panel.background"));
		panel_1.setBorder(new EmptyBorder(40, 40, 40, 40));
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel_1.add(panel);
		panel.setBorder(new TitledBorder(null, "Consejo de direcci\u00F3n", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel.setLayout(new GridLayout(5, 1, 0, 0));
		
		JLabel lblDirector = new JLabel("Director: " + Filial.getInstancia().getDirector());
		panel.add(lblDirector);
		lblDirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblDirector.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblSubirector = new JLabel("SubDi. Docente\r\n: " + Filial.getInstancia().getSubdirectorDocente());
		panel.add(lblSubirector);
		lblSubirector.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirector.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblSubirectorDeInvestigaciones = new JLabel("SubDi. de Investigaciones y Posgrados: " + Filial.getInstancia().getSubdirInvestigacionPosgrado());
		panel.add(lblSubirectorDeInvestigaciones);
		lblSubirectorDeInvestigaciones.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubirectorDeInvestigaciones.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblSubdiExtensinUniversitaria = new JLabel("SubDi. Extensi\u00F3n Universitaria: " + Filial.getInstancia().getSubdirExtensionUniv());
		panel.add(lblSubdiExtensinUniversitaria);
		lblSubdiExtensinUniversitaria.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubdiExtensinUniversitaria.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblJefeDeLaboratorio = new JLabel("Jefe de Laboratorio: " + Filial.getInstancia().getJefeLaboratorios());
		panel.add(lblJefeDeLaboratorio);
		lblJefeDeLaboratorio.setHorizontalAlignment(SwingConstants.CENTER);
		lblJefeDeLaboratorio.setFont(new Font("Tahoma", Font.BOLD, 15));

	}
	
	
}
