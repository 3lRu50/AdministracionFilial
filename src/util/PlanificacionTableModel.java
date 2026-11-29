package util;

import javax.swing.table.DefaultTableModel;

public class PlanificacionTableModel extends DefaultTableModel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int anio;


	public PlanificacionTableModel(int anio) {
		if(anio > 6 || anio < 1)
			throw new IllegalArgumentException("ERROR: el a\u00F1o debe estar entre 1 y 6");
		
		String[] columnas = {"Grupo", "Profesor", "Asignatura"};

		setColumnIdentifiers(columnas);
	}

	public void addPlanificacion(String grupo, String profesor, String asignatura){
		Object[] datos = {grupo, profesor, asignatura};

		addRow(datos);
	}

	public void deletePlanificacion(int pos){
		removeRow(pos);
	}

	public void editNoPlanificacion(int pos, String grupo, String profesor,String asignatura){
		setValueAt(grupo, pos, 0);
		setValueAt(profesor, pos, 1);
		setValueAt(asignatura, pos, 2);
	}
	
	public int getAnio(){
		return anio;
	}


	@Override
	public boolean isCellEditable(int row, int column){
		return false;
	}

}
