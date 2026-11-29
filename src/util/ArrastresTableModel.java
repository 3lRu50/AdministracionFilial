package util;

import javax.swing.table.DefaultTableModel;

public class ArrastresTableModel extends DefaultTableModel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int anio;

	public ArrastresTableModel(int anio) {
		if(anio > 6 || anio < 2)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 2 y 6 (a\u00F1os con grupos arrastres)");
		this.anio = anio;
		
		String[] columnas = {"ID", "Asignatura", "Cant. estudiantes"};

		setColumnIdentifiers(columnas);
	}

	public void addArrastre(String id,String asignatura, String cantEst){
		Object[] datos = {id, asignatura, cantEst};

		addRow(datos);
	}

	public void deleteArrastre(int pos){
		removeRow(pos);
	}

	public void editArrastre(int pos, String id,String asignatura, String cantEst){
		setValueAt(id, pos, 0);
		setValueAt(asignatura, pos, 1);
		setValueAt(cantEst, pos, 2);
	}
	
	public int getAnio(){
		return anio;
	}


	@Override
	public boolean isCellEditable(int row, int column){
		return false;
	}

}
