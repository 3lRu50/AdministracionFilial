package interfaz;

import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Estudiante;
import logica.Filial;
import util.EstudianteTableModel;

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
		setLayout(null);

		JLabel lblVerAsignaturas = new JLabel("Ver estudiantes | grupo " + grupo + ", a\u00F1o " + anio);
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
		modelo = new EstudianteTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int estudiante = table.getSelectedRow();

				if(estudiante != -1){
					modelo.deleteEstudiante(estudiante);
					Filial.getInstancia().eliminarEstudiante(anio, grupo, estudiante);
				}
			}
		});
		btnEliminar.setBounds(510, 90, 100, 25);
		add(btnEliminar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnModificar.setBounds(230, 90, 100, 25);
		add(btnModificar);

		JButton btnNotas = new JButton("Notas");
		btnNotas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int estudiante = table.getSelectedRow();
				
				boolean hayAsignaturas = Filial.getInstancia().hayAsignaturas();
				
				if(estudiante != -1)
					if(hayAsignaturas){
						VerNotas dialogo = new VerNotas(padre, anio, grupo, estudiante);

						dialogo.setVisible(true);
					}
					else JOptionPane.showMessageDialog(padre, "ERROR: no hay asignaturas registradas", "ERROR", JOptionPane.ERROR_MESSAGE);
			}
		});
		btnNotas.setBounds(370, 90, 100, 25);
		add(btnNotas);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarEstudiante dialogo = new AgregarEstudiante(padre, VerEstudiantes.this, anio, grupo);
			
				dialogo.setVisible(true);
			}
		});
		btnAgregar.setBounds(90, 90, 100, 25);
		add(btnAgregar);

		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(Estudiante n : Filial.getInstancia().getEstudiantesGrupo(anio, grupo))
			modelo.addEstudiante(n.getCarnetId(), n.getNombre(), n.getDireccion(), n.getCentroLaboral(), n.getCentroLaboral(), n.getArrastre1(), n.getArrastre2());
	}
}
