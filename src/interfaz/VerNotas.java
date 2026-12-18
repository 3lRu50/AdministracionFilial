package interfaz;

import static interfaz.Principal.*;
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
import javax.swing.SwingConstants;

import util.ManejadorColorSobreComponente;
import util.VerNotasTableModel;

import java.awt.Color;

import logica.Evaluacion;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import static javax.swing.JOptionPane.*;

public class VerNotas extends JDialog implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private int anio, grupo, estudiante;
	private VerNotasTableModel modelo;
	private Font fuente;


	/**
	 * Create the dialog.
	 */
	public VerNotas(final Principal padre, final int anio, final int grupo, final int estudiante) {
		super(padre, "Notas", true);
		setAlwaysOnTop(true);
		
		if(anio > 6 || anio < 1)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 1 y 6");
		if(grupo > 4 || grupo < 1)
			throw new IllegalArgumentException("ERROR: el grupo debe estar entre 1 y 4");
		if(estudiante < 0)
			throw new IllegalArgumentException("ERROR: se debe seleccionar un estudiante");

		this.anio = anio;
		this.grupo = grupo;
		this.estudiante = estudiante;

		fuente = new Font("Tahoma", Font.BOLD, 13);
		setBackground(fondo);
		setSize(715, 500);
		setLocationRelativeTo(padre);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(0, 0, 0, 0));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		setResizable(false);

		JLabel lblNotas = new JLabel("Notas | " + filial.getEstudiante(anio, grupo, estudiante).getNombre());
		lblNotas.setOpaque(true);
		lblNotas.setBackground(etiquetas);
		lblNotas.setHorizontalAlignment(SwingConstants.CENTER);
		lblNotas.setForeground(letra);
		lblNotas.setFont(new Font("Tahoma", Font.BOLD, 42));
		contentPanel.add(lblNotas, BorderLayout.NORTH);

		JPanel panel = new JPanel();
		panel.setBackground(fondo);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(fondo);
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(0, 2, 150, 0));

		JButton btnAgregarNota = new JButton("Agregar nota");
		btnAgregarNota.setFont(fuente);
		btnAgregarNota.setBackground(etiquetas);
		btnAgregarNota.setForeground(letra);
		panel_1.add(btnAgregarNota);

		JButton btnEliminarNota = new JButton("Eliminar nota");
		panel_1.add(btnEliminarNota);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(fondo);
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane);

		table = new JTable();
		table.setFont(fuente);
		table.setForeground(letra);
		table.setBackground(colorTabla);
		modelo = new VerNotasTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		btnEliminarNota.setBackground(etiquetas);
		btnEliminarNota.setForeground(letra);
		btnEliminarNota.setFont(fuente);
		btnEliminarNota.addMouseListener(new ManejadorColorSobreComponente(Color.RED, Color.WHITE));
		btnEliminarNota.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int evaluacion = table.getSelectedRow();

				String mensaje =    "\n¿Está seguro de eliminar la nota?";
				int respuesta = NO_OPTION;

				if(evaluacion != -1){
					respuesta = showConfirmDialog(VerNotas.this, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


					if(YES_OPTION == respuesta){
						modelo.deleteEvaluacion(evaluacion);
						filial.eliminarEvaluacion(anio, grupo, estudiante, evaluacion);
					}
				}
				else showMessageDialog(VerNotas.this, "ERROR: debe clickear en una fila de la tabla.", "ERROR", ERROR_MESSAGE);
			}
		});
		btnAgregarNota.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(filial.getAsignaturasAEvaluar(anio, grupo, estudiante).size() > 0){
					AgregarNota dialogo = new AgregarNota(VerNotas.this, anio, grupo, estudiante);
					dialogo.setVisible(true);
				}
				else
					showMessageDialog(VerNotas.this, "Todas las asignaturas han sido evaluadas.");
			}
		});

		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(fondo);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setBackground(etiquetas);
				cancelButton.setForeground(letra);
				cancelButton.setFont(fuente);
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

		for(Evaluacion e : filial.getEvaluaciones(anio, grupo, estudiante)){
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
