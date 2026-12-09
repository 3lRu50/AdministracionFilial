package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;








import logica.Filial;
import logica.PlanEstudio;
import logica.EstadisticasAsignatura;
import logica.Asignatura;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class VerEstadisticasAsignatura extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JComboBox<String> comboAsignatura;
	private JLabel asignatura;
	private JLabel cantEvaluados;
	private JLabel cantDesaprobados;
	private JLabel porciento;
	private JLabel cantporciento;
	private JLabel desaprobados;
	private JLabel totalEvaluados;
	private JLabel labelAlerta;

	
	 
	 
	public VerEstadisticasAsignatura() {
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		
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
				panelDatos.setBackground(SystemColor.textHighlightText);
				panelDatos.setBorder(BorderFactory.createTitledBorder(
						null, "Estadisticas", TitledBorder.LEFT, TitledBorder.TOP,
						new Font("Arial", Font.BOLD, 14)));
				panelDatos.setLayout(null);
				add(panelDatos);
		
		// Campo Asignatura
		asignatura = new JLabel("Asignatura:");
		asignatura.setFont(new Font("Arial", Font.PLAIN, 20));
		asignatura.setBounds(209, 62, 112, 42);
		panelDatos.add(asignatura);

		comboAsignatura = new JComboBox<String>();
		comboAsignatura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				int asignaturaSeleccionada = comboAsignatura.getSelectedIndex();
				if(asignaturaSeleccionada != -1){
					
					actualizarEstadisticas(asignaturaSeleccionada);
				}
			}
		});
		comboAsignatura.setFont(new Font("Tahoma", Font.PLAIN, 20));
		comboAsignatura.setBounds(209, 105, 224, 31);
		panelDatos.add(comboAsignatura);
		
		totalEvaluados = new JLabel("Total de Evaluados:");
		totalEvaluados.setFont(new Font("Arial", Font.PLAIN, 20));
		totalEvaluados.setBounds(27, 148, 230, 42);
		panelDatos.add(totalEvaluados);
		
		desaprobados = new JLabel("Total de desaprobados:");
		desaprobados.setFont(new Font("Arial", Font.PLAIN, 20));
		desaprobados.setBounds(280, 148, 240, 42);
		panelDatos.add(desaprobados);
		
		cantEvaluados = new JLabel("");
		cantEvaluados.setFont(new Font("Arial", Font.PLAIN, 24));
		cantEvaluados.setBounds(83, 189, 100, 42);
		panelDatos.add(cantEvaluados);
		
		cantDesaprobados = new JLabel("");
		cantDesaprobados.setFont(new Font("Arial", Font.PLAIN, 24));
		cantDesaprobados.setBounds(350, 189, 120, 42);
		panelDatos.add(cantDesaprobados);
		
		porciento = new JLabel("Porciento de desaprobados:");
		porciento.setFont(new Font("Arial", Font.PLAIN, 20));
		porciento.setBounds(159, 260, 259, 42);
		panelDatos.add(porciento);
		
		cantporciento = new JLabel("");
		cantporciento.setFont(new Font("Arial", Font.PLAIN, 24));
		cantporciento.setBounds(423, 258, 97, 42);
		panelDatos.add(cantporciento);
		
		labelAlerta = new JLabel("");
		labelAlerta.setFont(new Font("Arial", Font.PLAIN, 20));
		labelAlerta.setBounds(159, 305, 395, 42);
		labelAlerta.setVisible(false);
		panelDatos.add(labelAlerta);

		cargarTabla();
		

	}
	
	private void actualizarEstadisticas(int asig){
		try{
		EstadisticasAsignatura est = new EstadisticasAsignatura();
		est = Filial.getInstancia().estadisticaAsignatura(asig);
		if(est != null){
		int evaluados = est.getCursaron();
		int desaprobados = est.getDesaprobados();
		double porciento = est.getPorcentaje();
		
		cantEvaluados.setText(String.valueOf(evaluados));
		cantDesaprobados.setText(String.valueOf(desaprobados));
		cantporciento.setText(String.format("%.2f%%",porciento));
		
		if(evaluados == 0){
		    labelAlerta.setVisible(false);
		}else if(porciento >= 40){
			labelAlerta.setText("Alerta. Alto índice de desaprobados.");
			labelAlerta.setForeground(Color.RED);
			labelAlerta.setVisible(true);
		}else if(porciento >= 20 && porciento < 40){
			labelAlerta.setText("Regular.Índice de desaprobados moderado.");
			labelAlerta.setForeground(Color.YELLOW);
			labelAlerta.setVisible(true);
		}else{
			labelAlerta.setText("Bien.Índice de desaprobados bajo.");
			labelAlerta.setForeground(Color.GREEN);
			labelAlerta.setVisible(true);
		}
		
		}else{
			 cantEvaluados.setText("0");
	            cantDesaprobados.setText("0");
	            cantporciento.setText("0%");
	            labelAlerta.setVisible(false);
		}
		  revalidate();
	        repaint();
		
		}catch(Exception ex){
			JOptionPane.showMessageDialog(this, "Hay un error al cargar las asignaturas. " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

		}
		
	}
	@Override
	public void cargarTabla(){

		ArrayList<Asignatura> asignaturas = new ArrayList<Asignatura>();

		asignaturas = PlanEstudio.getInstancia().getAsignaturas();
		

		DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<String>();

		for (Asignatura a : asignaturas) {
			modelo.addElement(a.getNombre());
		}

		comboAsignatura.setModel(modelo);
		 if (modelo.getSize() > 0) {
		        actualizarEstadisticas(comboAsignatura.getSelectedIndex());
		    }
	}
}
