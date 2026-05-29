package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import dao.PacientesDAO;
import dao.citaDAO;
import model.Citas;
import model.Medico;
import model.Paciente;
import view.VentanaAnyadirCita;

public class ControladorAnyadirCita implements ActionListener{
	
	private VentanaAnyadirCita vent;
	private citaDAO dao;
	private Medico medic;
	private PacientesDAO pacientdao;
	private ArrayList<Paciente> pacientList;
		
	public ControladorAnyadirCita(VentanaAnyadirCita vent, Medico medic) {
		this.vent = vent;
		this.medic = medic;
		this.dao = new citaDAO();
		this.pacientdao = new PacientesDAO();
		this.pacientList = new ArrayList<>();
		
		
		this.vent.btnVolver.addActionListener(this);
		this.vent.btnAnyadir.addActionListener(this);
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == vent.btnAnyadir) {
			anyadirCita();
		}
		
		
		if(e.getSource() == vent.btnVolver) {
			vent.dispose();
		}
		
	}

	private void anyadirCita() {
		// TODO Auto-generated method stub
		int idx = vent.cmbPacientes.getSelectedIndex();
		
		if(idx == -1) {
			vent.txtFeedback.setText("Error a la hora de cargar los pacientes");
		}
		
		int paciente_id = pacientList.get(idx).getId();
		String fecha = (String) vent.cmbFecha.getSelectedItem();
		int hora = (int) vent.cmbHora.getSelectedItem();
		
		Citas nueva = new Citas(0, paciente_id, medic.getId(), fecha, hora);
		boolean ok = dao.addCitas(nueva);
		if(ok) {
			vent.txtFeedback.setText("La cita se ha creado correctamente ");
		}else {
			vent.txtFeedback.setText("Error a la hora de crear la cita");
		}		
		
	}
	
}
