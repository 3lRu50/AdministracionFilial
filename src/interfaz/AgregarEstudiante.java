package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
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

import logica.Filial;


public class AgregarEstudiante extends JDialog {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private Filial filial = Filial.getInstancia();
	private int anio;
	private JTextField textId;
	private JTextField textNombre;
	private JTextField textDireccion;
	private JTextField textOrganismo;
	private JTextField textCentro;
	private JTextField textSemestre1;
	private JTextField textSemestre2;
	
	public AgregarEstudiante(Principal padre, int a) {
		super(padre, true);
		anio = a;
		setTitle("Agregar Estudiante");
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
       

        JLabel lblTitulo = new JLabel("AGREGAR ESTUDIANTE", SwingConstants.CENTER);
        lblTitulo.setBackground(SystemColor.text);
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
        panelDatos.add(textDireccion );
        
        //centro laboral
        JLabel eCentro = new JLabel("Centro Laboral:");
        eCentro.setFont(new Font("Arial", Font.PLAIN, 18));
        eCentro.setBounds(20, 173, 132, 20);
        panelDatos.add(eCentro);
        
        textCentro = new JTextField();
        textCentro .setBounds(20, 204, 167, 25);
        textCentro .setFont(new Font("Arial", Font.PLAIN, 12));
        panelDatos.add(textCentro);
        
        //organismo
        JLabel eOrganismo = new JLabel("Organismo:");
        eOrganismo.setFont(new Font("Arial", Font.PLAIN, 18));
        eOrganismo.setBounds(213, 173, 132, 20);
        panelDatos.add(eOrganismo);
        
        textOrganismo = new JTextField();
        textOrganismo .setBounds(213, 206, 167, 25);
        textOrganismo .setFont(new Font("Arial", Font.PLAIN, 12));
        panelDatos.add(textOrganismo);
        
       
        //Arrastres
        JLabel eArrastres = new JLabel("Arrastres:");
        eArrastres.setFont(new Font("Arial", Font.PLAIN, 18));
        eArrastres.setBounds(20, 252, 132, 20);
        panelDatos.add(eArrastres);
        
        textSemestre1 = new JTextField();
        textSemestre1.setToolTipText("asignatura arrastre");
        textSemestre1.setFont(new Font("Arial", Font.PLAIN, 12));
        textSemestre1.setBounds(20, 279, 167, 25);
        panelDatos.add(textSemestre1);
        
        textSemestre2 = new JTextField();
        textSemestre2.setToolTipText("asignatura arrastre");
        textSemestre2.setFont(new Font("Arial", Font.PLAIN, 12));
        textSemestre2.setBounds(213, 279, 167, 25);
        panelDatos.add(textSemestre2);
        
        //cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnCancelar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		dispose();
        	}
        });
        btnCancelar.setToolTipText("cancelar");
        btnCancelar.setBounds(72, 315, 115, 37);
        panelDatos.add(btnCancelar);
        
        //agregar
        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnAgregar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		agregarEstudiante();
        	}
        });
        btnAgregar.setToolTipText("agregar");
        btnAgregar.setBounds(213, 315, 115, 37);
        panelDatos.add(btnAgregar);

        
		
	}
	

    private void agregarEstudiante() {
        boolean validacionExitosa = true;
        String idTexto = textId.getText().trim();
        String nombreTexto = textNombre.getText().trim();
        String direccion = textDireccion.getText().trim();
        String centro = textCentro.getText().trim();
        String organismo = textOrganismo.getText().trim();
        String arrastre1 = textSemestre1.getText().trim();
        String arrastre2 = textSemestre2.getText().trim();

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
              filial.addEstudiante(anio, idTexto, nombreTexto, direccion, centro, organismo, arrastre1, arrastre2);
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
       textCentro.setText("");
       textOrganismo.setText("");
       textSemestre1.setText("");
       textSemestre2.setText("");
       
    }
}

