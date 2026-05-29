package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/hospital";
	private static final String USER = "root";
	private static final String PASS = "";

	public static Connection getConnection() throws SQLException {
		Connection con = null;
		try {
			con = DriverManager.getConnection(URL, USER, PASS);
			System.out.println("Conectado a la base de datos.");
		} catch (SQLException e) {
			System.err.println("Error durante la conexión a la base de datos: " + e.getMessage());
		}
		return con;
	}
}
