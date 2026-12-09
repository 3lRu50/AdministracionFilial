package interfaz;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import util.RankingArrastreTableModel;
import logica.Arrastre;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.border.EmptyBorder;
public class VerRankingArrastres extends JPanel implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
	private RankingArrastreTableModel modelo;
	private int anio = 1;
	private int semestre = 1;
	private JComboBox<Integer> comboAnio;
	private JComboBox<Integer> comboSemestre;

	/**
	 * Create the panel.
	 */
	public VerRankingArrastres() {
		setBounds(100,100, 700, 500);
		setLayout(new BorderLayout(0, 0));

		JLabel lblVerAsignaturas = new JLabel("Ver ranking de arrastres");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 65));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas, BorderLayout.NORTH);




		JPanel panel = new JPanel();
		add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));


		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(new EmptyBorder(0, 20, 20, 20));
		panel.add(scrollPane, BorderLayout.CENTER);


		table = new JTable();
		modelo = new RankingArrastreTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);


		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EmptyBorder(20, 40, 20, 40));
		panel.add(panel_1, BorderLayout.NORTH);
		panel_1.setLayout(new GridLayout(1, 0, 100, 0));

		JPanel panel_2 = new JPanel();
		panel_1.add(panel_2);

		// ComboBox de año
		JLabel lblAnio = new JLabel("Año académico:");
		lblAnio.setPreferredSize(new Dimension(90, 40));
		lblAnio.setMinimumSize(new Dimension(90, 40));
		lblAnio.setMaximumSize(new Dimension(90, 40));
		panel_2.add(lblAnio);
		lblAnio.setFont(new Font("Arial", Font.PLAIN, 18));

		comboAnio = new JComboBox<Integer>();

		comboAnio.setPreferredSize(new Dimension(90, 40));
		comboAnio.setMinimumSize(new Dimension(90, 40));
		comboAnio.setMaximumSize(new Dimension(90, 40));
		
		
		comboSemestre = new JComboBox<Integer>();
		comboSemestre.setPreferredSize(new Dimension(90, 40));
		comboSemestre.setMinimumSize(new Dimension(90, 40));
		comboSemestre.setMaximumSize(new Dimension(90, 40));
		
		panel_2.add(comboAnio);
		
		for (int i = 2; i <= 6; i++) {
			comboAnio.addItem(i);
		}

		for (int i = 1; i <= 2; i++) {
			comboSemestre.addItem(i);
		}

		comboAnio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarTabla();
			}
		});

		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3);


		// ComboBox de semestre
		JLabel lblSemestre = new JLabel("Semestre:");

		lblSemestre.setPreferredSize(new Dimension(90, 40));
		lblSemestre.setMinimumSize(new Dimension(90, 40));
		lblSemestre.setMaximumSize(new Dimension(90, 40));
		panel_3.add(lblSemestre);
		lblSemestre.setFont(new Font("Arial", Font.PLAIN, 18));

		panel_3.add(comboSemestre);

		comboSemestre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarTabla();
			}
		});



		cargarTabla();
	}

	@Override
	public void cargarTabla(){
		modelo.setRowCount(0);

		anio = (Integer) comboAnio.getSelectedItem();
		semestre = (Integer) comboSemestre.getSelectedItem();

		modelo.limpiar();
		ArrayList<Arrastre> arrastres = filial.rankingArrastres(anio, semestre);



		for(int i = 0; i < arrastres.size(); i++){

			String posicion = Integer.toString( i + 1);
			String cantidad = Integer.toString(arrastres.get(i).getCantEstudiantes());
			modelo.addArrastre(posicion, arrastres.get(i).getAsignatura(),cantidad);
		}

	}

}
