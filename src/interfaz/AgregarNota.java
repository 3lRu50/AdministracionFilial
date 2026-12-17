package interfaz;

import static interfaz.Principal.etiquetas;
import static interfaz.Principal.letra;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;

import logica.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import static interfaz.Principal.*;

public class AgregarNota extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private int anio;
	private int grupo;
	private int estudiante;
	private VerNotas padre;
	private Estudiante e;
	private Filial filial = Filial.getInstancia();
	private PlanEstudio plan = PlanEstudio.getInstancia();
	private JComboBox<String> notaFinal;
	private JComboBox<String> revalorizacion;
	private JComboBox<String> comboAsignatura;
	private JCheckBox Abonado;
	private int notaF = -1;
	private int notaR = -1;
	private JLabel asignatura;
	private JLabel nFinal;
	private JLabel nRe;
	private Font fuente;



	public AgregarNota(VerNotas verNotas, int anio, int grupo, int estudiante) {
		super(verNotas,true);
		padre = verNotas;
		this.anio = anio;
		this.grupo = grupo;
		this.estudiante = estudiante;
		e = filial.getEstudiante(anio, grupo, estudiante);
		setTitle("Agregar Nota");
		setBounds(100, 100, 500, 338);
		setLocationRelativeTo(padre);
		setResizable(false);
		getContentPane().setBackground(UIManager.getColor("textHighlightText"));

		fuente = new Font("Arial", Font.BOLD, 15);

		// Configuración del panel principal
		contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setBackground(fondo);
		contentPanel.setLayout(null);


		// Panel de título
		JPanel panelTitulo = new JPanel();
		panelTitulo.setBounds(0, 0, 500, 50);
		panelTitulo.setBackground(etiquetas);
		panelTitulo.setLayout(new BorderLayout());


		JLabel lblTitulo = new JLabel( "AGREGAR NOTA", SwingConstants.CENTER);
		lblTitulo.setBackground(etiquetas);
		lblTitulo.setForeground(letra);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPanel.add(panelTitulo);

		// Panel de Nota
		JPanel panelDatos = new JPanel();
		panelDatos.setBounds(34, 72, 420, 201);
		panelDatos.setBackground(SystemColor.text);
		panelDatos.setBorder(BorderFactory.createTitledBorder(
				null, "Nota", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Arial", Font.BOLD, 14)));
		panelDatos.setLayout(null);
		contentPanel.add(panelDatos);

		// Campo Asignatura
		asignatura = new JLabel("Asignatura:");
		asignatura.setFont(new Font("Arial", Font.PLAIN, 18));
		asignatura.setBounds(20, 30, 167, 20);
		panelDatos.add(asignatura);

		comboAsignatura = new JComboBox<String>();
		comboAsignatura.setBounds(118, 32, 108, 20);
		panelDatos.add(comboAsignatura);

		cargarAsignaturas();
		comboAsignatura.setSelectedIndex(-1);
		//abonado
		Abonado = new JCheckBox("Estudiante abonado");
		Abonado.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent arg0) {
				if(arg0.getStateChange()== ItemEvent.SELECTED){
					revalorizacion.setSelectedIndex(-1);
					notaR = -1;
					notaFinal.setSelectedIndex(3);
					revalorizacion.setEnabled(false);
					notaFinal.setEnabled(false);
				}else{
					revalorizacion.setSelectedIndex(-1);
					notaR = -1;
					notaFinal.setSelectedIndex(-1);
					notaF = -1;
					revalorizacion.setEnabled(true);
					notaFinal.setEnabled(true);
				}
			}
		});
		Abonado.setBounds(242, 27, 157, 30);
		panelDatos.add(Abonado);

		//nota final
		nFinal = new JLabel("Nota Final:");
		nFinal.setFont(new Font("Arial", Font.PLAIN, 18));
		nFinal.setBounds(20, 78, 88, 20);
		panelDatos.add(nFinal);

		notaFinal = new JComboBox<String>();
		notaFinal.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent arg0) {
				if(arg0.getStateChange() == ItemEvent.SELECTED){
					if (notaFinal.getSelectedItem() != null) {
						notaF = Integer.parseInt(
								(String) notaFinal.getSelectedItem());
					}
					if(notaF == 5){
						revalorizacion.setSelectedIndex(-1);
						notaR = -1;
						revalorizacion.setEnabled(false);
					}else
						revalorizacion.setEnabled(true);
				}else{
					notaF = -1;
				}
			}
		});
		notaFinal.setModel(new DefaultComboBoxModel<String>(new String[] {"2", "3", "4", "5"}));
		notaFinal.setBounds(118, 80, 69, 20);
		notaFinal.setSelectedIndex(-1);
		panelDatos.add(notaFinal);

		//revalorizacion
		nRe = new JLabel("Nota Revalorizaci\u00F3n:");
		nRe.setFont(new Font("Arial", Font.PLAIN, 18));
		nRe.setBounds(20, 109, 194, 20);
		panelDatos.add(nRe);

		revalorizacion = new JComboBox<String>();
		revalorizacion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (revalorizacion.getSelectedItem() != null) {
					notaR = Integer.parseInt(
							(String) revalorizacion.getSelectedItem());
				}else
					notaR = -1;
			}
		});
		revalorizacion.setModel(new DefaultComboBoxModel<String>(new String[] {"2", "3", "4", "5"}));
		revalorizacion.setBounds(192, 111, 69, 20);
		revalorizacion.setSelectedIndex(-1);
		panelDatos.add(revalorizacion);

		//cancelar
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(fuente);
		btnCancelar.setBackground(etiquetas);
		btnCancelar.setForeground(letra);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setToolTipText("cancelar");
		btnCancelar.setBounds(60, 151, 127, 30);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar =new JButton( "Agregar");
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarNota();
				padre.cargarTabla();

			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(219, 151, 118, 30);
		panelDatos.add(btnAgregar);
		getRootPane().setDefaultButton(btnAgregar);


	}


	private void agregarNota() {
		boolean datoIncorrecto = false;
		String asig =(String) comboAsignatura.getSelectedItem();
		boolean abon = Abonado.isSelected();

		if (asig == null || asig.trim().isEmpty()){
			asignatura.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			asignatura.setForeground(Color.BLACK);

		if (notaF == -1){
			nFinal.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			nFinal.setForeground(Color.BLACK);

		if (datoIncorrecto)
			JOptionPane.showMessageDialog(AgregarNota.this, "No pueden estar vacíos los campos marcados en rojo.","Error", JOptionPane.ERROR_MESSAGE);



		if(!datoIncorrecto) {

			try {

				if(notaR != -1 && notaF != -1){
					filial.agregarEvaluacion2daConvo(anio, grupo, estudiante, notaF, notaR, asig);
				}else if(abon){
					filial.agregarEvaluacionAbonada(anio, grupo, estudiante, asig);
				}else
					filial.agregarEvaluacion1raConvo(anio, grupo, estudiante, notaF, asig);

				JOptionPane.showMessageDialog(this, "Evaluación agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
				cargarAsignaturas();
				limpiarCampos();	

			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(this, "Error al crear la evaluación: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}


	private void limpiarCampos() {
		comboAsignatura.setSelectedIndex(-1);
		notaFinal.setSelectedIndex(-1);
		revalorizacion.setSelectedIndex(-1);
		Abonado.setSelected(false);
		notaR = -1;
		notaF = -1;

	}





	private void cargarAsignaturas(){

		comboAsignatura.removeAllItems();
		ArrayList<String> asignaturas = new ArrayList<String>();

		ArrayList<String> delAnio = plan.getAsignaturasAnio(anio,1);
		delAnio.addAll(plan.getAsignaturasAnio(anio,2));

		asignaturas.addAll(delAnio);

		e = filial.getEstudiante(anio, grupo, estudiante);

		e.getAsignaturasAEvaluar(asignaturas);


		if(asignaturas.size()> 0){
			for (String a : asignaturas) {
				comboAsignatura.addItem(a);
			}
		}else{
				JOptionPane.showMessageDialog(this,"No hay asignaturas a evaluar.","Advertencia",JOptionPane.WARNING_MESSAGE);
				dispose();
			} 

		}

	}