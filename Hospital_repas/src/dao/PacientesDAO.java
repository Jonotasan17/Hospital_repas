package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

import model.*;

public class PacientesDAO {
	
	public ArrayList<Persona> getAllUsuarios(){
		ArrayList<Persona> lista = new ArrayList<>();
		String sql = "SELECT * FROM usuarios";
		
		System.out.println("Entra");
		
		try (Connection con = DbConnection.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql)){
			
			while(rs.next()) {
				int id = rs.getInt("id");
				String nombre= rs.getString("nombre") ;
				String apellido= rs.getString("apellido");
				String email= rs.getString("email");
				String contrasena= rs.getString("contrasena");
				int rol= rs.getInt("rol");
				String medico = rs.getString("medico");
				
				if(rol == 1) {
					lista.add(new Medico(id, nombre, apellido, email, contrasena));
				}else {
					lista.add(new Paciente(id, nombre, apellido, email, contrasena, medico));
				}
			}
			
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
		}		
		return lista;
	}
	
	public boolean addPaciente (Paciente p) {
		String sql = "INSERT INTO usuarios (nombre, apellido, email, contrasena, rol, medico) VALUES (?, ?, ?, ?, 0, ?)";
		
		try (Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, p.getNombre());
			ps.setString(2, p.getApellido());
			ps.setString(3, p.getEmail());
			ps.setString(4, p.getContrasena());
			ps.setString(5, p.getMedico());
			
			return ps.executeUpdate() > 0;
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
			return false;
		}
		
		
		
		
	}

}
