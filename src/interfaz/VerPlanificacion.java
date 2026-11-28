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

public class VerPlanificacion extends JPanel {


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
	public VerPlanificacion() {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver planificaciones docentes");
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
		modelo = new PlanificacionTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			}
		});
		btnEliminar.setBounds(550, 90, 100, 25);
		add(btnEliminar);
		
		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(300, 90, 100, 25);
		add(btnModificar);
	}
	
	public void cargarTabla(){
		for(PlanificacionDocente plan : Filial.getInstancia().getPlanificaciones(anio))
			modelo.addPlanificacion(plan.getGrupo().getId(), plan.getProfesor().getNombre(), plan.getAsignatura().getNombre());
	}

}
