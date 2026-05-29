package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import dao.citaDAO;
import model.Citas;
import view.VentanaVerCitas;

public class ControladorVerCitas implements ActionListener{
	
	private VentanaVerCitas ventana;
	private citaDAO dao;
	private int paciente_id;
	

	public ControladorVerCitas(VentanaVerCitas ventana, int paciente_id) {
		super();
		this.ventana = ventana;
		this.paciente_id = paciente_id;
		this.dao = new citaDAO();
		
		this.ventana.btnVolver.addActionListener(this);
		cargarDatos();
		
	}





	private void cargarDatos() {
		// TODO Auto-generated method stub
		String[] fila = {"id, paciente_id", "medico_id", "fecha", "hora"};
		DefaultTableModel model = new DefaultTableModel(fila, 0);
		
		ArrayList<Citas> lista = dao.getAllCitas();
		if(lista.isEmpty()) {
			ventana.txtFeedback.setText("Error: No hay citas en la tabla");
		}else {
			ventana.txtFeedback.setText("Se han cargado las citas");
			for(Citas c : lista){
				model.addRow(new Object[] {c.getId(), c.getPaciente_id(), c.getMedico_id(), c.getFecha(), c.getHora()});
			}
			
		}
		
		ventana.tabla.setModel(model);
			
	
	}



	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == ventana.btnVolver) {
			ventana.dispose();
		}
		
	}

}
