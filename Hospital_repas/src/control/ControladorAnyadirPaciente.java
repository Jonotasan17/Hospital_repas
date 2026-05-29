package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import dao.PacientesDAO;
import model.Medico;
import model.Paciente;
import view.VentanaAnyadirPaciente;

public class ControladorAnyadirPaciente implements ActionListener{

	private VentanaAnyadirPaciente vent;
	private PacientesDAO pacientdao;
	private Medico medic;
	
	public ControladorAnyadirPaciente(VentanaAnyadirPaciente vent, Medico medic) {
		this.vent = vent;
		this.medic = medic;
		this.pacientdao = new PacientesDAO();
		
		this.vent.btnAnyadir.addActionListener(this);
		this.vent.btnVolver.addActionListener(this);
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == vent.btnAnyadir) {
			anyadirPaciente();
		}
		
		
		if(e.getSource() == vent.btnVolver) {
			vent.dispose();
		}
		
	}


	private void anyadirPaciente() {
		// TODO Auto-generated method stub
		String nombre = vent.txtNombre.getText().trim();
		String apellido = vent.txtApellido.getText().trim();
		String email = vent.txtEmail.getText().trim();
		String contrasena = vent.txtContrasena.getText().trim();
		
		if(nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
			vent.txtFeedback.setText("Error: las filas estan vacias, introduzca algo");
			return;
		}
		
		String nombreMedico = medic.getNombre() + " " + medic.getApellido();
		Paciente nuevo = new Paciente(0, nombre, apellido, email, contrasena, nombreMedico);
		
		boolean ok = pacientdao.addPaciente(nuevo);
		if(ok) {
			vent.txtFeedback.setText("Se ha anyadido el nuevo paciente correctamente");
		}else {
			vent.txtFeedback.setText("Error: no se a podido anyadir la funcion correctamente");
		}	
		
	}

}
