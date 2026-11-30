package util;

import javax.swing.table.DefaultTableModel;

public class RankingArrastreTableModel extends DefaultTableModel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public RankingArrastreTableModel() {
		String[] columnas = {"Posición", "Asignatura", "Cantidad de arrastres"};

		setColumnIdentifiers(columnas);
	}
	
	public void addArrastre(String posicion, String asignatura, String cantidad){
		Object[] datos = {posicion, asignatura, cantidad};

		addRow(datos);
	}
	
	 public void limpiar() {
	        setRowCount(0);
	    }
	
	@Override
	public boolean isCellEditable(int row, int column){
		return false;
	}

	

}
