package interfaz;

import java.awt.Font;
import java.awt.SystemColor;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Filial;
import logica.NoDocente;
import logica.Profesor;
import logica.Trabajador;
import util.AuxilarReporteTrabajadores;
import util.TrabajadoresMejorPagadosTableModel;

public class VerTrabajadoresMejorPagados extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private TrabajadoresMejorPagadosTableModel modelo;

	/**
	 * Create the panel.
	 */
	public VerTrabajadoresMejorPagados() {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver trabajadores mejor pagados");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 20));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 140, 600, 330);
		add(scrollPane);

		table = new JTable();
		modelo = new TrabajadoresMejorPagadosTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JLabel lblSalario = new JLabel("Salario: ");
		lblSalario.setHorizontalAlignment(SwingConstants.CENTER);
		lblSalario.setFont(new Font("Arial", Font.BOLD, 15));
		lblSalario.setBounds(50, 80, 290, 16);
		add(lblSalario);
		
		JLabel lblPagoTotalColectivo = new JLabel("Pago total colectivo");
		lblPagoTotalColectivo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPagoTotalColectivo.setFont(new Font("Arial", Font.BOLD, 15));
		lblPagoTotalColectivo.setBounds(360, 81, 290, 16);
		add(lblPagoTotalColectivo);
	}
	
	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		
		AuxilarReporteTrabajadores aux = Filial.getInstancia().getTrabajadoresMejorPagados();
		String tipo = "";
		
		for(Trabajador t : aux.getTrabajadores()){
			if(t instanceof Profesor) tipo = "Profesor";
			else if(t instanceof NoDocente) tipo = "No docente";
			
			modelo.addTrabajadore(t.getNombre(), tipo);
		}
	}
}
