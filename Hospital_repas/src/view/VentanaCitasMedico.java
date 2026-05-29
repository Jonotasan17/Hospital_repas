package view;

import javax.swing.*;
import java.awt.*;

public class VentanaCitasMedico extends JFrame {

	public JTable tabla = new JTable();
	public JButton btnModificar = new JButton("Modificar");
	public JButton btnVolver = new JButton("Volver");
	public JTextArea txtFeedback = new JTextArea(4, 30);

	public VentanaCitasMedico() {
		setTitle("Modificar Citas");
		setSize(600, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));

		tabla.setFillsViewportHeight(true);
		JScrollPane scrollTabla = new JScrollPane(tabla);
		add(scrollTabla, BorderLayout.CENTER);

		JPanel panelSur = new JPanel(new BorderLayout(5, 5));

		txtFeedback.setEditable(false);
		JScrollPane scrollFeedback = new JScrollPane(txtFeedback);
		panelSur.add(scrollFeedback, BorderLayout.CENTER);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		Dimension tamBoton = new Dimension(120, 25);
		btnModificar.setPreferredSize(tamBoton);
		btnVolver.setPreferredSize(tamBoton);
		panelBotones.add(btnModificar);
		panelBotones.add(btnVolver);
		panelSur.add(panelBotones, BorderLayout.SOUTH);

		add(panelSur, BorderLayout.SOUTH);

		setVisible(true);
	}
}
