package interfaz;

import static javax.swing.JOptionPane.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;





import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import logica.Inicializadora;

import java.awt.Toolkit;


public class Principal extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public boolean puedeInicializar = true;
	
	public static final Color   fondo = new Color(171,210,250),
								letra = new Color(240,240,240),
								etiquetas = new Color(27,44,193),
								colorTabla = new Color(118,146,255),
								tabla = new Color(61,81,140);
								
	
	private JPanel contentPane;

	public static void main(String[] args){
		(new Principal()).setVisible(true);
	}

	/**
	 * Create the frame.
	 */
	public Principal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Principal.class.getResource("/imagenes/icon1.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setMinimumSize(new Dimension(1280, 720));
		setTitle("Filial Ciencias T\u00E9cnicas");
		getContentPane().setLayout(new BorderLayout());
		setLocationRelativeTo(null);


		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		final JMenu mnSistema = new JMenu("Sistema");
		menuBar.add(mnSistema);

		JMenuItem mntmPrincipio = new JMenuItem("Principio");
		mntmPrincipio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Main pantalla = new Main();

				cambiarPantalla(pantalla);
			}
		});
		mnSistema.add(mntmPrincipio);

		JMenuItem mntmSalir = new JMenuItem("Salir");
		mntmSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		JMenuItem mntmInicializar = new JMenuItem("Inicializar");
		mntmInicializar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(puedeInicializar){
					puedeInicializar = false;
					Inicializadora.inicializar();
					actualizar();
				}
				else showMessageDialog(Principal.this, "ERROR: solo se puede usar la inicialización cuando no se ha ingresado a ningún formulario de crear", "ERROR", ERROR_MESSAGE);
			}
		});
		mnSistema.add(mntmInicializar);
		mnSistema.add(mntmSalir);

		final JMenu mnAos = new JMenu("A\u00F1os");
		menuBar.add(mnAos);

		JMenu mnPrimerAo = new JMenu("Primer a\u00F1o");
		mnAos.add(mnPrimerAo);

		JMenuItem mntmPlanificacinDocente = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 1);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmGrupos = new JMenuItem("Grupos");
		mntmGrupos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 1);

				cambiarPantalla(pantalla);
			}
		});
		mnPrimerAo.add(mntmGrupos);
		mnPrimerAo.add(mntmPlanificacinDocente);

		JMenu mnSegundoAo = new JMenu("Segundo a\u00F1o");
		mnAos.add(mnSegundoAo);

		JMenuItem mntmPlanificacinDocente_1 = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 2);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmGrupos_1 = new JMenuItem("Grupos");
		mntmGrupos_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnSegundoAo.add(mntmGrupos_1);

		JMenuItem mntmArrastre = new JMenuItem("Grupos arrastre");
		mnSegundoAo.add(mntmArrastre);
		mntmArrastre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(Principal.this, 2);

				cambiarPantalla(pantalla);
			}
		});
		mnSegundoAo.add(mntmPlanificacinDocente_1);

		JMenu mnTercerAo = new JMenu("Tercer a\u00F1o");
		mnAos.add(mnTercerAo);

		JMenuItem mntmPlanificacinDocente_2 = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 3);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmGrupos_2 = new JMenuItem("Grupos");
		mntmGrupos_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnTercerAo.add(mntmGrupos_2);

		JMenuItem mntmArrastres = new JMenuItem("Grupos arrastre");
		mnTercerAo.add(mntmArrastres);
		mntmArrastres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(Principal.this, 3);

				cambiarPantalla(pantalla);
			}
		});
		mnTercerAo.add(mntmPlanificacinDocente_2);

		JMenu mnCuartoAo = new JMenu("Cuarto a\u00F1o");
		mnAos.add(mnCuartoAo);

		JMenuItem mntmGrupos_3 = new JMenuItem("Grupos");
		mntmGrupos_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnCuartoAo.add(mntmGrupos_3);

		JMenuItem mntmArrastres_1 = new JMenuItem("Grupos arrastre");
		mnCuartoAo.add(mntmArrastres_1);
		mntmArrastres_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(Principal.this, 4);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmPlanificacinDocente_3 = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 4);

				cambiarPantalla(pantalla);
			}
		});
		mnCuartoAo.add(mntmPlanificacinDocente_3);

		JMenu mnQuintoAo = new JMenu("Quinto a\u00F1o");
		mnAos.add(mnQuintoAo);

		JMenuItem mntmGrupos_4 = new JMenuItem("Grupos");
		mntmGrupos_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 5);

				cambiarPantalla(pantalla);
			}
		});
		mnQuintoAo.add(mntmGrupos_4);

		JMenuItem mntmArrastres_2 = new JMenuItem("Grupos arrastre");
		mnQuintoAo.add(mntmArrastres_2);
		mntmArrastres_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(Principal.this, 5);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmPlanificacinDocente_4 = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 5);

				cambiarPantalla(pantalla);
			}
		});
		mnQuintoAo.add(mntmPlanificacinDocente_4);

		JMenu mnSextoAo = new JMenu("Sexto a\u00F1o");
		mnAos.add(mnSextoAo);

		JMenuItem mntmGrupos_5 = new JMenuItem("Grupos");
		mntmGrupos_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerGrupos pantalla = new VerGrupos(Principal.this, 6);

				cambiarPantalla(pantalla);
			}
		});
		mnSextoAo.add(mntmGrupos_5);

		JMenuItem mntmArrastres_3 = new JMenuItem("Grupos arrastre");
		mnSextoAo.add(mntmArrastres_3);
		mntmArrastres_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerArrastres pantalla = new VerArrastres(Principal.this, 6);

				cambiarPantalla(pantalla);
			}
		});

		JMenuItem mntmPlanificacinDocente_5 = new JMenuItem("Planificaci\u00F3n docente");
		mntmPlanificacinDocente_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerPlanificacion pantalla = new VerPlanificacion(Principal.this, 6);

				cambiarPantalla(pantalla);
			}
		});
		mnSextoAo.add(mntmPlanificacinDocente_5);

		JMenu mnColectivoDeTrabajadores = new JMenu("Colectivo de trabajadores");
		menuBar.add(mnColectivoDeTrabajadores);

		JMenuItem mntmNoDocentes = new JMenuItem("No Docentes");
		mntmNoDocentes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerNoDocentes pantalla = new VerNoDocentes(Principal.this);

				cambiarPantalla(pantalla);
			}
		});
		mnColectivoDeTrabajadores.add(mntmNoDocentes);

		JMenu mnClaustro = new JMenu("Claustro");
		mnColectivoDeTrabajadores.add(mnClaustro);

		JMenuItem mntmConsejoDeDireccin = new JMenuItem("Consejo de direcci\u00F3n");
		mntmConsejoDeDireccin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsejoDireccion pantalla = new ConsejoDireccion();

				cambiarPantalla(pantalla);
			}
		});
		mnClaustro.add(mntmConsejoDeDireccin);

		JMenuItem mntmProfesores = new JMenuItem("Profesores");
		mntmProfesores.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerProfesores pantalla = new VerProfesores(Principal.this);

				cambiarPantalla(pantalla);
			}
		});
		mnClaustro.add(mntmProfesores);

		JMenu mnPlanDeEstudios = new JMenu("Plan de estudios");
		menuBar.add(mnPlanDeEstudios);

		JMenuItem mntmAsignaturas = new JMenuItem("Asignaturas");
		mntmAsignaturas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerAsignaturas pantalla = new VerAsignaturas(Principal.this);

				cambiarPantalla(pantalla);
			}
		});
		mnPlanDeEstudios.add(mntmAsignaturas);

		JMenu mnEstadsticas = new JMenu("Estad\u00EDsticas");
		menuBar.add(mnEstadsticas);

		JMenuItem mntmRankingArrastres = new JMenuItem("Ranking arrastres");
		mntmRankingArrastres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerRankingArrastres pantalla = new VerRankingArrastres();

				cambiarPantalla(pantalla);
			}
		});
		mnEstadsticas.add(mntmRankingArrastres);

		JMenuItem mntmTrabajadoresMejorPagados = new JMenuItem("Trabajadores mejor pagados");
		mntmTrabajadoresMejorPagados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VerTrabajadoresMejorPagados pantalla = new VerTrabajadoresMejorPagados();

				cambiarPantalla(pantalla);
			}
		});
		mnEstadsticas.add(mntmTrabajadoresMejorPagados);
		
		JMenuItem mntmSuspensosPorAsignatura = new JMenuItem("Suspensos por asignatura");
		mntmSuspensosPorAsignatura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerEstadisticasAsignatura pantalla = new VerEstadisticasAsignatura();
				
				cambiarPantalla(pantalla);
			}
		});
		mnEstadsticas.add(mntmSuspensosPorAsignatura);
		
		JMenuItem mntmRecorridoPorEstudiante = new JMenuItem("Recorrido por estudiante");
		mntmRecorridoPorEstudiante.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VerResultadosAcademicosEstudiante pantalla = new VerResultadosAcademicosEstudiante();
				
				cambiarPantalla(pantalla);
			}
		});
		mnEstadsticas.add(mntmRecorridoPorEstudiante);
		contentPane = new Main();
		contentPane.setBorder(new EmptyBorder(0,0,0,0));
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

	public void actualizar(){
		if(contentPane.getComponentCount() > 0){
			JPanel pantalla = (JPanel) contentPane.getComponent(0);

			if(pantalla instanceof CargarTabla){
				((CargarTabla) pantalla).cargarTabla();
				contentPane.revalidate();
				contentPane.repaint();
			}
		}
	}


}

