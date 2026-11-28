package util;

import javax.swing.table.DefaultTableModel;

public class PlanificacionTableModel extends DefaultTableModel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public PlanificacionTableModel() {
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


	@Override
	public boolean isCellEditable(int row, int column){
		return false;
	}

}
