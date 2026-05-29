package dao;

import java.util.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.sql.*;

import model.*;

public class citaDAO {
	
	public ArrayList<Citas> getAllCitas(){
		ArrayList<Citas> lista = new ArrayList<>();
		String sql = "SELECT * FROM citas";
		
		try(Connection con = DbConnection.getConnection();
			Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)){
			
			while(rs.next()) {
				lista.add (new Citas(
						rs.getInt("id"),
						rs.getInt("paciente_id"),
						rs.getInt("medico_id"),
						rs.getString("fecha"),
						rs.getInt("hora")
						));	
			}
						
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
		}
		
		return lista;
			
	}
	
	public ArrayList<Citas> getCitasbyId (int id){
		ArrayList<Citas> lista = new ArrayList<Citas>();
		String sql = "SELECT * FROM citas WHERE id=?";
		
		try(Connection con = DbConnection.getConnection();  
			PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Citas c = new Citas(); 
				c.setId(rs.getInt("id"));
				c.setPaciente_id(rs.getInt("paciente_id"));
				c.setMedico_id(rs.getInt("medico_id"));
				c.setFecha(rs.getString("fecha"));
				c.setHora(rs.getInt("hora"));
				lista.add(c);	
			}
			
			
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
		}
		return lista;
	}
	
	public boolean addCitas (Citas c) {
		String sql = "INSERT INTO citas (paciente_id, medico_id, fecha, hora) VALUES (?, ?, ?, ?);";
		
		try (Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1, c.getPaciente_id());
			ps.setInt(2, c.getMedico_id());
			ps.setString(3, c.getFecha());
			ps.setInt(4, c.getHora());	
			
			return ps.executeUpdate() > 0;
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
			return false;
		}

	}
	
	public boolean insertAllCitas(String ruta) {
		try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
			String linea;
			br.readLine();
			
			while((linea = br.readLine()) != null) {
				if(linea.trim().isEmpty()) continue;
				
				String [] partes = linea.split(",");
				if(partes.length < 4) continue;
				
				int paciente_id = Integer.parseInt(partes[0].trim());
				int medico_id = Integer.parseInt(partes[1].trim());
				String fecha = partes[2].trim();
				int hora = Integer.parseInt(partes[3].trim());
				
				addCitas(new Citas(0, paciente_id, medico_id, fecha, hora));	
			}
			
			return true;

		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
			return false;
		}
				
	}
	
	public boolean exportarCitas(String ruta) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))){
			bw.write("id_paciente, id_medico, fecha, hora");
			bw.newLine();
			
			ArrayList<Citas> citas = getAllCitas();
			for(Citas c : citas) {
				bw.write(c.getId() + "," + c.getPaciente_id()+ "," + c.getMedico_id()+ "," + c.getFecha() + "," + c.getHora());
				bw.newLine();
			}	
			return true;
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
			return false;
		}
	}
	
	public boolean deleteAllCitas() {
		String sql = "DELETE FROM citas";
		try (Connection con = DbConnection.getConnection();
			Statement st = con.createStatement()){	
			st.executeUpdate(sql);
			return true;
		}catch (Exception e) {
			return false;
		}
			
	}
	
	public boolean actualizarCitas(Citas c) {
		String sql = "UPDATE citas SET paciente_id= ?,medico_id= ?,fecha= ?,hora= ? WHERE id = ?;";
		try(Connection con = DbConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, c.getPaciente_id());
			ps.setInt(2, c.getMedico_id());
			ps.setString(3, c.getFecha());
			ps.setInt(4, c.getHora());
			ps.setInt(5, c.getId());		
			
			return ps.executeUpdate() > 0;
		}catch (Exception e) {
			return false;
		}
		
	}
	
	public ArrayList<Citas> getCitasbyPaciente (int paciente_id){
		ArrayList<Citas> lista = new ArrayList<Citas>();
		String sql = "SELECT * FROM citas WHERE paciente_id = ?";
		
		try(Connection con = DbConnection.getConnection();  
			PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, paciente_id);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Citas c = new Citas(); 
				c.setId(rs.getInt("id"));
				c.setPaciente_id(rs.getInt("paciente_id"));
				c.setMedico_id(rs.getInt("medico_id"));
				c.setFecha(rs.getString("fecha"));
				c.setHora(rs.getInt("hora"));
				lista.add(c);	
			}	
			
		}catch (Exception e) {
			System.err.println("Error a la hora de llamar al SQL: " +e.getMessage());
		}
		return lista;
	}
	
}
