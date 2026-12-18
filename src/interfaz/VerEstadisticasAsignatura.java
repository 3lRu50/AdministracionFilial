package interfaz;

import static interfaz.Principal.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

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
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;
import javax.swing.UIManager;
public class VerEstadisticasAsignatura extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JComboBox<String> comboAsignatura;
	private JLabel asignatura;
	private JLabel cantEvaluados;
	private JLabel cantDesaprobados;
	private JLabel cantporciento;
	private JLabel desaprobados;
	private JLabel totalEvaluados;
	private JLabel labelAlerta;
	private JPanel panel_1;
	private JPanel panel_2;
	private JPanel panel_3;
	private JPanel panel_4;
	private JPanel panel_5;
	private GraficoPastel graficoPastel;
	private JPanel panel_6;
	
	 
	 
	public VerEstadisticasAsignatura() {
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		
		JLabel lblVerAsignaturas = new JLabel("Ver estad\u00EDsticas asignaturas");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);
		
		// Panel de estadisticas
				JPanel panelDatos = new JPanel();
				panelDatos.setBounds(79, 74, 532, 347);
				panelDatos.setBackground(SystemColor.textHighlightText);
				panelDatos.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Estad\u00EDsticas", TitledBorder.LEFT, TitledBorder.TOP, null, new Color(0, 0, 0)));
				add(panelDatos);
		panelDatos.setLayout(new BorderLayout(0, 0));
		
		panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel_1.setBorder(new EmptyBorder(50, 40, 0, 40));
		panelDatos.add(panel_1, BorderLayout.NORTH);
		
		// Campo Asignatura
		asignatura = new JLabel("Asignatura:");
		panel_1.add(asignatura);
		asignatura.setFont(new Font("Arial", Font.BOLD, 20));
		
				comboAsignatura = new JComboBox<String>();
				panel_1.add(comboAsignatura);
				comboAsignatura.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						
						int asignaturaSeleccionada = comboAsignatura.getSelectedIndex();
						if(asignaturaSeleccionada != -1){
							
							actualizarEstadisticas(asignaturaSeleccionada);
						}
					}
				});
				comboAsignatura.setFont(new Font("Tahoma", Font.PLAIN, 20));
				
				panel_4 = new JPanel();
				panel_4.setBackground(fondo);
				panelDatos.add(panel_4, BorderLayout.CENTER);
				panel_4.setLayout(new GridLayout(0, 3, 0, 0));
				
				
				panel_2 = new JPanel();
				panel_2.setBackground(fondo);
				panel_4.add(panel_2);
				panel_2.setLayout(new BorderLayout(0, 0));
				
				totalEvaluados = new JLabel("Total de Evaluados:");
				totalEvaluados.setHorizontalAlignment(SwingConstants.CENTER);
				panel_2.add(totalEvaluados, BorderLayout.NORTH);
				totalEvaluados.setFont(new Font("Arial", Font.BOLD, 20));
				
				cantEvaluados = new JLabel("");
				cantEvaluados.setHorizontalAlignment(SwingConstants.CENTER);
				panel_2.add(cantEvaluados);
				cantEvaluados.setFont(new Font("Arial", Font.BOLD, 24));
				
				panel_5 = new JPanel();
				panel_5.setBackground(fondo);
				panel_4.add(panel_5);
				panel_5.setLayout(new BorderLayout(0, 0));
				
				graficoPastel = new GraficoPastel("Porciento de desaprobados");
				panel_5.add(graficoPastel);
				
				panel_6 = new JPanel();
				panel_5.add(panel_6, BorderLayout.SOUTH);
				panel_6.setBackground(fondo);
				panel_6.setBorder(new EmptyBorder(0, 40, 60, 40));
				panel_6.setLayout(new GridLayout(2, 1, 0, 0));
				
				cantporciento = new JLabel("");
				cantporciento.setHorizontalAlignment(SwingConstants.CENTER);
				panel_6.add(cantporciento);
				cantporciento.setFont(new Font("Arial", Font.BOLD, 24));
				
				labelAlerta = new JLabel("");
				labelAlerta.setBorder(null);
				labelAlerta.setOpaque(true);
				panel_6.add(labelAlerta);
				labelAlerta.setHorizontalAlignment(SwingConstants.CENTER);
				labelAlerta.setFont(new Font("Arial", Font.BOLD, 20));
				labelAlerta.setVisible(false);
				
				panel_3 = new JPanel();
				panel_3.setBackground(fondo);
				panel_4.add(panel_3);
				panel_3.setLayout(new BorderLayout(0, 0));
				
				desaprobados = new JLabel("Total de desaprobados:");
				desaprobados.setHorizontalAlignment(SwingConstants.CENTER);
				panel_3.add(desaprobados, BorderLayout.NORTH);
				desaprobados.setFont(new Font("Arial", Font.BOLD, 20));
				
				cantDesaprobados = new JLabel("");
				cantDesaprobados.setHorizontalAlignment(SwingConstants.CENTER);
				panel_3.add(cantDesaprobados);
				cantDesaprobados.setFont(new Font("Arial", Font.BOLD, 24));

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
		
		graficoPastel.setPorciento(porciento);
		
		cantEvaluados.setText(String.valueOf(evaluados));
		cantDesaprobados.setText(String.valueOf(desaprobados));
		cantporciento.setText( String.format("Desaprobados: %.2f%%",porciento));
		
		if(evaluados == 0){
		    labelAlerta.setVisible(false);
		}else if(porciento >= 40){
			labelAlerta.setText("Índice de desaprobados alto.");
			labelAlerta.setForeground(Color.RED);
			labelAlerta.setBackground(Color.DARK_GRAY);
			labelAlerta.setVisible(true);
		}else if(porciento >= 20 && porciento < 40){
			labelAlerta.setText("Índice de desaprobados medio.");
			labelAlerta.setForeground(Color.YELLOW);
			labelAlerta.setBackground(Color.DARK_GRAY);
			labelAlerta.setVisible(true);
		}else{
			labelAlerta.setText("Índice de desaprobados bajo.");
			labelAlerta.setForeground(Color.GREEN);
			labelAlerta.setBackground(Color.DARK_GRAY);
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
