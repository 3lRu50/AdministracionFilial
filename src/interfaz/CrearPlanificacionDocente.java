package interfaz;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.SystemColor;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import java.awt.Color;

import javax.swing.JComboBox;

import logica.*;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

public class CrearPlanificacionDocente extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Filial filial = Filial.getInstancia();
	private PlanEstudio plan = PlanEstudio.getInstancia();
	private Anio anio;
	private final JPanel contentPanel = new JPanel();
	private PlanificacionDocente planificacionModificar = null;
	private JLabel eProfesor;
	private JLabel Grupo;
	private JLabel eAsignatura;
	private JComboBox<Profesor> comboProfesores;
	private JComboBox<Asignatura> comboAsignatura;
	private JComboBox<Grupo> comboGrupo;
	private Profesor profesor = null;
	private Grupo grupo = null;
	private Asignatura asignatura = null;




	public CrearPlanificacionDocente(Principal principal,
			final CargarTabla panel, int a) {

		this(principal, panel, a, null);
	}

	public CrearPlanificacionDocente(Principal principal, final CargarTabla panel, int a,PlanificacionDocente p) {
		super(principal,true);
		planificacionModificar = p;
		anio = filial.getAnio(a);
		setTitle(planificacionModificar == null? "Crear Planificación Docente" : "Modificar Planificación Docente");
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


		JLabel lblTitulo = new JLabel("CREAR PLANIFICACI\u00D3N", SwingConstants.CENTER);
		lblTitulo.setBackground(SystemColor.text);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPanel.add(panelTitulo);

		// Panel de planificacion
		JPanel panelDatos = new JPanel();
		panelDatos.setBounds(29, 102, 420, 292);
		panelDatos.setBackground(SystemColor.text);
		panelDatos.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Planificacion Docente", TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14)));
		panelDatos.setLayout(null);
		contentPanel.add(panelDatos);

		//grupo

		Grupo = new JLabel("Grupo");
		Grupo.setFont(new Font("Arial", Font.PLAIN, 18));
		Grupo.setBounds(20, 90, 73, 20);
		panelDatos.add(Grupo);


		//asig

		eAsignatura = new JLabel("Asignatura:");
		eAsignatura.setFont(new Font("Arial", Font.PLAIN, 18));
		eAsignatura.setBounds(20, 152, 95, 20);
		panelDatos.add(eAsignatura);

		//profe

		eProfesor = new JLabel("Profesor:");
		eProfesor.setFont(new Font("Arial", Font.PLAIN, 18));
		eProfesor.setBounds(20, 30, 73, 20);
		panelDatos.add(eProfesor);



		comboProfesores = new JComboBox<>();
		comboProfesores.setBounds(20, 59, 218, 20);
		llenarComboProfesores();
		comboProfesores.setSelectedIndex(-1);
		panelDatos.add(comboProfesores);

		comboProfesores.setRenderer(new DefaultListCellRenderer() {



			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(
					JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {

				super.getListCellRendererComponent(
						list, value, index, isSelected, cellHasFocus);

				if (value instanceof Profesor) {
					Profesor p = (Profesor) value;
					setText(p.getNombre());
				}

				return this;
			}
		});


		comboGrupo = new JComboBox<>();
		comboGrupo.setBounds(20, 121, 218, 20);
		llenarComboGrupo();
		comboGrupo.setSelectedIndex(-1);
		panelDatos.add(comboGrupo);

		comboGrupo.setRenderer(new DefaultListCellRenderer() {



			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(
					JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {

				super.getListCellRendererComponent(
						list, value, index, isSelected, cellHasFocus);

				if (value instanceof Grupo) {
					Grupo g = (Grupo) value;
					setText(g.getId());
				}

				return this;
			}
		});


		comboAsignatura = new JComboBox<>();
		comboAsignatura.setBounds(30, 183, 218, 20);
		llenarComboAsignatura();
		comboAsignatura.setSelectedIndex(-1);
		panelDatos.add(comboAsignatura);

		comboAsignatura.setRenderer(new DefaultListCellRenderer() {



			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(
					JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {

				super.getListCellRendererComponent(
						list, value, index, isSelected, cellHasFocus);

				if (value instanceof Asignatura) {
					Asignatura a = (Asignatura) value;
					setText(a.getNombre());
				}

				return this;
			}
		});


		//cancelar
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setToolTipText("cancelar");
		btnCancelar.setBounds(70, 244, 115, 37);
		panelDatos.add(btnCancelar);

		//agregar
		JButton btnAgregar = new JButton(planificacionModificar == null ? "Agregar" : "Modificar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				agregarPlanificacion();
				panel.cargarTabla();
			}
		});
		btnAgregar.setToolTipText("agregar");
		btnAgregar.setBounds(222, 244, 115, 37);
		panelDatos.add(btnAgregar);

		if (planificacionModificar != null) {

			comboProfesores.setSelectedItem(
					planificacionModificar.getProfesor());

			comboGrupo.setSelectedItem(
					planificacionModificar.getGrupo());

			comboAsignatura.setSelectedItem(
					planificacionModificar.getAsignatura());
		}
	} 


	private void agregarPlanificacion(){

		boolean datoIncorrecto = false;
		profesor = (Profesor) comboProfesores.getSelectedItem();
		grupo = (Grupo) comboGrupo.getSelectedItem();
		asignatura = (Asignatura) comboAsignatura.getSelectedItem();

		if (profesor == null ){
			eProfesor.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eProfesor.setForeground(Color.BLACK);

		if (grupo == null ){
			Grupo.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			Grupo.setForeground(Color.BLACK);

		if (asignatura == null ){
			eAsignatura.setForeground(Color.RED);
			datoIncorrecto = true;
		}
		else
			eAsignatura.setForeground(Color.BLACK);

		if(!datoIncorrecto){
			try {
				if (planificacionModificar == null) {
					anio.crearPlanificacion(profesor, asignatura, grupo);
					JOptionPane.showMessageDialog(this, "Planificacion Docente agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					limpiarCampos();
				} else {

					anio.modificarPlanificacion(planificacionModificar, profesor, asignatura,grupo);
					JOptionPane.showMessageDialog(this, "Planificación Docente modificada exitosamente", "Éxito",JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}
			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(this, "Error al crear la Planificacion: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	private void limpiarCampos() {

		comboProfesores.setSelectedIndex(-1);
		comboGrupo.setSelectedIndex(-1);
		comboAsignatura.setSelectedIndex(-1);
	}

	private void llenarComboProfesores(){

		if (filial.getProfesores() != null) {
			for (Profesor p : filial.getProfesores()) {

				comboProfesores.addItem(p);

			}
		} else {
			JOptionPane.showMessageDialog(this,
					"No hay profesores.",
					"Advertencia",
					JOptionPane.WARNING_MESSAGE);
		}
	}	

	private void llenarComboGrupo(){

		if (anio.getGrupos() != null) {
			for (Grupo g : anio.getGrupos()) {

				comboGrupo.addItem(g);

			}
		} else {
			JOptionPane.showMessageDialog(this,
					"No hay grupos.",
					"Advertencia",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	private void llenarComboAsignatura(){

		if (plan.getAsignaturas() != null) {
			for (Asignatura a : plan.getAsignaturas()) {

				if (anio.getAnio() == a.getAnio() || anio.getAnio() == a.getAnio() + 1) {
					comboAsignatura.addItem(a);
				}
			}
		} else {
			JOptionPane.showMessageDialog(this,
					"No hay asignaturas.",
					"Advertencia",
					JOptionPane.WARNING_MESSAGE);
		}
		if (comboAsignatura.getItemCount() == 0) {
			JOptionPane.showMessageDialog(this,
					"No hay asignaturas para este año.",
					"Advertencia",
					JOptionPane.WARNING_MESSAGE);
		}

	}

}
