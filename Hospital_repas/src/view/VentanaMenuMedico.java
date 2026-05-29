package view;

import javax.swing.*;
import java.awt.*;

public class VentanaMenuMedico extends JFrame {

	public JButton btnAnyadirPaciente = new JButton("1 - Añadir paciente");
	public JButton btnAnyadirCita = new JButton("2 - Añadir cita");
	public JButton btnModificarCita = new JButton("3 - Modificar cita");
	public JButton btnExportar = new JButton("4 - Exportar citas a TXT");
	public JButton btnSalir = new JButton("5 - Salir");

	public VentanaMenuMedico(String nombreMedico) {
		setTitle("Menú Médico - " + nombreMedico);
		setSize(260, 290);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));

		JPanel panelBotones = new JPanel(new GridLayout(5, 1, 10, 10));
		JButton[] botones = { btnAnyadirPaciente, btnAnyadirCita, btnModificarCita, btnExportar, btnSalir };
		Dimension tamBoton = new Dimension(220, 30);
		Color[] colores = {
				new Color(135, 206, 250),
				new Color(255, 182, 193),
				new Color(144, 238, 144),
				new Color(255, 255, 102),
				new Color(255, 160, 122)
		};

		for (int i = 0; i < botones.length; i++) {
			JButton b = botones[i];
			b.setPreferredSize(tamBoton);
			b.setBackground(colores[i]);
			b.setOpaque(true);
			panelBotones.add(b);
		}

		JPanel panelContenedor = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelContenedor.add(panelBotones);
		add(panelContenedor, BorderLayout.CENTER);

		setVisible(true);
	}
}
