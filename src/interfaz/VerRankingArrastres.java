package interfaz;

import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import logica.Filial;
import util.RankingArrastreTableModel;
import logica.Arrastre;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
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
		setLayout(null);
		
		JLabel lblVerAsignaturas = new JLabel("Ver ranking de arrastres");
		lblVerAsignaturas.setFont(new Font("Arial", Font.BOLD, 20));
		lblVerAsignaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerAsignaturas.setBackground(SystemColor.textHighlight);
		lblVerAsignaturas.setOpaque(true);
		lblVerAsignaturas.setBounds(0, 0, 700, 47);
		lblVerAsignaturas.setHorizontalTextPosition(SwingConstants.CENTER);
		add(lblVerAsignaturas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(50, 150, 600, 330);
		add(scrollPane);
		
		 table = new JTable();
		 modelo = new RankingArrastreTableModel();
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		// ComboBox de año
		JLabel lblAnio = new JLabel("Año académico:");
		lblAnio.setFont(new Font("Arial", Font.PLAIN, 18));
		lblAnio.setBounds(20, 75, 150, 25);
		add(lblAnio);

		comboAnio = new JComboBox<Integer>();
		comboAnio.setBounds(170, 75, 130, 25);

		for (int i = 1; i <= 6; i++) {
		    comboAnio.addItem(i);
		}
		add(comboAnio);
		
		// ComboBox de semestre
		JLabel lblSemestre = new JLabel("Semestre:");
		lblSemestre.setFont(new Font("Arial", Font.PLAIN, 18));
		lblSemestre.setBounds(328, 75, 102, 25);
		add(lblSemestre);

		comboSemestre = new JComboBox<Integer>();
		comboSemestre.setBounds(430, 75, 150, 25);

		for (int i = 1; i <= 2; i++) {
		    comboSemestre.addItem(i);
		}

		add(comboSemestre);
		
		comboAnio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarTabla();
			}
		});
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
		ArrayList<Arrastre> arrastres = Filial.getInstancia().rankingArrastres(anio, semestre);
		
	
		
		for(int i = 0; i < arrastres.size(); i++){
			
			String posicion = Integer.toString( i + 1);
			String cantidad = Integer.toString(arrastres.get(i).getCantEstudiantes());
			modelo.addArrastre(posicion, arrastres.get(i).getAsignatura(),cantidad);
		}
			
	}

}
