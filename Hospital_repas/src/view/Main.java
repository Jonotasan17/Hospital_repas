package view;

import control.ControladorPrincipal;

public class Main {

	public static void main(String[] args) {
		VentanaLogin vista = new VentanaLogin();
		new ControladorPrincipal(vista);
	}
}
