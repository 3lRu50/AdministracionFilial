package interfaz;

import javax.swing.JPanel;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

import javax.swing.JScrollPane;
import javax.swing.JTable;

import util.AsignaturaTableModel;

import javax.swing.JButton;

import logica.Asignatura;
import logica.Filial;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class VerAsignaturas extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private AsignaturaTableModel modelo;
	private VerRankingArrastres vR = new VerRankingArrastres();

	/**
	 * Create the panel.
	 */
	public VerAsignaturas(final Principal padre) {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver asignaturas");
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
		modelo = new AsignaturaTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarAsignatura dialogo = new AgregarAsignatura(padre, VerAsignaturas.this);
				dialogo.setVisible(true);
				cargarTabla();
			}
		});
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int asignatura = table.getSelectedRow();

				if(asignatura != -1){
					
					Filial.getInstancia().eliminarAsignatura(asignatura);
					modelo.deleteAsignatura(asignatura);
					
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
		
		for(Asignatura asig : Filial.getInstancia().getAsignaturas())
			modelo.addAsignatura(asig.getNombre(), asig.getAnio() +"", asig.getSemestre()+"", asig.getHorasLect()+"");
	}
}
