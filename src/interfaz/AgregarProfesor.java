package interfaz;

import static interfaz.Principal.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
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
import enums.CargoConsejoDirectivo;
import enums.CategoriaCientifica;
import enums.CategoriaDocente;
import logica.Profesor;

public class AgregarProfesor extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private Profesor profesorModificar;
	private JTextField textId;
	private JTextField textNombre;
	private JLabel eDireccion;
	private JTextField textSalario;
	private JTextField textOrganismo;
	private JTextField textCentro;
	private JComboBox<CategoriaCientifica> comboCientifica;
	private JComboBox<CategoriaDocente> comboDocente;
	private JTextField textDireccion;
	private JLabel lblNumeroDeCi;
	private JLabel eNombre;
	private JLabel eSalario;
	private JLabel eCientifica;
	private JLabel eDocente;
	private JLabel eOrganismo;
	private JLabel eCentro;
	private JComboBox<CargoConsejoDirectivo> comboConsejo;
	private JLabel eConsejo;


	/**
	 * @wbp.parser.constructor
	 */
	public AgregarProfesor(Principal principal, final CargarTabla panel) {
		this(principal, panel, null);
	}
	public AgregarProfesor(Principal principal, final CargarTabla panel, Profesor profesor) {
		super(principal,true);
		profesorModificar = profesor;
		setTitle(profesorModificar == null ? "Agregar Profesor" : "Modificar Profesor");
		setBounds(100, 100, 500, 535);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setBackground(UIManager.getColor("textHighlightText"));
		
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


		JLabel lblTitulo = new JLabel(profesorModificar == null ? "AGREGAR PROFESOR" : "MODIFICAR PROFESOR", SwingConstants.CENTER);
		lblTitulo.setBackground(etiquetas);
		lblTitulo.setForeground(letra);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPanel.add(panelTitulo);

		// Panel de Estudiante
		JPanel panelDatos = new JPanel();
		panelDatos.setBounds(34, 72, 420, 406);
		panelDatos.setBackground(SystemColor.text);
		panelDatos.setBorder(BorderFactory.createTitledBorder(
				null, "Profesor", TitledBorder.LEFT, TitledBorder.TOP,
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
		panelDatos.add(textDireccion);

		//salarioBase
		eSalario = new JLabel("Salario Base:");
		eSalario.setFont(new Font("Arial", Font.PLAIN, 18));
		eSalario.setBounds(20, 171, 133, 20);
		panelDatos.add(eSalario);

		textSalario = new JTextField();
		textSalario .setBounds(20, 190, 122, 25);
		textSalario .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textSalario);


		//categ cientifica
		eCientifica = new JLabel("Categoría Científica:");
		eCientifica .setFont(new Font("Arial", Font.PLAIN, 18));
		eCientifica .setBounds(20, 225, 178, 20);
		panelDatos.add(eCientifica );

		comboCientifica = new JComboBox<CategoriaCientifica>();
		comboCientifica .setBounds(20, 244, 140, 20);
		comboCientifica .setModel(
				new DefaultComboBoxModel<CategoriaCientifica>(CategoriaCientifica.values())
				);

		comboCientifica.setSelectedIndex(-1);
		panelDatos.add(comboCientifica);

		//categ docente
		eDocente = new JLabel("Categoría Docente:");
		eDocente.setFont(new Font("Arial", Font.PLAIN, 18));
		eDocente.setBounds(212, 225, 168, 20);
		panelDatos.add(eDocente);

		comboDocente = new JComboBox<CategoriaDocente>();
		comboDocente.setBounds(205, 244, 175, 20);
		comboDocente.setModel(
				new DefaultComboBoxModel<CategoriaDocente>(CategoriaDocente.values())
				);

		comboDocente.setSelectedIndex(-1);
		panelDatos.add(comboDocente);

		//organismo
		eOrganismo = new JLabel("Organismo:");
		eOrganismo.setFont(new Font("Arial", Font.PLAIN, 18));
		eOrganismo.setBounds(21, 275, 132, 20);
		panelDatos.add(eOrganismo);

		textOrganismo = new JTextField();
		textOrganismo .setBounds(20, 293, 167, 25);
		textOrganismo .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textOrganismo);

		//centro laboral
		eCentro = new JLabel("Centro Laboral:");
		eCentro.setFont(new Font("Arial", Font.PLAIN, 18));
		eCentro.setBounds(213, 275, 132, 20);
		panelDatos.add(eCentro);

		textCentro = new JTextField();
		textCentro .setBounds(213, 293, 167, 25);
		textCentro .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textCentro);
		
		//cargo consejo 
		eConsejo = new JLabel("Cargo Consejo:");
		eConsejo.setFont(new Font("Arial", Font.PLAIN, 18));
		eConsejo.setBounds(184, 171, 133, 20);
		panelDatos.add(eConsejo);

		comboConsejo = new JComboBox<CargoConsejoDirectivo>();
		comboConsejo.setBounds(184, 193, 196, 20);
		comboConsejo.setModel(
				new DefaultComboBoxModel<CargoConsejoDirectivo>(CargoConsejoDirectivo.values())
				);
		comboConsejo.setSelectedIndex(5);
		panelDatos.add(comboConsejo);


		//cancelar
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnCancelar.setBackground(etiquetas);
		btnCancelar.setForeground(letra);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setToolTipText("cancelar");
		btnCancelar.setBounds(72, 358, 115, 37);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar = new JButton(profesorModificar == null ? "Agregar" : "Modificar");
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		btnAgregar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarProfesor();
				panel.cargarTabla();
			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(215, 358, 115, 37);
		panelDatos.add(btnAgregar);
		getRootPane().setDefaultButton(btnAgregar);
		
		if (profesorModificar != null) {
			textId.setText(profesorModificar.getCarnetId());
			textNombre.setText(profesorModificar.getNombre());
			textDireccion.setText(profesorModificar.getDireccion());
			textSalario.setText(String.valueOf(profesorModificar.getSalarioBase()));
			comboCientifica.setSelectedItem(profesorModificar.getCatCientifica());
			comboDocente.setSelectedItem(profesorModificar.getCatDocente());
			comboConsejo.setSelectedItem(profesorModificar.getCargo());
			textCentro.setText(profesorModificar.getCentroLaboral());
			textOrganismo.setText(profesorModificar.getOrganismo());
		}

	}

	private void agregarProfesor() {
		boolean datoIncorrecto = false;
		String idTexto = textId.getText().trim();
		String nombreTexto = textNombre.getText().trim();
		String direccion = textDireccion.getText().trim();
		String salarioTxt = textSalario.getText().trim();
		double salario = 0;
		CategoriaCientifica categoriaCientifica = (CategoriaCientifica) comboCientifica.getSelectedItem();
		CategoriaDocente categoriaDocente = (CategoriaDocente) comboDocente.getSelectedItem();
		CargoConsejoDirectivo cargo = (CargoConsejoDirectivo) comboConsejo.getSelectedItem();
		String organismo = textOrganismo.getText().trim();
		String centro = textCentro.getText().trim();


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

		if (salarioTxt.isEmpty()) {
			eSalario.setForeground(Color.RED);
			datoIncorrecto = true;
		} else 
			eSalario.setForeground(Color.BLACK);


		if (categoriaCientifica == null ){
			eCientifica.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eCientifica.setForeground(Color.BLACK);


		if (categoriaDocente == null){
			eDocente.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eDocente.setForeground(Color.BLACK);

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
			JOptionPane.showMessageDialog(AgregarProfesor.this, "No pueden estar vacíos los campos marcados en rojo.","Error", JOptionPane.ERROR_MESSAGE);

		if(!datoIncorrecto){
			try {
				salario = Double.parseDouble(salarioTxt);
				if (salario <= 0) {
					throw new NumberFormatException();
				}
				eSalario.setForeground(Color.BLACK); 
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this,
						"El salario debe ser un número mayor a 0",
						"Error", JOptionPane.ERROR_MESSAGE);
				textSalario.requestFocusInWindow();
				eSalario.setForeground(Color.RED);
				datoIncorrecto = true;
			}
		}

		if (!datoIncorrecto) {

			try {
				if (profesorModificar == null) {
				filial.addProfesor(idTexto, nombreTexto, direccion, salario, categoriaCientifica, categoriaDocente, centro, organismo,cargo);
				JOptionPane.showMessageDialog(this, "Profesor agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
				limpiarCampos();
				} else {
					filial.modificarProfesor(profesorModificar, idTexto, nombreTexto, direccion, salario, categoriaCientifica, categoriaDocente, centro, organismo, cargo);
					JOptionPane.showMessageDialog(this, "Profesor modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}

			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(this, "Error al crear el profesor: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}


	private void limpiarCampos() {
		textId.setText("");
		textNombre.setText("");
		textDireccion.setText("");
		textSalario.setText("");
		comboCientifica.setSelectedIndex(-1);
		comboDocente.setSelectedIndex(-1);
		textCentro.setText("");
		textOrganismo.setText("");


	}
}





