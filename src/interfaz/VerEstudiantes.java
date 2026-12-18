package interfaz;

import static interfaz.Principal.*;
import static javax.swing.JOptionPane.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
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

import logica.Filial;

public class VerEstudiantes extends JPanel implements CargarTabla{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private EstudianteTableModel modelo;
	private int grupo, anio;
	private Font fuente;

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

		fuente = new Font("Arial", Font.BOLD, 15);
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		modelo = new EstudianteTableModel();

		JPanel panel = new JPanel();
		panel.setBackground(fondo);
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 4, 100, 0));

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		panel_1.add(btnAgregar);
		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setFont(fuente);
		panel_1.add(btnModificar);
		btnModificar.setBackground(etiquetas);
		btnModificar.setForeground(letra);
		btnModificar.setPreferredSize(new Dimension(90, 40));
		btnModificar.setMinimumSize(new Dimension(90, 40));
		btnModificar.setMaximumSize(new Dimension(90, 40));

		JButton btnNotas = new JButton("Notas");
		btnNotas.setFont(fuente);
		btnNotas.setBackground(etiquetas);
		btnNotas.setForeground(letra);
		btnNotas.setPreferredSize(new Dimension(90, 40));
		btnNotas.setMinimumSize(new Dimension(90, 40));
		btnNotas.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnNotas);

		JButton btnEliminar = new JButton("Eliminar");
		panel_1.add(btnEliminar);
		btnEliminar.setFont(fuente);
		btnEliminar.setBackground(etiquetas);
		btnEliminar.setForeground(letra);
		btnEliminar.setPreferredSize(new Dimension(90, 40));
		btnEliminar.setMinimumSize(new Dimension(90, 40));
		btnEliminar.setMaximumSize(new Dimension(90, 40));

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		panel.add(scrollPane, BorderLayout.CENTER);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));

		table = new JTable();
		table.setFont(new Font("Tahoma", Font.BOLD, 15));
		table.setForeground(letra);
		table.setBackground(colorTabla);
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int estudiante = table.getSelectedRow();

				int respuesta = NO_OPTION;

				if(estudiante != -1){
					String mensaje =    "Si un estudiante es eliminado, también lo serán " +
							"las evaluaciones relacionadas." +
							"\n¿Desea eliminar el estudiante?";
		
					respuesta = showConfirmDialog(padre, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_OPTION == respuesta){
						modelo.deleteEstudiante(estudiante);
						filial.eliminarEstudiante(anio, grupo, estudiante);
					}
				}
				else showMessageDialog(VerEstudiantes.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);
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
					else JOptionPane.showMessageDialog(padre, "ERROR: no hay asignaturas registradas", "ERROR", ERROR_MESSAGE);
				else showMessageDialog(VerEstudiantes.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);
			}
		});
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table.getSelectedRow();
				if(index != -1){
					Estudiante est = Filial.getInstancia().getEstudiante(anio, grupo, index);
					AgregarEstudiante dialog = new AgregarEstudiante(padre, VerEstudiantes.this, anio, grupo,est);
					dialog.setVisible(true);
				}
				else showMessageDialog(VerEstudiantes.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

			}
		});
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarEstudiante dialogo = new AgregarEstudiante(padre, VerEstudiantes.this, anio, grupo);
				dialogo.setVisible(true);
				padre.puedeInicializar = false;
			}
		});

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		for(Estudiante n : filial.getEstudiantesGrupo(anio, grupo))
			modelo.addEstudiante(n.getCarnetId(), n.getNombre(), n.getDireccion(), n.getCentroLaboral(), n.getOrganismo(), n.getArrastre1(), n.getArrastre2());
	}
}
