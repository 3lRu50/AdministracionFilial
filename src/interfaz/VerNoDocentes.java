package interfaz;

import static interfaz.Principal.*;
import static javax.swing.JOptionPane.*;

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

import logica.Filial;
import logica.NoDocente;
import util.ManejadorColorSobreComponente;
import util.NoDocenteTableModel;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;

public class VerNoDocentes extends JPanel implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private NoDocenteTableModel modelo;
	private Font fuente;

	/**
	 * Create the panel.
	 */
	public VerNoDocentes(final Principal padre){
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		fuente = new Font("Tahoma", Font.BOLD, 15);
		
		JLabel lblVerAsignaturas = new JLabel("Ver no docentes");
		lblVerAsignaturas.setBorder(new EmptyBorder(1, 1, 1, 1));
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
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
		panel_1.add(btnAgregar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setFont(fuente);
		btnModificar.setBackground(etiquetas);
		btnModificar.setForeground(letra);
		btnModificar.setPreferredSize(new Dimension(90, 40));
		btnModificar.setMinimumSize(new Dimension(90, 40));
		btnModificar.setMaximumSize(new Dimension(90, 40));
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int noDocente = table.getSelectedRow();

				if(noDocente != -1){
					NoDocente n = Filial.getInstancia().getNoDocente(noDocente);
					AgregarNoDocente dialog = new AgregarNoDocente(padre, VerNoDocentes.this, n);
					dialog.setVisible(true);
				}
				else showMessageDialog(VerNoDocentes.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

			}
		});
		panel_1.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(fuente);
		btnEliminar.setBackground(etiquetas);
		btnEliminar.setForeground(letra);
		btnEliminar.setPreferredSize(new Dimension(90, 40));
		btnEliminar.setMinimumSize(new Dimension(90, 40));
		btnEliminar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnEliminar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane, BorderLayout.CENTER);

		table = new JTable();
		table.setBackground(colorTabla);
		table.setForeground(letra);
		table.setFont(fuente);
		modelo = new NoDocenteTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int noDocente = table.getSelectedRow();

				String mensaje =  "\n¿Desea eliminar el trabajador no docente?";
				int respuesta = NO_OPTION;

				if(noDocente != -1){
					respuesta = showConfirmDialog(padre, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_OPTION == respuesta){
						modelo.deleteNoDocente(noDocente);
						filial.eliminarNoDocente(noDocente);
					}
				}
				else showMessageDialog(VerNoDocentes.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);

			}
		});

		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarNoDocente dialogo = new AgregarNoDocente(padre, VerNoDocentes.this);
				dialogo.setVisible(true);
				padre.puedeInicializar = false;
			}
		});

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		for(NoDocente n : filial.getNoDocentes())
			modelo.addNoDocente(n.getCarnetId(), n.getNombre(), n.getDireccion(), n.calcularSalario() +"", n.getAreaLaboral().name());
	}
}
