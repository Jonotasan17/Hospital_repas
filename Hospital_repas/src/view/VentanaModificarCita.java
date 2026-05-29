package view;

import javax.swing.*;
import java.awt.*;

public class VentanaModificarCita extends JFrame {

	public JLabel lblId = new JLabel("ID Cita:");
	public JLabel lblPaciente = new JLabel("Paciente:");
	public JLabel lblFecha = new JLabel("Día:");
	public JLabel lblHora = new JLabel("Hora:");

	public JTextField txtId = new JTextField(15);
	public JComboBox<String> cmbPacientes = new JComboBox<>();
	public JComboBox<String> cmbFecha = new JComboBox<>(
			new String[] { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes" });
	public JComboBox<Integer> cmbHora = new JComboBox<>(
			new Integer[] { 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 });

	public JButton btnModificar = new JButton("Modificar");
	public JButton btnVolver = new JButton("Volver");

	public JTextArea txtFeedback = new JTextArea(6, 30);

	public VentanaModificarCita() {
		setTitle("Modificar Cita");
		setSize(420, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0; panel.add(lblId, gbc);
		gbc.gridx = 1; txtId.setEditable(false); panel.add(txtId, gbc);

		gbc.gridx = 0; gbc.gridy = 1; panel.add(lblPaciente, gbc);
		gbc.gridx = 1; panel.add(cmbPacientes, gbc);

		gbc.gridx = 0; gbc.gridy = 2; panel.add(lblFecha, gbc);
		gbc.gridx = 1; panel.add(cmbFecha, gbc);

		gbc.gridx = 0; gbc.gridy = 3; panel.add(lblHora, gbc);
		gbc.gridx = 1; panel.add(cmbHora, gbc);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		Dimension tamBoton = new Dimension(120, 25);
		btnModificar.setPreferredSize(tamBoton);
		btnVolver.setPreferredSize(tamBoton);
		panelBotones.add(btnModificar);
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
