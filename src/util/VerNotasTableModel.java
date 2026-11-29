package util;

public class VerNotasTableModel  extends javax.swing.table.DefaultTableModel{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public VerNotasTableModel() {
		String[] columnas = {"Asignatura", "1ra convocatoria", "2da convocatoria", "Abonado", "Nota final"};

		setColumnIdentifiers(columnas);
	}

	public void addEvaluacion(String asignatura, String nota1, String nota2, String abonado, String notaFinal){
		Object[] datos = {asignatura, nota1, nota2, abonado, notaFinal};

		addRow(datos);
	}

	public void deleteEvaluacion(int pos){
		removeRow(pos);
	}

	public void editEvaluacion(int pos, String asignatura, String nota1,String nota2, String abonado, String notaFinal){
		setValueAt(asignatura, pos, 0);
		setValueAt(nota1, pos, 1);
		setValueAt(nota2, pos, 2);
		setValueAt(abonado, pos, 3);
		setValueAt(notaFinal, pos, 4);
	}


	@Override
	public boolean isCellEditable(int row, int column){
		return false;
	}



}
