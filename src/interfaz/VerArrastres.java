package interfaz;

import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Arrastre;
import util.ArrastresTableModel;
import java.awt.BorderLayout;
import javax.swing.border.EmptyBorder;
import static interfaz.Principal.*;


public class VerArrastres extends JPanel implements CargarTabla {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private ArrastresTableModel modelo;
	private static Font fuente;

	/**
	 * Create the panel.
	 */
	public VerArrastres(Principal padre, int anio) {
		if(anio > 6 || anio < 2)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 2 y 6 (a\u00F1os con grupos arrastres)");
		
		

		fuente = new Font("Tahoma", Font.BOLD, 15);
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		setBackground(fondo);
		
		JLabel lblVerAsignaturas = new JLabel("Ver grupos arrastres | a\u00F1o " + anio);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		scrollPane.setBorder(new EmptyBorder(40, 20, 20, 20));
		add(scrollPane);

		table = new JTable();
		table.setBackground(colorTabla);
		table.setForeground(letra);
		table.setFont(fuente);
		modelo = new ArrastresTableModel(anio);
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		cargarTabla();
	}
	
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(Arrastre grupo : filial.getGruposArrastre(modelo.getAnio()))
			modelo.addArrastre(grupo.getId(), grupo.getAsignatura(), grupo.getCantEstudiantes() +"");
	}
}
