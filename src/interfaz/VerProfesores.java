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
import logica.Profesor;
import util.ProfesorTableModel;

public class VerProfesores extends JPanel implements CargarTabla{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private ProfesorTableModel modelo;
	

	/**
	 * Create the panel.
	 */
	public VerProfesores(final Principal padre) {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver profesores");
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
		modelo = new ProfesorTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarProfesor dialogo = new AgregarProfesor(padre, VerProfesores.this);
				dialogo.setVisible(true);
			}
		});
		btnAgregar.setBounds(50, 90, 100, 25);
		add(btnAgregar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int profe = table.getSelectedRow();

				if(profe != -1){
					modelo.deleteProfesor(profe);
					Filial.getInstancia().eliminarProfesor(profe);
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
		
		for(Profesor profe : Filial.getInstancia().getProfesores())
			modelo.addProfesor(profe.getCarnetId(), profe.getNombre(), profe.getDireccion(), profe.calcularSalario() +"", profe.getCatCientifica().name(), profe.getCatDocente().name(), profe.getCentroLaboral(), profe.getOrganismo());;
	}

}
