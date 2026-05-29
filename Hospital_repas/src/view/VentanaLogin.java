package view;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {

	public JLabel lblNombre = new JLabel("Nombre:");
	public JLabel lblContrasena = new JLabel("Contraseña:");

	public JTextField txtNombre = new JTextField(15);
	public JPasswordField txtContrasena = new JPasswordField(15);

	public JButton btnEntrar = new JButton("Entrar");
	public JButton btnSalir = new JButton("Salir");

	public JTextArea txtFeedback = new JTextArea(5, 25);

	public VentanaLogin() {
		setTitle("Login Hospital");
		setSize(400, 320);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0; panel.add(lblNombre, gbc);
		gbc.gridx = 1; panel.add(txtNombre, gbc);

		gbc.gridx = 0; gbc.gridy = 1; panel.add(lblContrasena, gbc);
		gbc.gridx = 1; panel.add(txtContrasena, gbc);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		Dimension tamBoton = new Dimension(100, 25);
		btnEntrar.setPreferredSize(tamBoton);
		btnSalir.setPreferredSize(tamBoton);
		btnEntrar.setBackground(new Color(144, 238, 144));
		btnSalir.setBackground(new Color(255, 160, 122));
		btnEntrar.setOpaque(true);
		btnSalir.setOpaque(true);
		panelBotones.add(btnEntrar);
		panelBotones.add(btnSalir);

		gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
		panel.add(panelBotones, gbc);

		gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1.0; gbc.weighty = 1.0;
		txtFeedback.setEditable(false);
		JScrollPane scroll = new JScrollPane(txtFeedback);
		panel.add(scroll, gbc);

		add(panel);
		setVisible(true);
	}
}
