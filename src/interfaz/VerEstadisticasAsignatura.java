package interfaz;

import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

import logica.PlanEstudio;
import logica.Asignatura;
public class VerEstadisticasAsignatura extends JPanel {
	private JComboBox<String> comboAsignatura;
	private JLabel asignatura;
	private JLabel cantEvaluados;
	private JLabel cantDesaprobados;
	private JLabel porciento;
	private JLabel cantporciento;
	private JLabel desaprobados;
	private JLabel totalEvaluados;

	
	 
	 
	public VerEstadisticasAsignatura() {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver estadisticas asignaturas");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 20));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		// Panel de estadisticas
				JPanel panelDatos = new JPanel();
				panelDatos.setBounds(79, 74, 532, 347);
				panelDatos.setBackground(SystemColor.text);
				panelDatos.setBorder(BorderFactory.createTitledBorder(
						null, "Estadisticas", TitledBorder.LEFT, TitledBorder.TOP,
						new Font("Arial", Font.BOLD, 14)));
				panelDatos.setLayout(null);
				add(panelDatos);
		
		// Campo Asignatura
		asignatura = new JLabel("Asignatura:");
		asignatura.setFont(new Font("Arial", Font.PLAIN, 20));
		asignatura.setBounds(159, 35, 239, 42);
		panelDatos.add(asignatura);

		comboAsignatura = new JComboBox<String>();
		comboAsignatura.setFont(new Font("Tahoma", Font.PLAIN, 20));
		comboAsignatura.setBounds(159, 73, 182, 31);
		panelDatos.add(comboAsignatura);
		
		totalEvaluados = new JLabel("Total de Evaluados:");
		totalEvaluados.setFont(new Font("Arial", Font.PLAIN, 20));
		totalEvaluados.setBounds(10, 131, 239, 42);
		panelDatos.add(totalEvaluados);
		
		desaprobados = new JLabel("Total de desaprobados:");
		desaprobados.setFont(new Font("Arial", Font.PLAIN, 20));
		desaprobados.setBounds(268, 131, 239, 42);
		panelDatos.add(desaprobados);
		
		cantEvaluados = new JLabel("0");
		cantEvaluados.setFont(new Font("Arial", Font.PLAIN, 24));
		cantEvaluados.setBounds(68, 171, 32, 42);
		panelDatos.add(cantEvaluados);
		
		cantDesaprobados = new JLabel("0");
		cantDesaprobados.setFont(new Font("Arial", Font.PLAIN, 24));
		cantDesaprobados.setBounds(366, 171, 32, 42);
		panelDatos.add(cantDesaprobados);
		
		porciento = new JLabel("Porciento de desaprobados:");
		porciento.setFont(new Font("Arial", Font.PLAIN, 20));
		porciento.setBounds(68, 224, 295, 42);
		panelDatos.add(porciento);
		
		cantporciento = new JLabel("0");
		cantporciento.setFont(new Font("Arial", Font.PLAIN, 24));
		cantporciento.setBounds(331, 224, 32, 42);
		panelDatos.add(cantporciento);

		cargarAsignaturas();
		

	}
	
	private void cargarAsignaturas(){

		ArrayList<Asignatura> asignaturas = new ArrayList<Asignatura>();

		asignaturas = PlanEstudio.getInstancia().getAsignaturas();
		

		DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<String>();

		for (Asignatura a : asignaturas) {
			modelo.addElement(a.getNombre());
		}

		comboAsignatura.setModel(modelo);
	}
}
