package interfaz;

import java.awt.Font;
import java.awt.SystemColor;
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
import util.NoDocenteTableModel;

public class VerNoDocentes extends JPanel implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private NoDocenteTableModel modelo;

	/**
	 * Create the panel.
	 */
	public VerNoDocentes(final Principal padre){
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver no docentes");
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
		modelo = new NoDocenteTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarNoDocente dialogo = new AgregarNoDocente(padre, VerNoDocentes.this);
				dialogo.setVisible(true);
			}
		});
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int noDocente = table.getSelectedRow();

				if(noDocente != -1){
					modelo.deleteNoDocente(noDocente);
					Filial.getInstancia().eliminarNoDocente(noDocente);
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
		
		for(NoDocente n : Filial.getInstancia().getNoDocentes())
			modelo.addNoDocente(n.getCarnetId(), n.getNombre(), n.getDireccion(), n.calcularSalario() +"", n.getAreaLaboral().name());
	}
}
