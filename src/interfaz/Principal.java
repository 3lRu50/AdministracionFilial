package interfaz;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;


public class Principal extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Principal() {
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(true);
		setBounds(100, 100, 730, 600);
		setTitle("Filia Ciencias T\u00E9cnicas");
		getContentPane().setLayout(new BorderLayout());


		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnMain = new JMenu("Main");
		menuBar.add(mnMain);

		JMenu mnAos = new JMenu("A\u00F1os");
		menuBar.add(mnAos);

		JMenu mnPrimerAo = new JMenu("Primer a\u00F1o");
		mnAos.add(mnPrimerAo);

		JMenu mnPlanificacinDocente = new JMenu("Planificaci\u00F3n docente");
		mnPrimerAo.add(mnPlanificacinDocente);

		JMenuItem mntmVerPlanificacinDocente = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(1);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente.add(mntmVerPlanificacinDocente);

		JMenuItem mntmAgregarPlanificacin = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente.add(mntmAgregarPlanificacin);

		JMenu mnGrupos = new JMenu("Grupos");
		mnPrimerAo.add(mnGrupos);

		JMenuItem mntmIf = new JMenuItem("IF-1");
		mntmIf.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(1, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos.add(mntmIf);

		JMenuItem mntmIf_1 = new JMenuItem("IF-2");
		mntmIf_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(1, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos.add(mntmIf_1);

		JMenuItem mntmIf_2 = new JMenuItem("IF-3");
		mntmIf_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(1, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos.add(mntmIf_2);

		JMenuItem mntmIf_3 = new JMenuItem("IF-4");
		mntmIf_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(1, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos.add(mntmIf_3);

		JMenu mnSegundoAo = new JMenu("Segundo a\u00F1o");
		mnAos.add(mnSegundoAo);

		JMenu mnPlanificacinDocente_3 = new JMenu("Planificaci\u00F3n docente");
		mnSegundoAo.add(mnPlanificacinDocente_3);

		JMenuItem mntmVerPlanificacinDocente_1 = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(2);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente_3.add(mntmVerPlanificacinDocente_1);

		JMenuItem mntmAgregarPlanificacin_1 = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente_3.add(mntmAgregarPlanificacin_1);

		JMenu mnGrupo = new JMenu("Grupos");
		mnSegundoAo.add(mnGrupo);

		JMenuItem mntmIf_5 = new JMenuItem("IF-5");
		mntmIf_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(2, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupo.add(mntmIf_5);

		JMenuItem mntmIf_4 = new JMenuItem("IF-6");
		mntmIf_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(2, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupo.add(mntmIf_4);

		JMenuItem mntmIf_6 = new JMenuItem("IF-7");
		mntmIf_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(2, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupo.add(mntmIf_6);

		JMenuItem mntmIf_7 = new JMenuItem("IF-8");
		mntmIf_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(2, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupo.add(mntmIf_7);

		JMenuItem mntmArrastre = new JMenuItem("Arrastres");
		mntmArrastre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupo.add(mntmArrastre);

		JMenu mnTercerAo = new JMenu("Tercer a\u00F1o");
		mnAos.add(mnTercerAo);

		JMenu mnPlanificacinDocente_1 = new JMenu("Planificaci\u00F3n docente");
		mnTercerAo.add(mnPlanificacinDocente_1);

		JMenuItem mntmVerPlanificacinDocente_2 = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(3);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente_1.add(mntmVerPlanificacinDocente_2);

		JMenuItem mntmAgregarPlanificacin_2 = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente_1.add(mntmAgregarPlanificacin_2);

		JMenu mnGrupos_1 = new JMenu("Grupos");
		mnTercerAo.add(mnGrupos_1);

		JMenuItem mntmIf_8 = new JMenuItem("IF-9");
		mntmIf_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(3, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_1.add(mntmIf_8);

		JMenuItem mntmIf_9 = new JMenuItem("IF-10");
		mntmIf_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(3, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_1.add(mntmIf_9);

		JMenuItem mntmIf_10 = new JMenuItem("IF-10");
		mntmIf_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(3, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_1.add(mntmIf_10);

		JMenuItem mntmIf_11 = new JMenuItem("IF-12");
		mntmIf_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(3, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_1.add(mntmIf_11);

		JMenuItem mntmArrastres = new JMenuItem("Arrastres");
		mntmArrastres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_1.add(mntmArrastres);

		JMenu mnCuartoAo = new JMenu("Cuarto a\u00F1o");
		mnAos.add(mnCuartoAo);

		JMenu mnPlanificacinDocente_2 = new JMenu("Planificaci\u00F3n docente");
		mnCuartoAo.add(mnPlanificacinDocente_2);

		JMenuItem mntmVerPlanificacinDocente_3 = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(4);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente_2.add(mntmVerPlanificacinDocente_3);

		JMenuItem mntmAgregarPlanificacin_3 = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente_2.add(mntmAgregarPlanificacin_3);

		JMenu mnGrupos_2 = new JMenu("Grupos");
		mnCuartoAo.add(mnGrupos_2);

		JMenuItem mntmIf_12 = new JMenuItem("IF-13");
		mntmIf_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(4, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_2.add(mntmIf_12);

		JMenuItem mntmIf_13 = new JMenuItem("IF-14");
		mntmIf_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(4, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_2.add(mntmIf_13);

		JMenuItem mntmIf_14 = new JMenuItem("IF-15");
		mntmIf_14.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(4, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_2.add(mntmIf_14);

		JMenuItem mntmIf_15 = new JMenuItem("IF-16");
		mntmIf_15.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(4, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_2.add(mntmIf_15);

		JMenuItem mntmArrastres_1 = new JMenuItem("Arrastres");
		mntmArrastres_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_2.add(mntmArrastres_1);

		JMenu mnQuintoAo = new JMenu("Quinto a\u00F1o");
		mnAos.add(mnQuintoAo);

		JMenu mnPlanificacinDocente_4 = new JMenu("Planificaci\u00F3n docente");
		mnQuintoAo.add(mnPlanificacinDocente_4);

		JMenuItem mntmAgregarPlanificacin_4 = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente_4.add(mntmAgregarPlanificacin_4);

		JMenuItem mntmVerPlanificacinDocente_4 = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(5);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente_4.add(mntmVerPlanificacinDocente_4);

		JMenu mnGrupos_3 = new JMenu("Grupos");
		mnQuintoAo.add(mnGrupos_3);

		JMenuItem mntmIf_16 = new JMenuItem("IF-17");
		mntmIf_16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(5, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_3.add(mntmIf_16);

		JMenuItem mntmIf_17 = new JMenuItem("IF-18");
		mntmIf_17.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(5, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_3.add(mntmIf_17);

		JMenuItem mntmIf_18 = new JMenuItem("IF-19");
		mntmIf_18.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(5, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_3.add(mntmIf_18);

		JMenuItem mntmIf_19 = new JMenuItem("IF-20");
		mntmIf_19.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(5, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_3.add(mntmIf_19);

		JMenuItem mntmArrastres_2 = new JMenuItem("Arrastres");
		mntmArrastres_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(5);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_3.add(mntmArrastres_2);

		JMenu mnSextoAo = new JMenu("Sexto a\u00F1o");
		mnAos.add(mnSextoAo);

		JMenu mnPlanificacinDocente_5 = new JMenu("Planificaci\u00F3n docente");
		mnSextoAo.add(mnPlanificacinDocente_5);

		JMenuItem mntmVerPlanificacinDocente_5 = new JMenuItem("Ver planificaci\u00F3n docente");
		mntmVerPlanificacinDocente_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(6);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanificacinDocente_5.add(mntmVerPlanificacinDocente_5);

		JMenuItem mntmAgregarPlanificacin_5 = new JMenuItem("Agregar planificaci\u00F3n");
		mnPlanificacinDocente_5.add(mntmAgregarPlanificacin_5);

		JMenu mnGrupos_4 = new JMenu("Grupos");
		mnSextoAo.add(mnGrupos_4);

		JMenuItem mntmIf_20 = new JMenuItem("IF-21");
		mntmIf_20.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(6, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_4.add(mntmIf_20);

		JMenuItem mntmIf_21 = new JMenuItem("IF-22");
		mntmIf_21.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(6, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_4.add(mntmIf_21);

		JMenuItem mntmIf_22 = new JMenuItem("IF-23");
		mntmIf_22.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(6, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_4.add(mntmIf_22);

		JMenuItem mntmIf_23 = new JMenuItem("IF-24");
		mntmIf_23.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerEstudiantes pantalla = new VerEstudiantes(6, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_4.add(mntmIf_23);

		JMenuItem mntmArrastres_3 = new JMenuItem("Arrastres");
		mntmArrastres_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(6);

				cambiarPantalla(pantalla);
			}
		});
		mnGrupos_4.add(mntmArrastres_3);

		JMenu mnColectivoDeTrabajadores = new JMenu("Colectivo de trabajadores");
		menuBar.add(mnColectivoDeTrabajadores);

		JMenu mnProfesores = new JMenu("Profesores");
		mnColectivoDeTrabajadores.add(mnProfesores);

		JMenuItem mntmAgregarProfesor = new JMenuItem("Agregar profesor");
		mnProfesores.add(mntmAgregarProfesor);

		JMenuItem mntmVerProfesores = new JMenuItem("Ver profesores");
		mnProfesores.add(mntmVerProfesores);

		JMenu mnNoDocentes = new JMenu("No docentes");
		mnColectivoDeTrabajadores.add(mnNoDocentes);

		JMenuItem mntmVerNoDocentes = new JMenuItem("Ver no docentes");
		mnNoDocentes.add(mntmVerNoDocentes);

		JMenuItem mntmAgregarNoDocente = new JMenuItem("Agregar no docente");
		mnNoDocentes.add(mntmAgregarNoDocente);

		JMenu mnPlanDeEstudio = new JMenu("Plan de Estudio");
		menuBar.add(mnPlanDeEstudio);

		JMenuItem mntmAgregarAsignatura = new JMenuItem("Agregar asignatura");
		mnPlanDeEstudio.add(mntmAgregarAsignatura);

		JMenuItem mntmVerAsignaturas = new JMenuItem("Ver asignaturas");
		mntmVerAsignaturas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerAsignaturas pantalla = new VerAsignaturas();
				cambiarPantalla(pantalla);
			}
		});
		mnPlanDeEstudio.add(mntmVerAsignaturas);

		JMenu mnEstadsticas = new JMenu("Estad\u00EDsticas");
		menuBar.add(mnEstadsticas);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());
	}

	public void cambiarPantalla(JPanel pantalla){
		contentPane.removeAll();
		contentPane.add(pantalla, BorderLayout.CENTER);
		contentPane.revalidate();
		contentPane.repaint();
		pantalla.setVisible(true);
	}


}

