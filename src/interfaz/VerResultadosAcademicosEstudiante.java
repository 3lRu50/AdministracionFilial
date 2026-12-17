package interfaz;

import static interfaz.Principal.*;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.JLabel;

import javax.swing.border.EmptyBorder;

import java.awt.Font;

import javax.swing.SwingConstants;

import java.awt.GridLayout;

import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

import javax.swing.ListSelectionModel;

public class VerResultadosAcademicosEstudiante extends JPanel implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JComboBox<String> comboBox;
	private JComboBox<String> comboBox_2;
	private JComboBox<String> comboBox_1;
	
	private JList<String> pendientes;
	private JList<String> mundiales;
	private JList<String> abonadas;
	private JList<String> res;
	private JList<String> pfs;
	private JLabel lblCantidadDeAprobadas;
	private JLabel lblAsignaturasNoSuperadas;
	private Font fuente;
	private Font fuenteLista;

	/**
	 * Create the panel.
	 */
	public VerResultadosAcademicosEstudiante() {
		setLayout(new BorderLayout(0, 0));
		fuente = new Font("Tahoma", Font.BOLD, 15);
		fuenteLista = new Font("Tahoma", Font.BOLD, 13);
		
		JLabel lblRecorridoEstudiantes = new JLabel("Recorrido estudiante");
		lblRecorridoEstudiantes.setOpaque(true);
		lblRecorridoEstudiantes.setHorizontalTextPosition(SwingConstants.CENTER);
		lblRecorridoEstudiantes.setHorizontalAlignment(SwingConstants.CENTER);
		lblRecorridoEstudiantes.setFont(new Font("Arial", Font.BOLD, 65));
		lblRecorridoEstudiantes.setBorder(new EmptyBorder(1, 1, 1, 1));
		lblRecorridoEstudiantes.setBackground(etiquetas);
		lblRecorridoEstudiantes.setForeground(letra);
		add(lblRecorridoEstudiantes, BorderLayout.NORTH);
		
		JPanel panel_9 = new JPanel();
		panel_9.setBackground(fondo);
		panel_9.setBorder(new EmptyBorder(20, 40, 20, 40));
		add(panel_9, BorderLayout.CENTER);
		panel_9.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel_9.add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new GridLayout(0, 5, 5, 0));
		
		JPanel panel_2 = new JPanel();
		panel_1.add(panel_2);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JLabel lblAprobadosPruebasFinales = new JLabel("Aprobadas pruebas finales");
		lblAprobadosPruebasFinales.setFont(fuente);
		lblAprobadosPruebasFinales.setHorizontalAlignment(SwingConstants.CENTER);
		panel_2.add(lblAprobadosPruebasFinales, BorderLayout.NORTH);
		
		JScrollPane scrollPane = new JScrollPane();
		panel_2.add(scrollPane, BorderLayout.CENTER);
		
		pfs = new JList<>();
		pfs.setFont(fuenteLista);
		pfs.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane.setViewportView(pfs);
		
		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3);
		panel_3.setLayout(new BorderLayout(0, 0));
		
		JLabel lblAprobadasRevalorizacin = new JLabel("Aprobadas revalorizaci\u00F3n");
		lblAprobadasRevalorizacin.setFont(fuente);
		lblAprobadasRevalorizacin.setHorizontalAlignment(SwingConstants.CENTER);
		panel_3.add(lblAprobadasRevalorizacin, BorderLayout.NORTH);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		panel_3.add(scrollPane_1, BorderLayout.CENTER);
		
		res = new JList<>();
		res.setFont(fuenteLista);
		res.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane_1.setViewportView(res);
		
		JPanel panel_4 = new JPanel();
		panel_1.add(panel_4);
		panel_4.setLayout(new BorderLayout(0, 0));
		
		JLabel lblAbonadas = new JLabel("Abonadas");
		lblAbonadas.setFont(fuente);
		lblAbonadas.setHorizontalAlignment(SwingConstants.CENTER);
		panel_4.add(lblAbonadas, BorderLayout.NORTH);
		
		JScrollPane scrollPane_2 = new JScrollPane();
		panel_4.add(scrollPane_2, BorderLayout.CENTER);
		
		abonadas = new JList<>();
		abonadas.setFont(fuenteLista);
		abonadas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane_2.setViewportView(abonadas);
		
		JPanel panel_5 = new JPanel();
		panel_1.add(panel_5);
		panel_5.setLayout(new BorderLayout(0, 0));
		
		JLabel lblPendientesDeEvaluacin = new JLabel("Debe presentarse a mundial");
		lblPendientesDeEvaluacin.setFont(fuente);
		lblPendientesDeEvaluacin.setHorizontalAlignment(SwingConstants.CENTER);
		panel_5.add(lblPendientesDeEvaluacin, BorderLayout.NORTH);
		
		JScrollPane scrollPane_3 = new JScrollPane();
		panel_5.add(scrollPane_3, BorderLayout.CENTER);
		
		mundiales = new JList<>();
		mundiales.setFont(fuenteLista);
		mundiales.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane_3.setViewportView(mundiales);
		
		JPanel panel_6 = new JPanel();
		panel_1.add(panel_6);
		panel_6.setLayout(new BorderLayout(0, 0));
		
		JLabel lblPendientesDeEvaluacin_1 = new JLabel("Pendientes de evaluaci\u00F3n");
		lblPendientesDeEvaluacin_1.setFont(fuente);
		lblPendientesDeEvaluacin_1.setHorizontalAlignment(SwingConstants.CENTER);
		panel_6.add(lblPendientesDeEvaluacin_1, BorderLayout.NORTH);
		
		JScrollPane scrollPane_4 = new JScrollPane();
		panel_6.add(scrollPane_4, BorderLayout.CENTER);
		
		pendientes = new JList<>();
		pendientes.setFont(fuenteLista);
		pendientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane_4.setViewportView(pendientes);
		
		JPanel panel_7 = new JPanel();
		panel_7.setBackground(fondo);
		panel_7.setBorder(new EmptyBorder(15, 5, 15, 5));
		panel.add(panel_7, BorderLayout.NORTH);
		panel_7.setLayout(new GridLayout(1, 0, 0, 0));
		
		lblCantidadDeAprobadas = new JLabel("Asignaturas de aprobadas: ");
		lblCantidadDeAprobadas.setFont(fuente);
		lblCantidadDeAprobadas.setHorizontalAlignment(SwingConstants.CENTER);
		panel_7.add(lblCantidadDeAprobadas);
		
		lblAsignaturasNoSuperadas = new JLabel("Asignaturas no superadas: ");
		lblAsignaturasNoSuperadas.setFont(fuente);
		lblAsignaturasNoSuperadas.setHorizontalAlignment(SwingConstants.CENTER);
		panel_7.add(lblAsignaturasNoSuperadas);
		
		JPanel panel_10 = new JPanel();
		panel_10.setBackground(fondo);
		panel_10.setBorder(new EmptyBorder(10, 10, 10, 10));
		panel_9.add(panel_10, BorderLayout.NORTH);
		panel_10.setLayout(new GridLayout(1, 0, 0, 0));
		
		JPanel panel_11 = new JPanel();
		panel_11.setBackground(fondo);
		panel_10.add(panel_11);
		
		JLabel lblAo = new JLabel("A\u00F1o");
		lblAo.setFont(fuente);
		panel_11.add(lblAo);
		lblAo.setHorizontalAlignment(SwingConstants.CENTER);
		
		comboBox = new JComboBox<>();
		comboBox.setFont(fuente);
		comboBox_1 = new JComboBox<>();
		comboBox_1.setFont(fuente);
		comboBox_2 = new JComboBox<>();
		comboBox_2.setFont(fuente);
		
		comboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED){
					comboBox_2.setSelectedIndex(0);
					
					actualizarComboBoxEstudiantes();
					
					if(comboBox_1.getItemCount() > 0)
						comboBox_1.setSelectedIndex(0);
					
					cargarTabla();
				}
			}
		});
		comboBox.setModel(new DefaultComboBoxModel<String>(new String[] {"1", "2", "3", "4", "5", "6"}));
		panel_11.add(comboBox);
		
		JPanel panel_12 = new JPanel();
		panel_12.setBackground(fondo);
		panel_10.add(panel_12);
		
		JLabel lblGrupo = new JLabel("Grupo");
		lblGrupo.setFont(fuente);
		panel_12.add(lblGrupo);
		
		comboBox_2.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED){
					actualizarComboBoxEstudiantes();
					if(comboBox_1.getItemCount() > 0)
						comboBox_1.setSelectedIndex(0);
					cargarTabla();
				}
			}
		});
		comboBox_2.setModel(new DefaultComboBoxModel<String>(new String[] {"1", "2", "3", "4"}));
		panel_12.add(comboBox_2);
		
		JPanel panel_13 = new JPanel();
		panel_13.setBackground(fondo);
		panel_10.add(panel_13);
		
		JLabel lblEstudiante = new JLabel("Estudiante");
		lblEstudiante.setFont(fuente);
		panel_13.add(lblEstudiante);
		lblEstudiante.setHorizontalAlignment(SwingConstants.TRAILING);
		
		comboBox_1.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED)
					cargarTabla();
			}
		});
		panel_13.add(comboBox_1);

		actualizarComboBoxEstudiantes();
		cargarTabla();
	}

	@Override
	public void cargarTabla() {
		if(comboBox_1.getItemCount() == 0)
			actualizarComboBoxEstudiantes();
		
		
		int anio = comboBox.getSelectedIndex() + 1,
			grupo = comboBox_2.getSelectedIndex() + 1,
			estudiante = comboBox_1.getSelectedIndex();
		
		if(anio > 0 && grupo > 0 && estudiante > -1){
			String[] pf = filial.getAsignaturasAprobadas1raConvo(anio, grupo, estudiante).toArray(new String[0]),
					 re = filial.getAsignaturasAprobadas2daConvo(anio, grupo, estudiante).toArray(new String[0]),
					 abonada = filial.getAsignaturasAbonadas(anio, grupo, estudiante).toArray(new String[0]),
					 mundiale = filial.getAsignaturasAMundial(anio, grupo, estudiante).toArray(new String[0]),
					 pendiente = filial.getAsignaturasAEvaluar(anio, grupo, estudiante).toArray(new String[0]);
					 
			int cantAprobadas = pf.length + re.length + abonada.length;
			int cantNoSuperadas = mundiale.length + pendiente.length;
			
			lblCantidadDeAprobadas.setText("Asignaturas de aprobadas: "+ cantAprobadas);
			lblAsignaturasNoSuperadas.setText("Asignaturas no superadas: "+ cantNoSuperadas);
			
			
			pfs.setListData(pf);
			res.setListData(re);
			abonadas.setListData(abonada);
			mundiales.setListData(mundiale);
			pendientes.setListData(pendiente);
		}
		else{
			String[] vacio = new String[0];
			
			pfs.setListData(vacio);
			res.setListData(vacio);
			abonadas.setListData(vacio);
			mundiales.setListData(vacio);
			pendientes.setListData(vacio);
			
			lblCantidadDeAprobadas.setText("Asignaturas de aprobadas: -");
			lblAsignaturasNoSuperadas.setText("Asignaturas no superadas: -");
		}
	}
	
	public void actualizarComboBoxEstudiantes(){
		int anio = comboBox.getSelectedIndex()+1,
			grupo = comboBox_2.getSelectedIndex()+1;
	
		String[] estudiantes = filial.getNombreEstudiantes(anio, grupo).toArray(new String[0]);
			
		comboBox_1.setModel(new DefaultComboBoxModel<String>(estudiantes));
	}

}
