package interfaz;

import static interfaz.Principal.etiquetas;
import static interfaz.Principal.letra;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logica.Filial;
import logica.Estudiante;
import logica.PlanEstudio;
import static interfaz.Principal.*;
import static javax.swing.JOptionPane.NO_OPTION;
import static javax.swing.JOptionPane.WARNING_MESSAGE;
import static javax.swing.JOptionPane.YES_NO_OPTION;
import static javax.swing.JOptionPane.YES_OPTION;
import static javax.swing.JOptionPane.showConfirmDialog;

public class AgregarEstudiante extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private Estudiante estudianteModificar;
	private int anio;
	private int grupo;
	private JTextField textId;
	private JTextField textNombre;
	private JTextField textDireccion;
	private JTextField textOrganismo;
	private JTextField textCentro;
	private JComboBox<String> comboArrastre1;
	private JComboBox<String> comboArrastre2;
	private JLabel lblNumeroDeCi;
	private JLabel eNombre;
	private JLabel eDireccion;
	private JLabel eCentro;
	private JLabel eOrganismo;
	private JLabel eArrastres;
	private Font fuente;


	/**
	 * @wbp.parser.constructor
	 */
	public AgregarEstudiante(Principal principal, final CargarTabla panel,int a, int grp) {

		this(principal, panel, a, grp, null);
	}

	public AgregarEstudiante(Principal principal, final CargarTabla panel, int a, int grp, Estudiante estudiante) {

		super(principal, true);
		anio = a;
		grupo = grp;
		estudianteModificar = estudiante;
		setTitle(estudianteModificar == null ? "Agregar Estudiante" : "Modificar Estudiante");
		setBounds(100, 100, 500, 500);
		setLocationRelativeTo(principal);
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


		JLabel lblTitulo = new JLabel( estudianteModificar == null ? "AGREGAR ESTUDIANTE" : "MODIFICAR ESTUDIANTE", SwingConstants.CENTER);
		lblTitulo.setBackground(etiquetas);
		lblTitulo.setForeground(letra);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPanel.add(panelTitulo);

		// Panel de Estudiante
		JPanel panelDatos = new JPanel();
		panelDatos.setBounds(34, 72, 420, 375);
		panelDatos.setBackground(SystemColor.text);
		panelDatos.setBorder(BorderFactory.createTitledBorder(
				null, "Estudiante", TitledBorder.LEFT, TitledBorder.TOP,
				new Font("Arial", Font.BOLD, 14)));
		panelDatos.setLayout(null);
		contentPanel.add(panelDatos);

		// Campo CI
		lblNumeroDeCi = new JLabel("Carnet de identidad:");
		lblNumeroDeCi.setFont(new Font("Arial", Font.PLAIN, 18));
		lblNumeroDeCi.setBounds(20, 30, 167, 20);
		panelDatos.add(lblNumeroDeCi);

		textId = new JTextField();
		textId.setBounds(197, 29, 199, 25);
		textId.setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textId);

		//nombre
		eNombre = new JLabel("Nombre:");
		eNombre.setFont(new Font("Arial", Font.PLAIN, 18));
		eNombre.setBounds(20, 82, 73, 20);
		panelDatos.add(eNombre);

		textNombre = new JTextField();
		textNombre.setBounds(103, 81, 293, 25);
		textNombre.setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textNombre);

		//direccion
		eDireccion = new JLabel("Dirección:");
		eDireccion.setFont(new Font("Arial", Font.PLAIN, 18));
		eDireccion.setBounds(20, 128, 102, 20);
		panelDatos.add(eDireccion);

		textDireccion = new JTextField();
		textDireccion .setBounds(103, 127, 293, 25);
		textDireccion .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textDireccion );

		//centro laboral
		eCentro = new JLabel("Centro Laboral:");
		eCentro.setFont(new Font("Arial", Font.PLAIN, 18));
		eCentro.setBounds(20, 173, 132, 20);
		panelDatos.add(eCentro);

		textCentro = new JTextField();
		textCentro .setBounds(20, 204, 167, 25);
		textCentro .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textCentro);

		//organismo
		eOrganismo = new JLabel("Organismo:");
		eOrganismo.setFont(new Font("Arial", Font.PLAIN, 18));
		eOrganismo.setBounds(213, 173, 132, 20);
		panelDatos.add(eOrganismo);

		textOrganismo = new JTextField();
		textOrganismo .setBounds(213, 206, 167, 25);
		textOrganismo .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textOrganismo);


		//Arrastres
		eArrastres = new JLabel("Arrastres:");
		eArrastres.setFont(new Font("Arial", Font.PLAIN, 18));
		eArrastres.setBounds(20, 252, 132, 20);
		panelDatos.add(eArrastres);

		comboArrastre1 = new JComboBox<>();
		comboArrastre1.setToolTipText("Semestre 1");
		comboArrastre1.setBounds(20, 279, 158, 25);
		panelDatos.add(comboArrastre1);

		comboArrastre2 = new JComboBox<>();
		comboArrastre2.setToolTipText("Semestre 2");
		comboArrastre2.setBounds(213, 279, 158, 25);
		panelDatos.add(comboArrastre2);



		llenarComboArrastre();
		comboArrastre1.setSelectedIndex(0);
		comboArrastre2.setSelectedIndex(0);
		//cancelar
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setToolTipText("cancelar");
		btnCancelar.setBounds(72, 315, 115, 37);
		btnCancelar.setFont(fuente);
		btnCancelar.setBackground(etiquetas);
		btnCancelar.setForeground(letra);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar = new JButton(  estudianteModificar == null ? "Agregar" : "Modificar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarEstudiante();
				panel.cargarTabla();
			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(213, 315, 115, 37);
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		panelDatos.add(btnAgregar);
		getRootPane().setDefaultButton(btnAgregar);


		if (estudianteModificar != null) {
			textId.setText(estudianteModificar.getCarnetId());
			textNombre.setText(estudianteModificar.getNombre());
			textDireccion.setText(estudianteModificar.getDireccion());
			textCentro.setText(estudianteModificar.getCentroLaboral());
			textOrganismo.setText(estudianteModificar.getOrganismo());

			String arrastre1 = estudianteModificar.getArrastre1();
			if(arrastre1 != null){
				if(arrastre1.trim().isEmpty())
					arrastre1 = "Ninguno";
				
				comboArrastre1.setSelectedItem(arrastre1);
			}
			
			String arrastre2 = estudianteModificar.getArrastre2();
			if(arrastre2 != null){
				if(arrastre2.trim().isEmpty())
					arrastre2 = "Ninguno";
				
				comboArrastre2.setSelectedItem(arrastre2);
			}
		}


	}


	private void agregarEstudiante() {
		boolean datoIncorrecto = false;
		String idTexto = textId.getText().trim();
		String nombreTexto = textNombre.getText().trim();
		String direccion = textDireccion.getText().trim();
		String centro = textCentro.getText().trim();
		String organismo = textOrganismo.getText().trim();
		String arrastre1 =(String) comboArrastre1.getSelectedItem();
		String arrastre2 = (String) comboArrastre2.getSelectedItem();
		if(arrastre1 == null || arrastre1.equals("Ninguno"))
			arrastre1 = "";
		if(arrastre2 == null  || arrastre2.equals("Ninguno"))
			arrastre2 = "";

		if (idTexto == null || idTexto.isEmpty()){
			lblNumeroDeCi.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			lblNumeroDeCi.setForeground(Color.BLACK);

		if (nombreTexto == null || nombreTexto.isEmpty()){
			eNombre.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eNombre.setForeground(Color.BLACK);


		if (direccion == null || direccion.isEmpty()){
			eDireccion.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eDireccion.setForeground(Color.BLACK);


		if (centro == null || centro.isEmpty()){
			eCentro.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eCentro.setForeground(Color.BLACK);


		if (organismo == null || organismo.isEmpty()){
			eOrganismo.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eOrganismo.setForeground(Color.BLACK);


		if (datoIncorrecto)
			JOptionPane.showMessageDialog(AgregarEstudiante.this, "No pueden estar vacíos los campos marcados en rojo.","Error", JOptionPane.ERROR_MESSAGE);




		if (!datoIncorrecto) {

			try {
				if (estudianteModificar == null) {
					filial.addEstudiante(anio,grupo, idTexto, nombreTexto, direccion, centro, organismo, arrastre1, arrastre2);
					JOptionPane.showMessageDialog(this, "Estudiante agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					limpiarCampos();
				}else{
					if( (estudianteModificar.getArrastre1() != "" && estudianteModificar.getArrastre1() != arrastre1) || (estudianteModificar.getArrastre2() != "" && estudianteModificar.getArrastre2() != arrastre2)){
						String mensaje =    "Si un arrastre es modificado, se eliminarán sus evaluaciones " +"\n¿Desea modificar la asignatura?";
						int respuesta = NO_OPTION;

						respuesta = showConfirmDialog(AgregarEstudiante.this, mensaje, "Advertencia",YES_NO_OPTION, WARNING_MESSAGE);


						if(YES_OPTION == respuesta){
							filial.modificarEstudiante(estudianteModificar,anio ,grupo, idTexto, nombreTexto, direccion, centro, organismo, arrastre1, arrastre2);
							JOptionPane.showMessageDialog(this,"Estudiante modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
							dispose();
						}
					}else{
						filial.modificarEstudiante(estudianteModificar,anio ,grupo, idTexto, nombreTexto, direccion, centro, organismo, arrastre1, arrastre2);
						JOptionPane.showMessageDialog(this,"Estudiante modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
						dispose();
					}
				}

			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(this, "Error al crear el estudiante: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}


	private void limpiarCampos() {
		textId.setText("");
		textNombre.setText("");
		textDireccion.setText("");
		textCentro.setText("");
		textOrganismo.setText("");
		comboArrastre1.setSelectedIndex(0);
		comboArrastre2.setSelectedIndex(0);

	}

	private void llenarComboArrastre(){

		if(anio != 1){
			PlanEstudio plan = PlanEstudio.getInstancia();

			int anioAnterior = anio - 1;
			ArrayList<String> arr1s = new ArrayList<>();
			arr1s.add("Ninguno");
			arr1s.addAll(plan.getAsignaturasAnio(anioAnterior, 1));
			
			ArrayList<String> arr2s = new ArrayList<>();
			arr2s.add("Ninguno");
			arr2s.addAll(plan.getAsignaturasAnio(anioAnterior, 2));
			
			if(arr1s != null){
				for (String a : arr1s) {
					comboArrastre1.addItem(a);
				}
			}
			if(arr2s != null){
				for (String a : arr2s) {
					comboArrastre2.addItem(a);
				}
			}
			
			comboArrastre1.setSelectedIndex(0);
			comboArrastre2.setSelectedIndex(0);
		}
	}
}


