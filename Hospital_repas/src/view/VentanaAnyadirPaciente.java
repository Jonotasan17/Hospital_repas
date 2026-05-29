package view;

import javax.swing.*;
import java.awt.*;

public class VentanaAnyadirPaciente extends JFrame {

	public JLabel lblNombre = new JLabel("Nombre:");
	public JLabel lblApellido = new JLabel("Apellido:");
	public JLabel lblEmail = new JLabel("Email:");
	public JLabel lblContrasena = new JLabel("Contraseña:");

	public JTextField txtNombre = new JTextField(15);
	public JTextField txtApellido = new JTextField(15);
	public JTextField txtEmail = new JTextField(15);
	public JTextField txtContrasena = new JTextField(15);

	public JButton btnAnyadir = new JButton("Añadir");
	public JButton btnVolver = new JButton("Volver");

	public JTextArea txtFeedback = new JTextArea(6, 30);

	public VentanaAnyadirPaciente() {
		setTitle("Añadir Paciente");
		setSize(400, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0; panel.add(lblNombre, gbc);
		gbc.gridx = 1; panel.add(txtNombre, gbc);

		gbc.gridx = 0; gbc.gridy = 1; panel.add(lblApellido, gbc);
		gbc.gridx = 1; panel.add(txtApellido, gbc);

		gbc.gridx = 0; gbc.gridy = 2; panel.add(lblEmail, gbc);
		gbc.gridx = 1; panel.add(txtEmail, gbc);

		gbc.gridx = 0; gbc.gridy = 3; panel.add(lblContrasena, gbc);
		gbc.gridx = 1; panel.add(txtContrasena, gbc);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		Dimension tamBoton = new Dimension(120, 25);
		btnAnyadir.setPreferredSize(tamBoton);
		btnVolver.setPreferredSize(tamBoton);
		panelBotones.add(btnAnyadir);
		panelBotones.add(btnVolver);

		gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
		panel.add(panelBotones, gbc);

		gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1.0; gbc.weighty = 1.0;
		txtFeedback.setEditable(false);
		JScrollPane scroll = new JScrollPane(txtFeedback);
		panel.add(scroll, gbc);

		add(panel);
		setVisible(true);
	}
}
