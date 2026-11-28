package interfaz;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import java.awt.Color;

import javax.swing.JScrollPane;
import javax.swing.JTable;

import util.AsignaturaTableModel;

import javax.swing.JButton;

import logica.Asignatura;
import logica.Filial;

public class VerAsignaturas extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private AsignaturaTableModel modelo;

	/**
	 * Create the panel.
	 */
	public VerAsignaturas() {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver asignaturas");
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(Color.BLUE);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 30);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 150, 600, 330);
		add(scrollPane);
		
		table = new JTable();
		modelo = new AsignaturaTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(550, 90, 100, 25);
		add(btnEliminar);
		
		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(300, 90, 100, 25);
		add(btnModificar);
	}
	
	public void cargarTabla(){
		for(Asignatura asig : Filial.getInstancia().getAsignaturas())
			modelo.addAsignatura(asig.getNombre(), asig.getAnio() +"", asig.getSemestre()+"", asig.getHorasLect()+"");
	}
}
