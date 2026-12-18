package interfaz;

import static javax.swing.JOptionPane.*;
import static interfaz.Principal.*;
import static javax.swing.JOptionPane.NO_OPTION;
import static javax.swing.JOptionPane.WARNING_MESSAGE;
import static javax.swing.JOptionPane.YES_NO_OPTION;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Profesor;
import util.ManejadorColorSobreComponente;
import util.ProfesorTableModel;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;

public class VerProfesores extends JPanel implements CargarTabla{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private ProfesorTableModel modelo;
	private Font fuente;


	/**
	 * Create the panel.
	 */
	public VerProfesores(final Principal padre) {
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		setBackground(fondo);
		fuente = new Font("Tahoma", Font.BOLD, 15);
		
		JLabel lblVerAsignaturas = new JLabel("Ver profesores");
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);

		JPanel panel = new JPanel();
		panel.setBackground(fondo);
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 3, 150, 0));

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnAgregar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setFont(fuente);
		btnModificar.setBackground(etiquetas);
		btnModificar.setForeground(letra);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int profe = table.getSelectedRow();

				if(profe != -1){
					Profesor p = filial.getProfesor(profe);
					AgregarProfesor dialog = new AgregarProfesor(padre, VerProfesores.this, p);
					dialog.setVisible(true);
				}
				else showMessageDialog(VerProfesores.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);
			}
		});
		btnModificar.setPreferredSize(new Dimension(90, 40));
		btnModificar.setMinimumSize(new Dimension(90, 40));
		btnModificar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(fuente);
		btnEliminar.setBackground(etiquetas);
		btnEliminar.setForeground(letra);
		btnEliminar.setPreferredSize(new Dimension(90, 40));
		btnEliminar.setMinimumSize(new Dimension(90, 40));
		btnEliminar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnEliminar);
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int profe = table.getSelectedRow();

				String mensaje =    "Si un profesor es eliminado, también serán las " +
						"planificaciones docentes relacionadas." +
						"\n¿Desea eliminar el profesor?";
				int respuesta = NO_OPTION;

				if(profe != -1){
					respuesta = showConfirmDialog(padre, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_NO_OPTION == respuesta){
						modelo.deleteProfesor(profe);
						filial.eliminarProfesor(profe);
					}
				}
				else showMessageDialog(VerProfesores.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

			}
		});
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarProfesor dialogo = new AgregarProfesor(padre, VerProfesores.this);
				dialogo.setVisible(true);
				padre.puedeInicializar = false;
			}
		});

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane);

		table = new JTable();
		table.setForeground(letra);
		table.setBackground(colorTabla);
		table.setFont(fuente);
		modelo = new ProfesorTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);

		cargarTabla();
	}


	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		for(Profesor profe : filial.getProfesores())
			modelo.addProfesor(profe.getCarnetId(), profe.getNombre(), profe.getDireccion(), profe.calcularSalario() +"", profe.getCatCientifica().name(), profe.getCatDocente().name(), profe.getCentroLaboral(), profe.getOrganismo());
	}

}
