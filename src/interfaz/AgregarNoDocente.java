package interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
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

public class AgregarNoDocente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private JTextField textNombre;
	private JTextField textDireccion;
	private JTextField textId;
	private JComboBox<AreaLaboral> comboBoxArea;
	private JTextField textSalario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			AgregarNoDocente dialog = new AgregarNoDocente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public AgregarNoDocente() {

		setTitle("Agregar No Docente");
		setBounds(100, 100, 500, 500);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setBackground(UIManager.getColor("textHighlightText"));


		// Configuración del panel principal
		contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setBackground(SystemColor.menu);
		contentPanel.setLayout(null);


		// Panel de título
		JPanel panelTitulo = new JPanel();
		panelTitulo.setBounds(0, 0, 500, 50);
		panelTitulo.setBackground(SystemColor.textHighlight);
		panelTitulo.setLayout(new BorderLayout());


		JLabel lblTitulo = new JLabel("AGREGAR NO DOCENTE", SwingConstants.CENTER);
		lblTitulo.setBackground(SystemColor.text);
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
		JLabel lblNumeroDeCi = new JLabel("Carnet de identidad:");
		lblNumeroDeCi.setFont(new Font("Arial", Font.PLAIN, 18));
		lblNumeroDeCi.setBounds(20, 30, 167, 20);
		panelDatos.add(lblNumeroDeCi);

		textId = new JTextField();
		textId.setBounds(197, 29, 199, 25);
		textId.setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textId);

		//nombre
		JLabel eNombre = new JLabel("Nombre:");
		eNombre.setFont(new Font("Arial", Font.PLAIN, 18));
		eNombre.setBounds(20, 82, 73, 20);
		panelDatos.add(eNombre);

		textNombre = new JTextField();
		textNombre.setBounds(103, 81, 293, 25);
		textNombre.setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textNombre);

		//direccion
		JLabel eDireccion = new JLabel("Dirección:");
		eDireccion.setFont(new Font("Arial", Font.PLAIN, 18));
		eDireccion.setBounds(20, 128, 102, 20);
		panelDatos.add(eDireccion);

		textDireccion = new JTextField();
		textDireccion .setBounds(103, 127, 293, 25);
		textDireccion .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textDireccion);

		//salarioBase
		JLabel eSalario = new JLabel("Salario Base:");
		eSalario.setFont(new Font("Arial", Font.PLAIN, 18));
		eSalario.setBounds(20, 173, 133, 20);
		panelDatos.add(eSalario);

		textSalario = new JTextField();
		textSalario .setBounds(20, 204, 122, 25);
		textSalario .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textSalario);

		//area laboral
		JLabel eAreaLaboral = new JLabel("\u00C1rea Laboral:");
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
		btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setToolTipText("cancelar");
		btnCancelar.setBounds(74, 260, 115, 37);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar =new JButton("Agregar");
		btnAgregar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarNoDocente();
			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(221, 260, 115, 37);
		panelDatos.add(btnAgregar);


	}

	private void agregarNoDocente() {
		boolean validacionExitosa = true;
		String idTexto = textId.getText().trim();
		String nombreTexto = textNombre.getText().trim();
		String direccion = textDireccion.getText().trim();
		double salario = 0;
		AreaLaboral areaLaboral = (AreaLaboral) comboBoxArea.getSelectedItem();

		if (idTexto.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"El campo 'Carnet de identidad' no puede estar vacío",
					"Error", JOptionPane.ERROR_MESSAGE);
			textId.requestFocusInWindow();
			validacionExitosa = false;
		}

		if (validacionExitosa && !idTexto.matches("\\d{11}")) {
			JOptionPane.showMessageDialog(this, "El ID debe contener exactamente 11 dígitos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
			textId.requestFocusInWindow();
			validacionExitosa = false;
		}

		if (validacionExitosa && nombreTexto.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"El campo 'Nombre' no puede estar vacío",
					"Error", JOptionPane.ERROR_MESSAGE);
			textNombre.requestFocusInWindow();
			validacionExitosa = false;
		}

		if (validacionExitosa && direccion.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"El campo 'Dirección' no puede estar vacío",
					"Error", JOptionPane.ERROR_MESSAGE);
			textDireccion.requestFocusInWindow();
			validacionExitosa = false;
		}


		if(validacionExitosa){
			try {
				salario =  Double.parseDouble(textSalario.getText().trim());
				if (salario <= 0) {
					throw new NumberFormatException();
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this,
						"El salario base deben ser un número mayor a 0",
						"Error", JOptionPane.ERROR_MESSAGE);
				textSalario.requestFocusInWindow();
				validacionExitosa = false;
			}
		}

		if(validacionExitosa && areaLaboral == null){
			JOptionPane.showMessageDialog(this,
					"El campo 'Área Laboral' no puede estar vacío",
					"Error", JOptionPane.ERROR_MESSAGE);
			comboBoxArea.requestFocusInWindow();
			validacionExitosa = false;
		}
		if (validacionExitosa) {

			try {
				filial.addNoDocente(idTexto, nombreTexto, direccion, salario, areaLaboral);
				limpiarCampos();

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


