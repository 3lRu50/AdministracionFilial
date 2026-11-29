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

import enums.AreaLaboral;
import enums.CategoriaDocente;
import enums.CategoriaCientifica;
import logica.Filial;

public class AgregarProfesor extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private JTextField textId;
	private JTextField textNombre;
	private JLabel eDireccion;
	private JTextField textSalario;
	private JTextField textOrganismo;
	private JTextField textCentro;
	private JComboBox<CategoriaCientifica> comboCientifica;
	private JComboBox<CategoriaDocente> comboDocente;
	private JTextField textDireccion;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			AgregarProfesor dialog = new AgregarProfesor();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public AgregarProfesor() {

		setTitle("Agregar Profesor");
		setBounds(100, 100, 500, 535);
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


		JLabel lblTitulo = new JLabel("AGREGAR PROFESOR", SwingConstants.CENTER);
		lblTitulo.setBackground(SystemColor.text);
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
		eDireccion = new JLabel("Dirección:");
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
		eSalario.setBounds(20, 171, 133, 20);
		panelDatos.add(eSalario);

		textSalario = new JTextField();
		textSalario .setBounds(20, 190, 122, 25);
		textSalario .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textSalario);


		//categ cientifica
		JLabel eCientifica = new JLabel("Categoría Científica:");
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
		JLabel eDocente = new JLabel("Categoría Docente:");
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
		JLabel eOrganismo = new JLabel("Organismo:");
		eOrganismo.setFont(new Font("Arial", Font.PLAIN, 18));
		eOrganismo.setBounds(21, 275, 132, 20);
		panelDatos.add(eOrganismo);

		textOrganismo = new JTextField();
		textOrganismo .setBounds(20, 293, 167, 25);
		textOrganismo .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textOrganismo);

		//centro laboral
		JLabel eCentro = new JLabel("Centro Laboral:");
		eCentro.setFont(new Font("Arial", Font.PLAIN, 18));
		eCentro.setBounds(213, 275, 132, 20);
		panelDatos.add(eCentro);

		textCentro = new JTextField();
		textCentro .setBounds(213, 293, 167, 25);
		textCentro .setFont(new Font("Arial", Font.PLAIN, 12));
		panelDatos.add(textCentro);

		
		 //cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnCancelar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		dispose();
        	}
        });
        btnCancelar.setToolTipText("cancelar");
        btnCancelar.setBounds(72, 358, 115, 37);
        panelDatos.add(btnCancelar);
        
        //agregar
        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnAgregar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		agregarProfesor();
        	}
        });
        btnAgregar.setToolTipText("agregar");
        btnAgregar.setBounds(215, 358, 115, 37);
        panelDatos.add(btnAgregar);

	}
	
	 private void agregarProfesor() {
	        boolean validacionExitosa = true;
	        String idTexto = textId.getText().trim();
	        String nombreTexto = textNombre.getText().trim();
	        String direccion = textDireccion.getText().trim();
	        double salario = 0;
			CategoriaCientifica categoriaCientifica = (CategoriaCientifica) comboCientifica.getSelectedItem();
			CategoriaDocente categoriaDocente = (CategoriaDocente) comboDocente.getSelectedItem();
	        String organismo = textOrganismo.getText().trim();
	        String centro = textCentro.getText().trim();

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
	        if(validacionExitosa && categoriaCientifica == null){
				JOptionPane.showMessageDialog(this,
						"El campo 'Categoría Científica' no puede estar vacío",
						"Error", JOptionPane.ERROR_MESSAGE);
				comboCientifica.requestFocusInWindow();
				validacionExitosa = false;
			}
	        if(validacionExitosa && categoriaDocente == null){
				JOptionPane.showMessageDialog(this,
						"El campo 'Categoría Docente' no puede estar vacío",
						"Error", JOptionPane.ERROR_MESSAGE);
				comboDocente.requestFocusInWindow();
				validacionExitosa = false;
			}
	        
	        if (validacionExitosa && centro.isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                "El campo 'Centro' no puede estar vacío",
	                "Error", JOptionPane.ERROR_MESSAGE);
	            textCentro.requestFocusInWindow();
	            validacionExitosa = false;
	        }
	        
	        if (validacionExitosa && organismo.isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                "El campo 'Organismo' no puede estar vacío",
	                "Error", JOptionPane.ERROR_MESSAGE);
	            textOrganismo.requestFocusInWindow();
	            validacionExitosa = false;
	        }

	        if (validacionExitosa) {

	            try {
	              filial.addProfesor(idTexto, nombreTexto, direccion, salario, categoriaCientifica, categoriaDocente, centro, organismo);
	              limpiarCampos();

	            } catch (IllegalArgumentException ex) {
	                JOptionPane.showMessageDialog(this, "Error al crear el estudiante: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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


	


