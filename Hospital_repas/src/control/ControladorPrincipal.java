package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.*;
import view.*;
import dao.*;
import model.Medico;
import model.Paciente;
import model.Persona;

public class ControladorPrincipal implements ActionListener{
	
	private VentanaLogin ventLogin;
	private PacientesDAO pacientdao;
	private citaDAO citasdao;
	
	
	public ControladorPrincipal(VentanaLogin ventLogin) {
		this.ventLogin = ventLogin;
		this.pacientdao = new PacientesDAO();
		this.citasdao = new citaDAO();
		
		this.ventLogin.btnEntrar.addActionListener(this);
		this.ventLogin.btnSalir.addActionListener(this);	
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == ventLogin.btnEntrar) {
			login();
		}
		
		if(e.getSource() == ventLogin.btnSalir) {
			System.exit(0);
		}
	}
	
	private void login() {
		String nombre = ventLogin.txtNombre.getText().trim();
		String contrasena = new String (ventLogin.txtContrasena.getPassword()).trim();
		
		if(nombre.isEmpty() || contrasena.isEmpty()) {
			ventLogin.txtFeedback.setText("No has rellenado los campos, por favor introduce a info");
			return;
		}
		
		ArrayList<Persona> usuarios = pacientdao.getAllUsuarios();
		Persona encontrado = null;
		
		for(Persona p : usuarios) {
			if(p.getNombre().equalsIgnoreCase(nombre) && p.getContrasena().equals(contrasena)) {
				encontrado = p;
				break;
			}
		}
		
		if(encontrado == null) {
			ventLogin.txtFeedback.setText("Login incorrecto, el paciente y medico no son correctos");
			return;
		}
		
		ventLogin.txtFeedback.setText("Login correcto. \n");
		
		boolean ok = citasdao.insertAllCitas("Citas.txt");
		if(ok) {
			ventLogin.txtFeedback.setText("Txt de citas cargado \n");
		}else {
			ventLogin.txtFeedback.setText("El txt no se ha cargado");
		}
		
		if(encontrado instanceof Medico) {
			VentanaMenuMedico vent = new VentanaMenuMedico(encontrado.getNombre() + " " + encontrado.getContrasena());
			new ControladorMenuMedico(vent, (Medico) encontrado);
			ventLogin.dispose();
		}else if(encontrado instanceof Paciente) {
			VentanaMenuPaciente vent = new VentanaMenuPaciente(encontrado.getNombre() + " " + encontrado.getContrasena());
			new ControladorMenuPaciente(vent, (Paciente) encontrado);
			ventLogin.dispose();
		}
		
		
	}
	

}
