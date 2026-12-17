package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.JComboBox;

import enums.AreaLaboral;
import logica.Filial;
import logica.NoDocente;
import static interfaz.Principal.*;
public class AgregarNoDocente extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private NoDocente noDocenteModificar;
	private JTextField textNombre;
	private JTextField textDireccion;
	private JTextField textId;
	private JComboBox<AreaLaboral> comboBoxArea;
	private JTextField textSalario;
	private JLabel lblNumeroDeCi;
	private JLabel eNombre;
	private JLabel eDireccion;
	private JLabel eSalario;
	private JLabel eAreaLaboral;
	private Font fuente;

	/**
	 * @wbp.parser.constructor
	 */
	public AgregarNoDocente(Principal principal, final CargarTabla panel) {
		this(principal, panel, null);
	}

	public AgregarNoDocente(Principal principal, final CargarTabla panel, NoDocente noDocente) {
		super(principal,true);
		noDocenteModificar = noDocente;
		setTitle(noDocenteModificar == null ? "Agregar No Docente" : "Modificar No Docente");
		setBounds(100, 100, 500, 500);
		setLocationRelativeTo(null);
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


		JLabel lblTitulo = new JLabel( noDocenteModificar == null ? "AGREGAR NO DOCENTE" : "MODIFICAR NO DOCENTE", SwingConstants.CENTER);
		lblTitulo.setBackground(etiquetas);
		lblTitulo.setForeground(letra);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPanel.add(panelTitulo);

		// Panel de Estudiante
		JPanel panelDatos = new JPanel();
		panelDatos.setBounds(34, 72, 420, 335);
		panelDatos.setBackground(SystemColor.text);
		panelDatos.setBorder(BorderFactory.createTitledBorder(
				null, "Trabajador no docente", TitledBorder.LEFT, TitledBorder.TOP,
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
		eSalario.setBounds(20, 173, 133, 20);
		panelDatos.add(eSalario);

		textSalario = new JTextField();
		textSalario .setBounds(20, 204, 122, 25);
		textSalario .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textSalario);

		//area laboral
		eAreaLaboral = new JLabel("\u00C1rea Laboral:");
		eAreaLaboral.setFont(new Font("Arial", Font.PLAIN, 18));
		eAreaLaboral.setBounds(163, 173, 133, 20);
		panelDatos.add(eAreaLaboral);

		comboBoxArea = new JComboBox<AreaLaboral>();
		comboBoxArea.setBounds(173, 207, 140, 20);
		comboBoxArea.setModel(
				new DefaultComboBoxModel<AreaLaboral>(AreaLaboral.values())
				);

		comboBoxArea.setSelectedIndex(-1);
		panelDatos.add(comboBoxArea);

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
		btnCancelar.setBounds(74, 260, 115, 37);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar =new JButton(noDocenteModificar == null ? "Agregar" : "Modificar");
		btnAgregar.setFont(fuente);
		btnAgregar.setBackground(etiquetas);
		btnAgregar.setForeground(letra);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarNoDocente();
				panel.cargarTabla();
			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(221, 260, 115, 37);
		panelDatos.add(btnAgregar);
		getRootPane().setDefaultButton(btnAgregar);

		if (noDocenteModificar != null) {

			textId.setText(noDocenteModificar.getCarnetId());
			textNombre.setText(noDocenteModificar.getNombre());
			textDireccion.setText(noDocenteModificar.getDireccion());

			textSalario.setText(
					String.valueOf(noDocenteModificar.getSalarioBase())
					);

			comboBoxArea.setSelectedItem(noDocenteModificar.getAreaLaboral());


		}

	}

	private void agregarNoDocente() {
		boolean datoIncorrecto = false;
		String idTexto = textId.getText().trim();
		String nombreTexto = textNombre.getText().trim();
		String direccion = textDireccion.getText().trim();
		String salarioTxt = textSalario.getText().trim();
		double salario = 0;
		AreaLaboral areaLaboral = (AreaLaboral) comboBoxArea.getSelectedItem();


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

		if (areaLaboral == null ){
			eAreaLaboral.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eAreaLaboral.setForeground(Color.BLACK);


		if (datoIncorrecto)
			JOptionPane.showMessageDialog(AgregarNoDocente.this, "No pueden estar vacíos los campos marcados en rojo.","Error", JOptionPane.ERROR_MESSAGE);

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
				if (noDocenteModificar == null) {
					filial.addNoDocente(idTexto, nombreTexto, direccion, salario, areaLaboral);
					JOptionPane.showMessageDialog(this, "Trabajador agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					limpiarCampos();
				} else {
					filial.modificarNoDocente(noDocenteModificar, idTexto, nombreTexto, direccion, salario, areaLaboral);
					JOptionPane.showMessageDialog(this, "Trabajador modificado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}

			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(this, "Error al crear el trabajador: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}


	private void limpiarCampos() {
		textId.setText("");
		textNombre.setText("");
		textDireccion.setText("");
		textSalario.setText("");
		comboBoxArea.setSelectedIndex(-1);

	}
}


