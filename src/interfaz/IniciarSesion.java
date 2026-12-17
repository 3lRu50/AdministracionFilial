package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;

import static interfaz.Principal.*;
import interfaz.Principal;

public class IniciarSesion extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField jpassClave;
	private JLabel label;
	private JLabel label_1;

	private void abrirAplicacion(){
		this.dispose();
		Principal administracion = new Principal();
		administracion.setVisible(true);

	}

	public IniciarSesion() {


		setTitle("Iniciar Sesion Usuario");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 609);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);


		JPanel panel = new JPanel();
		panel.setForeground(new Color(0, 0, 0));
		panel.setName("");
		panel.setBackground(fondo);
		panel.setBorder(null);
		panel.setBounds(0, 0, 594, 580);
		contentPane.add(panel);
		panel.setLayout(null);


		JPanel loginPanel = new JPanel();
		loginPanel.setBorder(new CompoundBorder(new LineBorder(new Color(240, 240, 240), 3), null));
		loginPanel.setBackground(new Color(253, 245, 230));
		loginPanel.setBounds(112, 49, 356, 449);
		loginPanel.setOpaque(true);
		panel.add(loginPanel);
		loginPanel.setLayout(null);

		JLabel lblAdministracin = new JLabel("Administraci\u00F3n");
		lblAdministracin.setBackground(UIManager.getColor("textText"));
		lblAdministracin.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdministracin.setFont(new Font("Bell MT", Font.BOLD, 36));
		lblAdministracin.setForeground(UIManager.getColor("textText")); 
		lblAdministracin.setBounds(10, 11, 331, 60);

		lblAdministracin.setBorder(new CompoundBorder(
				new MatteBorder(0, 0, 2, 0, new Color(100, 149, 237)), 
				new EmptyBorder(0, 0, 5, 0)
				));
		loginPanel.add(lblAdministracin);

		JLabel subLabel = new JLabel("Filial de Ciencias T\u00E9cnicas");
		subLabel.setHorizontalAlignment(SwingConstants.CENTER);
		subLabel.setFont(new Font("Bell MT", Font.PLAIN, 28));
		subLabel.setForeground(UIManager.getColor("textText"));
		subLabel.setBounds(10, 82, 341, 32);
		loginPanel.add(subLabel);

		label = new JLabel("Usuario:");
		label.setHorizontalAlignment(SwingConstants.LEFT);
		label.setFont(new Font("Arial", Font.BOLD, 18));
		label.setForeground(UIManager.getColor("textText"));
		label.setBounds(31, 174, 100, 30);
		loginPanel.add(label);

		txtUsuario = new JTextField();
		txtUsuario.setToolTipText("");
		txtUsuario.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtUsuario.setBounds(31, 215, 300, 35);
		txtUsuario.setBorder(new CompoundBorder(new LineBorder(new Color(200, 220, 255), 2, true), new EmptyBorder(5, 10, 5, 10)));
		txtUsuario.setBackground(UIManager.getColor("menu"));
		loginPanel.add(txtUsuario);

		label_1 = new JLabel("Contraseña:");
		label_1.setHorizontalAlignment(SwingConstants.LEFT);
		label_1.setFont(new Font("Arial", Font.BOLD, 18));
		label_1.setForeground(UIManager.getColor("windowText"));
		label_1.setBounds(31, 261, 120, 30);
		loginPanel.add(label_1);

		jpassClave = new JPasswordField();
		jpassClave.setToolTipText("contrase\u00F1a");
		jpassClave.setFont(new Font("Tahoma", Font.PLAIN, 16));
		jpassClave.setBounds(31, 302, 300, 35);
		jpassClave.setBorder(new CompoundBorder(
				new LineBorder(new Color(200, 220, 255), 2, true),
				new EmptyBorder(5, 10, 5, 10)
				));
		jpassClave.setBackground(UIManager.getColor("menu"));
		loginPanel.add(jpassClave);

		JButton botonIngresar = new JButton();
		botonIngresar.setFont(new Font("Arial", Font.BOLD, 15));
		botonIngresar.setBackground(etiquetas);
		botonIngresar.setForeground(letra);
		botonIngresar.setText("Continuar");
		botonIngresar.setToolTipText("continuar");
		botonIngresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				entrar();
			}
		});
		botonIngresar.setBounds(104, 361, 140, 40);
		loginPanel.add(botonIngresar);
		getRootPane().setDefaultButton(botonIngresar);


	}

	private void entrar(){

		boolean datoIncorrecto = false;
		String nombre = txtUsuario.getText().trim();
		char[] clave = jpassClave.getPassword();
		String claveFinal = new String(clave);

		if (nombre == null || nombre.isEmpty()){
			label.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			label.setForeground(Color.BLACK);

		if (claveFinal == null || claveFinal.isEmpty()){
			label_1.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			label_1.setForeground(Color.BLACK);

		if (datoIncorrecto)
			JOptionPane.showMessageDialog(IniciarSesion.this, "No pueden estar vacíos los campos marcados en rojo.","Error", JOptionPane.ERROR_MESSAGE);

		if(!datoIncorrecto){
			JOptionPane.showMessageDialog(null, 
					"Bienvenido al sistema de gestión de la Filial de Ciencias Técnicas", 
					"Ingreso Exitoso", JOptionPane.INFORMATION_MESSAGE);
			dispose();
			abrirAplicacion();

		} 
	}


}
