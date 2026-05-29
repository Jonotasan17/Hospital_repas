package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.citaDAO;
import model.Medico;
import view.VentanaAnyadirCita;
import view.VentanaAnyadirPaciente;
import view.VentanaCitasMedico;
import view.VentanaMenuMedico;

public class ControladorMenuMedico implements ActionListener{
	
	private VentanaMenuMedico vent;
	private Medico medic;
	private citaDAO citadao;
	
	public ControladorMenuMedico(VentanaMenuMedico vent, Medico medic) {
		super();
		this.vent = vent;
		this.medic = medic;
		this.citadao = new citaDAO();
		
		this.vent.btnAnyadirCita.addActionListener(this);
		this.vent.btnAnyadirPaciente.addActionListener(this);
		this.vent.btnExportar.addActionListener(this);
		this.vent.btnModificarCita.addActionListener(this);
		this.vent.btnSalir.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == vent.btnAnyadirPaciente) {
			VentanaAnyadirPaciente ventPac = new VentanaAnyadirPaciente();
			new ControladorAnyadirPaciente(ventPac, medic);
			
		}
		
		if(e.getSource() == vent.btnAnyadirCita) {
			VentanaAnyadirCita ventCit = new VentanaAnyadirCita();
			new ControladorAnyadirCita(ventCit, medic);
		}
		
		
		if(e.getSource() == vent.btnExportar) {
			boolean ok = citadao.exportarCitas("citas_exportar.txt");
			if(ok) {
				JOptionPane.showMessageDialog(vent, "Las citas han sido exportadas correctamente");
			}else {
				JOptionPane.showMessageDialog(vent, "Las citas no han podido ser exportadas correctamente");
			}
		}
		
		if(e.getSource() == vent.btnSalir) {
			boolean ok = citadao.deleteAllCitas();
			if(ok) {
				JOptionPane.showMessageDialog(vent, "Todas las citas han sido eliminadas");
			}else {
				JOptionPane.showMessageDialog(vent, "Las citas no se han eliminado");
			}
			
			System.exit(0);
		}
		
		
	}

	
	
}
