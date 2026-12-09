package interfaz;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import logica.Estudiante;
import util.EstudianteTableModel;
import util.ManejadorColorSobreComponente;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;

public class VerEstudiantes extends JPanel implements CargarTabla{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private EstudianteTableModel modelo;
	private int grupo, anio;

	/**
	 * Create the panel.
	 */
	public VerEstudiantes(final Principal padre, final int anio, final int grupo){
		if(anio > 6 || anio < 1)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 1 y 6");

		if(grupo > 4 || grupo < 1)
			throw new IllegalArgumentException("ERROR: el grupo debe estar entre 1 y 4");

		this.grupo = grupo;
		this.anio = anio;

		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		modelo = new EstudianteTableModel();
														
														JPanel panel = new JPanel();
														add(panel, BorderLayout.CENTER);
														panel.setLayout(new BorderLayout(0, 0));
														
														JPanel panel_1 = new JPanel();
														panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
														panel.add(panel_1, BorderLayout.NORTH);
														panel_1.setLayout(new GridLayout(0, 4, 100, 0));
														
														JButton btnAgregar = new JButton("Agregar");
														panel_1.add(btnAgregar);
														btnAgregar.setPreferredSize(new Dimension(90, 40));
														btnAgregar.setMinimumSize(new Dimension(90, 40));
														btnAgregar.setMaximumSize(new Dimension(90, 40));
														
																JButton btnModificar = new JButton("Modificar");
																panel_1.add(btnModificar);
																btnModificar.setPreferredSize(new Dimension(90, 40));
																btnModificar.setMinimumSize(new Dimension(90, 40));
																btnModificar.setMaximumSize(new Dimension(90, 40));
																
																		JButton btnNotas = new JButton("Notas");
																		btnNotas.setPreferredSize(new Dimension(90, 40));
																		btnNotas.setMinimumSize(new Dimension(90, 40));
																		btnNotas.setMaximumSize(new Dimension(90, 40));
																		panel_1.add(btnNotas);
																		
																				JButton btnEliminar = new JButton("Eliminar");
																				panel_1.add(btnEliminar);
																				btnEliminar.setPreferredSize(new Dimension(90, 40));
																				btnEliminar.setMinimumSize(new Dimension(90, 40));
																				btnEliminar.setMaximumSize(new Dimension(90, 40));
																				
																						JScrollPane scrollPane = new JScrollPane();
																						panel.add(scrollPane, BorderLayout.CENTER);
																						scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
																						
																								table = new JTable();
																								table.setModel(modelo);
																								scrollPane.setViewportView(table);
																								btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
																								btnEliminar.addActionListener(new ActionListener() {
																									public void actionPerformed(ActionEvent e) {
																										int estudiante = table.getSelectedRow();

																										if(estudiante != -1){
																											modelo.deleteEstudiante(estudiante);
																											filial.eliminarEstudiante(anio, grupo, estudiante);
																										}
																									}
																								});
																								btnNotas.addActionListener(new ActionListener() {
																									public void actionPerformed(ActionEvent e) {
																										int estudiante = table.getSelectedRow();
																										
																										boolean hayAsignaturas = filial.hayAsignaturas();
																										
																										if(estudiante != -1)
																											if(hayAsignaturas){
																												VerNotas dialogo = new VerNotas(padre, anio, grupo, estudiante);

																												dialogo.setVisible(true);
																											}
																											else JOptionPane.showMessageDialog(padre, "ERROR: no hay asignaturas registradas", "ERROR", JOptionPane.ERROR_MESSAGE);
																									}
																								});
																								btnModificar.addActionListener(new ActionListener() {
																									public void actionPerformed(ActionEvent e) {
																									}
																								});
																								btnAgregar.addActionListener(new ActionListener() {
																									public void actionPerformed(ActionEvent e) {
																										AgregarEstudiante dialogo = new AgregarEstudiante(padre, VerEstudiantes.this, anio, grupo);
																									
																										dialogo.setVisible(true);
																									}
																								});

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(Estudiante n : filial.getEstudiantesGrupo(anio, grupo))
			modelo.addEstudiante(n.getCarnetId(), n.getNombre(), n.getDireccion(), n.getOrganismo(), n.getCentroLaboral(), n.getArrastre1(), n.getArrastre2());
	}
}
