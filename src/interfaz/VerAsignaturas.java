package interfaz;

import static javax.swing.JOptionPane.*;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import util.AsignaturaTableModel;
import util.ManejadorColorSobreComponente;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

import logica.Asignatura;
import logica.PlanEstudio;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Dimension;
import static interfaz.Principal.*;

public class VerAsignaturas extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private AsignaturaTableModel modelo;
	private Font fuente;


	/**
	 * Create the panel.
	 */
	public VerAsignaturas(final Principal padre) {

		fuente = new Font("Arial", Font.BOLD, 15);
		setLayout(new BorderLayout(0, 0));

		JLabel lblVerAsignaturas = new JLabel("Ver asignaturas");
		lblVerAsignaturas.setBorder(new EmptyBorder(1, 1, 1, 1));
		add(lblVerAsignaturas, BorderLayout.NORTH);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		modelo = new AsignaturaTableModel();

		JPanel panel = new JPanel();
		panel.setBackground(fondo);
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));

		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel_1.setBackground(fondo);
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 3, 150, 0));

		JButton btnAgregar = new JButton("Agregar");
		panel_1.add(btnAgregar);
		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBackground(etiquetas);
		btnModificar.setForeground(letra);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int index = table.getSelectedRow();
				if(index != -1){
					Asignatura a = PlanEstudio.getInstancia().obtenerAsignatura(index);
					AgregarAsignatura dialog = new AgregarAsignatura(padre, VerAsignaturas.this, a);
					dialog.setVisible(true);


				}
				else showMessageDialog(VerAsignaturas.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

			}
		});
		panel_1.add(btnModificar);
		btnModificar.setFont(fuente);

		JButton btnEliminar = new JButton("Eliminar");
		panel_1.add(btnEliminar);
		btnEliminar.setBackground(etiquetas);
		btnEliminar.setForeground(letra);
		btnEliminar.setFont(fuente);
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int asignatura = table.getSelectedRow();

				if(asignatura != -1){
					String mensaje =    "Si una asignatura es eliminada, también lo serán las evaluaciones " +
							"y planificaciones docentes relacionadas." +
							"\n¿Desea eliminar la asignatura?";
					int respuesta = NO_OPTION;

					
					respuesta = showConfirmDialog(padre, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_OPTION == respuesta){
						filial.eliminarAsignatura(asignatura);
						modelo.deleteAsignatura(asignatura);
					}
				}
				else showMessageDialog(VerAsignaturas.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

				
			}
		});


		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarAsignatura dialogo = new AgregarAsignatura(padre, VerAsignaturas.this);
				dialogo.setVisible(true);
				padre.puedeInicializar = false;
			}
		});

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setForeground(letra);
		scrollPane.setBackground(fondo);
		panel.add(scrollPane);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));

		table = new JTable();
		table.setFont(new Font("Tahoma", Font.BOLD, 15));
		table.setBackground(colorTabla);
		table.setForeground(letra);
		table.setModel(modelo);
		table.setBorder(new EmptyBorder(30, 30, 30, 30));
		scrollPane.setViewportView(table);

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		for(Asignatura asig : filial.getAsignaturas())
			modelo.addAsignatura(asig.getNombre(), asig.getAnio() +"", asig.getSemestre()+"", asig.getHorasLect()+"");
	}
}
