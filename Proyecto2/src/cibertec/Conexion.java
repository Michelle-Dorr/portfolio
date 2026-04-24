package cibertec;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conexion {

	private static String url = "jdbc:sqlite:ventas.db";

	public static Connection conectar() {
		Connection con = null;
		try {
			Class.forName("org.sqlite.JDBC");
			con = DriverManager.getConnection(url);

			// 1. Primero creamos el "Statement"
			Statement stmt = con.createStatement();

			// 3. Creamos la tabla de Ventas
			String sqlVentas = "CREATE TABLE IF NOT EXISTS ventas ("
					+ "id INTEGER PRIMARY KEY AUTOINCREMENT, modelo TEXT, precio REAL, "
					+ "cantidad INTEGER, importe_pagar REAL, fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
			stmt.execute(sqlVentas);

			// 4. Creamos la tabla de Configuración correcta
			String sqlConfig = "CREATE TABLE IF NOT EXISTS configuracion ("
					+ "id INTEGER PRIMARY KEY, precio REAL, ancho REAL, alto REAL, fondo REAL)";
			stmt.execute(sqlConfig);
			java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM configuracion");
			if (rs.next() && rs.getInt(1) == 0) {
				
				stmt.execute(
						"INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (1, 949.00, 58.6, 60.0, 91.0)");
				stmt.execute(
						"INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (2, 1089.00, 80.0, 94.0, 67.5)");
				stmt.execute(
						"INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (3, 850.00, 60.0, 90.0, 50.0)");
				stmt.execute(
						"INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (4, 629.00, 61.6, 95.0, 51.5)");
				stmt.execute(
						"INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (5, 849.00, 75.4, 94.5, 66.0)");
			}

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		return con;
	}
}
