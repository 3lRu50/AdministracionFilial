package interfaz;

import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Filial;
import logica.NoDocente;
import logica.Profesor;
import logica.Trabajador;
import util.TrabajadoresMejorPagadosTableModel;

public class VerTrabajadoresMejorPagados extends JPanel implements CargarTabla{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private TrabajadoresMejorPagadosTableModel modelo;
	private double salarioMaximo;
	private double total;
	private JLabel lblSalario;
	private JLabel lblPagoTotalColectivo;

	/**
	 * Create the panel.
	 */
	public VerTrabajadoresMejorPagados() {
		setBounds(100,100, 700, 500);
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver trabajadores mejor pagados\n");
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
		
		lblSalario = new JLabel();
		lblSalario.setHorizontalAlignment(SwingConstants.CENTER);
		lblSalario.setFont(new Font("Arial", Font.BOLD, 15));
		lblSalario.setBounds(50, 80, 290, 16);
		add(lblSalario);
		
		lblPagoTotalColectivo = new JLabel();
		lblPagoTotalColectivo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPagoTotalColectivo.setFont(new Font("Arial", Font.BOLD, 15));
		lblPagoTotalColectivo.setBounds(360, 81, 290, 16);
		add(lblPagoTotalColectivo);
		
		cargarTabla();
	}
	
	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		Filial filial = Filial.getInstancia();
		ArrayList<Trabajador> mejorPagados = filial.getTrabajadoresMejorPagados();
		
		
		if(mejorPagados.size() > 0){
			salarioMaximo = mejorPagados.get(0).calcularSalario();
			total = filial.getPagoTotalTrabajadores();
			
			lblSalario.setText("Pago total colectivo: " + total);
			lblPagoTotalColectivo.setText("Mayor salario: " + salarioMaximo);
		}
		String tipo = "";
		
		for(Trabajador t : mejorPagados){
			if(t instanceof Profesor) tipo = "Profesor";
			else if(t instanceof NoDocente) tipo = "No docente";
			
			modelo.addTrabajadore(t.getNombre(), tipo);
		}
	}
}
