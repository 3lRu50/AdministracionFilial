package interfaz;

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

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Cursor;
import java.awt.Dimension;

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
		fuente = new Font("Arial", Font.PLAIN, padre.getHeight() / 50);
		setLayout(new BorderLayout(30, 30));
		
		JPanel panel = new JPanel();
		add(panel, BorderLayout.NORTH);
		panel.setBorder(null);
		panel.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
		panel.setLayout(new BorderLayout(0, 0));
		
		JLabel lblVerAsignaturas = new JLabel("Ver asignaturas");
		lblVerAsignaturas.setBorder(new EmptyBorder(1, 1, 1, 1));
		panel.add(lblVerAsignaturas, BorderLayout.NORTH);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EmptyBorder(20, 40, 0, 40));
		panel.add(panel_1);
		panel_1.setLayout(new GridLayout(0, 3, 200, 0));
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setPreferredSize(new Dimension(90, 40));
		btnAgregar.setMinimumSize(new Dimension(90, 40));
		btnAgregar.setMaximumSize(new Dimension(90, 40));
		panel_1.add(btnAgregar);
		btnAgregar.setFont(fuente);
		
		JButton btnModificar = new JButton("Modificar");
		panel_1.add(btnModificar);
		btnModificar.setFont(fuente);
		
		JButton btnEliminar = new JButton("Eliminar");
		panel_1.add(btnEliminar);
		btnEliminar.setFont(fuente);
		btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int asignatura = table.getSelectedRow();

				if(asignatura != -1){
					
					filial.eliminarAsignatura(asignatura);
					modelo.deleteAsignatura(asignatura);
					
				}
			}
		});
		
		//btnEliminar.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarAsignatura dialogo = new AgregarAsignatura(padre, VerAsignaturas.this);
				dialogo.setVisible(true);
			}
		});
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		add(scrollPane);
		
		table = new JTable();
		modelo = new AsignaturaTableModel();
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
