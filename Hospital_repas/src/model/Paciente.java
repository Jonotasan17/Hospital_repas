package model;

public final class Paciente extends Persona {

	private String medico;

	public Paciente() {
		super();
	}

	public Paciente(int id, String nombre, String apellido, String email, String contrasena,
			String medico) {
		super(id, nombre, apellido, email, contrasena, 0);
		this.medico = medico;
	}

	public String getMedico() {
		return medico;
	}

	public void setMedico(String medico) {
		this.medico = medico;
	}

	@Override
	public String toString() {
		return "Paciente [medico*" + medico + ", id*" + id + ", nombre*" + nombre + ", apellido*" + apellido
				+ ", email*" + email + ", contrasena*" + contrasena + ", rol*" + rol + "]";
	}
	
	
	
}
