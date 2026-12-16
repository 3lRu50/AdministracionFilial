package interfaz;


import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import static javax.swing.JOptionPane.*;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.PlanificacionDocente;
import util.ManejadorColorSobreComponente;
import util.PlanificacionTableModel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.SystemColor;
import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;

public class VerPlanificacion extends JPanel implements CargarTabla{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private PlanificacionTableModel modelo;
	private int anio;

	/**
	 * Create the panel.
	 */
	public VerPlanificacion(final Principal padre, final int anio) {
		if(anio > 6 || anio < 1)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 1 y 6");
		this.anio = anio;

		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));

		JLabel lblVerAsignaturas = new JLabel("Ver planificaci\u00F3n docente | a\u00F1o " + anio);
		lblVerAsignaturas.setBorder(new EmptyBorder(1, 1, 1, 1));
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);

		JPanel panel = new JPanel();
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));

		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 3, 150, 0));

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnAgregar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int planificacion = table.getSelectedRow();

				if(planificacion != -1){
					PlanificacionDocente p = filial.getPlanificacion(anio, planificacion);
					CrearPlanificacionDocente dialogo = new CrearPlanificacionDocente(padre, VerPlanificacion.this, anio,p);
					dialogo.setVisible(true);

				}
			}
		});
		btnModificar.setPreferredSize(new Dimension(90, 40));
		btnModificar.setMinimumSize(new Dimension(90, 40));
		btnModificar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.setPreferredSize(new Dimension(90, 40));
		btnEliminar.setMinimumSize(new Dimension(90, 40));
		btnEliminar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnEliminar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane);

		table = new JTable();
		modelo = new PlanificacionTableModel(anio);
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int planificacion = table.getSelectedRow();

				String mensaje =    "\n¿Desea eliminar la planificación docente?";
				int respuesta = NO_OPTION;

				if(planificacion != -1){
					respuesta = showConfirmDialog(padre, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_OPTION == respuesta){
						modelo.deletePlanificacion(planificacion);
						filial.eliminarPlanificacion(anio, planificacion);
					}
				}
			}
		});
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean noHayAsignaturas = !filial.hayAsignaturas(),
						noHayProfesores = !filial.hayProfesores();
				String mensaje = ""; 
				
				if(noHayAsignaturas && noHayProfesores)
					mensaje = "No se han registrado asignaturas ni profesores.";
				else if(noHayAsignaturas)
					mensaje = "No se han registrado asignaturas.";
				else if(noHayProfesores)
					mensaje = "No se han registrado profesores.";
				else{
					CrearPlanificacionDocente dialogo = new CrearPlanificacionDocente(padre, VerPlanificacion.this, anio);
					dialogo.setVisible(true);
				}
				
				if(!mensaje.equals(""))
					showMessageDialog(padre, mensaje, "ERROR", ERROR_MESSAGE);
			}
		});

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		for(PlanificacionDocente plan : filial.getPlanificaciones(anio))
			modelo.addPlanificacion(plan.getGrupo().getId(), plan.getProfesor().getNombre(), plan.getAsignatura().getNombre());
	}

}
