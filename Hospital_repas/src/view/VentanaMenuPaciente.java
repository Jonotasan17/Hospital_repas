package view;

import javax.swing.*;
import java.awt.*;

public class VentanaMenuPaciente extends JFrame {

	public JButton btnVerCitas = new JButton("1 - Ver mis citas");
	public JButton btnExportar = new JButton("2 - Exportar citas a TXT");
	public JButton btnSalir = new JButton("3 - Salir");

	public VentanaMenuPaciente(String nombrePaciente) {
		setTitle("Menú Paciente - " + nombrePaciente);
		setSize(260, 220);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));

		JPanel panelBotones = new JPanel(new GridLayout(3, 1, 10, 10));
		JButton[] botones = { btnVerCitas, btnExportar, btnSalir };
		Dimension tamBoton = new Dimension(220, 30);
		Color[] colores = {
				new Color(135, 206, 250),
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
