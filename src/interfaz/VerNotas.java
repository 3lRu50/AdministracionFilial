package interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JLabel;

import java.awt.Font;
import java.awt.SystemColor;

import javax.swing.SwingConstants;

import util.VerNotasTableModel;

import java.awt.Color;

import logica.Evaluacion;
import logica.Filial;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VerNotas extends JDialog implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private int anio, grupo, estudiante;
	private VerNotasTableModel modelo;


	/**
	 * Create the dialog.
	 */
	public VerNotas(final Principal padre, final int anio, final int grupo, final int estudiante) {
		super(padre, true);
		if(anio > 6 || anio < 1)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 1 y 6");
		if(grupo > 4 || grupo < 1)
			throw new IllegalArgumentException("ERROR: el grupo debe estar entre 1 y 4");
		if(estudiante < 0)
			throw new IllegalArgumentException("ERROR: se debe seleccionar un estudiante");
		
		this.anio = anio;
		this.grupo = grupo;
		this.estudiante = estudiante;
		
		
		setBounds(100, 100, 715, 500);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 130, 600, 275);
		contentPanel.add(scrollPane);
		{
			modelo = new VerNotasTableModel();
			
			table = new JTable();
			table.setModel(modelo);
			scrollPane.setViewportView(table);
		}
		
		JLabel lblNotas = new JLabel("Notas | " + filial.getEstudiante(anio, grupo, estudiante).getNombre());
		lblNotas.setOpaque(true);
		lblNotas.setBackground(SystemColor.textHighlight);
		lblNotas.setHorizontalAlignment(SwingConstants.CENTER);
		lblNotas.setForeground(Color.BLACK);
		lblNotas.setFont(new Font("Arial", Font.BOLD, 20));
		lblNotas.setBounds(0, 0, 697, 50);
		contentPanel.add(lblNotas);
		
		JButton btnAgregarNota = new JButton("Agregar nota");
		btnAgregarNota.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AgregarNota dialogo = new AgregarNota(padre, VerNotas.this, anio, grupo, estudiante);
				
				dialogo.setVisible(true);
			}
		});
		btnAgregarNota.setBounds(50, 75, 110, 25);
		contentPanel.add(btnAgregarNota);
		
		JButton btnEliminarNota = new JButton("Eliminar nota");
		btnEliminarNota.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int evaluacion = table.getSelectedRow();
				
				if(evaluacion != -1){
					modelo.deleteEvaluacion(evaluacion);
					
					Filial.getInstancia().eliminarEvaluacion(anio, grupo, estudiante, evaluacion);
				}
			}
		});
		btnEliminarNota.setBounds(540, 75, 110, 25);
		contentPanel.add(btnEliminarNota);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		
		cargarTabla();
	}
	
	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);
		
		for(Evaluacion e : Filial.getInstancia().getEvaluaciones(anio, grupo, estudiante)){
			String nota1 = e.getNota1() +"", nota2 = e.getNota2() +"", abonado = "";
			
			if(e.isAbonado()){
				abonado = nota1;
				nota1 = "";
				nota2 = "";
			}
			
			if(nota2.equals("0"))
				nota2 = "";
					
			
			modelo.addEvaluacion(e.getAsignatura(), nota1, nota2, abonado, e.getNotaFinal() +"");
		}
	}
}
