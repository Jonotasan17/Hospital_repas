package model;

public class Medico extends Persona {

	public Medico() {
		super();
	}

	public Medico(int id, String nombre, String apellido, String email, String contrasena) {
		super(id, nombre, apellido, email, contrasena, 1);
	}

	@Override
	public String toString() {
		return "Medico [id*" + id + ", nombre*" + nombre + ", apellido*" + apellido + ", email*" + email
				+ ", contrasena*" + contrasena + ", rol*" + rol + "]";
	}
	
	

}
