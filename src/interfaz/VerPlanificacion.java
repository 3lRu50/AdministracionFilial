package interfaz;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Filial;
import logica.PlanificacionDocente;
import util.PlanificacionTableModel;

import java.awt.SystemColor;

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
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver planificaci\u00F3n docente | a\u00F1o " + anio);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 20));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 150, 600, 330);
		add(scrollPane);
		
		table = new JTable();
		modelo = new PlanificacionTableModel(anio);
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrearPlanificacionDocente dialogo = new CrearPlanificacionDocente(padre, VerPlanificacion.this, anio);
				
				dialogo.setVisible(true);
			}
		});
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int planificacion = table.getSelectedRow();

				if(planificacion != -1){
					modelo.deletePlanificacion(planificacion);
					Filial.getInstancia().eliminarPlanificacion(anio, planificacion);
				}
			}
		});
		btnEliminar.setBounds(550, 90, 100, 25);
		add(btnEliminar);
		
		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(300, 90, 100, 25);
		add(btnModificar);
		
		cargarTabla();
	}
	
	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(PlanificacionDocente plan : Filial.getInstancia().getPlanificaciones(anio))
			modelo.addPlanificacion(plan.getGrupo().getId(), plan.getProfesor().getNombre(), plan.getAsignatura().getNombre());
	}

}
