package util;

import javax.swing.table.DefaultTableModel;

public class TrabajadoresMejorPagadosTableModel extends DefaultTableModel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TrabajadoresMejorPagadosTableModel(){
		String[] columns = {"Trabajador", "Categor\u00EDa"};
		
		setColumnIdentifiers(columns);
	}
	
	public void addTrabajadore(String nombre, String categoria){
		Object[] fila = new Object[]{nombre, categoria};
		
		addRow(fila);
	}
	
	public void deleteTrabajadores(int pos){
		removeRow(pos);
	}
	
}
