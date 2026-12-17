package interfaz;

import static interfaz.Principal.*;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;

public class VerGrupos extends JPanel implements CargarTabla{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTabbedPane tabbedPane;
	private int grupo;
	private JLabel label;
	private Font fuente;

	/**
	 * Create the panel.
	 */
	public VerGrupos(Principal padre, final int anio) {
		setLayout(new BorderLayout(0, 0));
		grupo = 1;
		
		fuente = new Font("Arial", Font.BOLD, padre.getHeight() / 50);
		setBackground(fondo);
		
		label = new JLabel("Ver estudiantes | a\u00F1o "+ anio +", grupo IF-"+ ((anio-1)*4 + grupo));
		label.setOpaque(true);
		label.setBackground(etiquetas);
		label.setForeground(letra);
		label.setHorizontalTextPosition(SwingConstants.CENTER);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setFont(new Font("Arial", Font.BOLD, 65));
		label.setBorder(new EmptyBorder(1, 1, 1, 1));
		add(label, BorderLayout.NORTH);

		tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBackground(fondo);
		tabbedPane.setForeground(letra);
		tabbedPane.setFont(fuente);
		tabbedPane.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				int grupoNuevo = tabbedPane.getSelectedIndex() + 1;
				label.setText( label.getText().replace(  "IF-"+ ((anio-1)*4 + grupo),    "IF-"+ ((anio-1)*4 + grupoNuevo)  ));
				
				
				grupo = grupoNuevo;
				((CargarTabla) tabbedPane.getSelectedComponent()).cargarTabla();
			}
		});
		add(tabbedPane, BorderLayout.CENTER);

		for(int grupo = 1; grupo <= 4; grupo++){
			VerEstudiantes verEstudiantes = new VerEstudiantes(padre, anio, grupo);
			tabbedPane.addTab("IF-" + ((anio-1)*4 + grupo), verEstudiantes);
		}
	}
	
	@Override
	public void cargarTabla(){
		( (CargarTabla) tabbedPane.getSelectedComponent()).cargarTabla();
	}

}
