package interfaz;

import java.awt.Font;
import java.awt.SystemColor;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Arrastre;
import logica.Filial;
import util.ArrastresTableModel;

public class VerArrastres extends JPanel implements CargarTabla {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private ArrastresTableModel modelo;

	/**
	 * Create the panel.
	 */
	public VerArrastres(int anio) {
		if(anio > 6 || anio < 2)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 2 y 6 (a\u00F1os con grupos arrastres)");
		
		
		
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver grupos arrastres | a\u00F1o " + anio);
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 20));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 136, 600, 334);
		add(scrollPane);

		table = new JTable();
		modelo = new ArrastresTableModel(anio);
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		cargarTabla();
	}
	
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(Arrastre grupo : Filial.getInstancia().getGruposArrastre(modelo.getAnio()))
			modelo.addArrastre(grupo.getId(), grupo.getAsignatura(), grupo.getCantEstudiantes() +"");
	}
}
