package interfaz;

import static interfaz.Principal.*;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.NoDocente;
import logica.Profesor;
import logica.Trabajador;
import util.TrabajadoresMejorPagadosTableModel;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;
import java.awt.Color;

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
	private JPanel panel;
	private JPanel panel_1;
	private Font fuente;

	/**
	 * Create the panel.
	 */
	public VerTrabajadoresMejorPagados() {
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));
		fuente = new Font("Tahoma", Font.BOLD, 15);
		
		JLabel lblVerAsignaturas = new JLabel("Ver trabajadores mejor pagados\n");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(etiquetas);
		lblVerAsignaturas.setForeground(letra);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);
		modelo = new TrabajadoresMejorPagadosTableModel();
		
		panel = new JPanel();
		panel.setBackground(fondo);
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));
		
		panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 2, 200, 0));
		
		lblSalario = new JLabel();
		lblSalario.setBackground(fondo);
		lblSalario.setForeground(Color.BLACK);

		lblSalario.setPreferredSize(new Dimension(90, 40));
		lblSalario.setMinimumSize(new Dimension(90, 40));
		lblSalario.setMaximumSize(new Dimension(90, 40));
		lblSalario.setOpaque(true);
		panel_1.add(lblSalario);
		lblSalario.setHorizontalAlignment(SwingConstants.CENTER);
		lblSalario.setFont(new Font("Arial", Font.BOLD, 15));
		
		lblPagoTotalColectivo = new JLabel();
		lblPagoTotalColectivo.setForeground(Color.BLACK);
		lblPagoTotalColectivo.setBackground(fondo);

		lblPagoTotalColectivo.setPreferredSize(new Dimension(90, 40));
		lblPagoTotalColectivo.setMinimumSize(new Dimension(90, 40));
		lblPagoTotalColectivo.setMaximumSize(new Dimension(90, 40));
		lblPagoTotalColectivo.setOpaque(true);
		panel_1.add(lblPagoTotalColectivo);
		lblPagoTotalColectivo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPagoTotalColectivo.setFont(new Font("Arial", Font.BOLD, 15));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane);
		
				table = new JTable();
				table.setFont(fuente);
				table.setBackground(colorTabla);
				table.setForeground(letra);
				table.setModel(modelo);
				scrollPane.setViewportView(table);
		
		cargarTabla();
	}
	
	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		ArrayList<Trabajador> mejorPagados = filial.getTrabajadoresMejorPagados();
		
		
		if(mejorPagados.size() > 0){
			salarioMaximo = mejorPagados.get(0).calcularSalario();
			total = filial.getPagoTotalTrabajadores();
			
			lblSalario.setText("Pago total colectivo: $" + total);
			lblPagoTotalColectivo.setText("Mayor salario: $" + salarioMaximo);
		}
		String tipo = "";
		
		for(Trabajador t : mejorPagados){
			if(t instanceof Profesor) tipo = "Profesor";
			else if(t instanceof NoDocente) tipo = "No docente";
			
			modelo.addTrabajadore(t.getNombre(), tipo);
		}
	}
}
