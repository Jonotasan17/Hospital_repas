package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import dao.citaDAO;
import model.Paciente;
import view.VentanaMenuPaciente;
import view.VentanaVerCitas;

import javax.swing.JOptionPane;


public class ControladorMenuPaciente implements ActionListener {

	private VentanaMenuPaciente vista;
	private Paciente pacient;
	private citaDAO dao;
	
	
	public ControladorMenuPaciente(VentanaMenuPaciente vista, Paciente pacient) {
		this.vista = vista;
		this.pacient = pacient;
		this.dao = new citaDAO();
		
		this.vista.btnVerCitas.addActionListener(this);
		this.vista.btnExportar.addActionListener(this);
		this.vista.btnSalir.addActionListener(this);
	}

	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == vista.btnVerCitas) {
			VentanaVerCitas ventVer = new VentanaVerCitas();
			new ControladorVerCitas(ventVer, 0);
		}
		
		if(e.getSource() == vista.btnExportar) {
			boolean ok = dao.exportarCitas("citas_exportar.txt");
			if(ok) {
				JOptionPane.showMessageDialog(vista, "Las citas han sido exportadas correctamente");
			}else {
				JOptionPane.showMessageDialog(vista, "Las citas no han podido ser exportadas correctamente");
			}
		}
		
		if(e.getSource() == vista.btnSalir) {
			boolean ok = dao.deleteAllCitas();
			if(ok) {
				JOptionPane.showMessageDialog(vista, "Todas las citas han sido eliminadas");
			}else {
				JOptionPane.showMessageDialog(vista, "Las citas no se han eliminado");
			}		
			System.exit(0);
		}
		
		
	}

}
