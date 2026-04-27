package cibertec;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.table.DefaultTableModel;

public class Conexion {

	private static String url = "jdbc:sqlite:ventas.db";

	public static Connection conectar() {
		Connection con = null;
		try {
			Class.forName("org.sqlite.JDBC");
			con = DriverManager.getConnection(url);

			Statement stmt = con.createStatement();

			// 1. Tabla de Ventas
			String sqlVentas = "CREATE TABLE IF NOT EXISTS ventas ("
					+ "id INTEGER PRIMARY KEY AUTOINCREMENT, modelo TEXT, precio REAL, "
					+ "cantidad INTEGER, importe_pagar REAL, fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
			stmt.execute(sqlVentas);

			// 2. Tabla de Configuración
			String sqlConfig = "CREATE TABLE IF NOT EXISTS configuracion ("
					+ "id INTEGER PRIMARY KEY, precio REAL, ancho REAL, alto REAL, fondo REAL)";
			stmt.execute(sqlConfig);
			
			ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM configuracion");
			if (rs.next() && rs.getInt(1) == 0) {
				stmt.execute("INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (1, 949.00, 58.6, 60.0, 91.0)");
				stmt.execute("INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (2, 1089.00, 80.0, 94.0, 67.5)");
				stmt.execute("INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (3, 850.00, 60.0, 90.0, 50.0)");
				stmt.execute("INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (4, 629.00, 61.6, 95.0, 51.5)");
				stmt.execute("INSERT INTO configuracion (id, precio, ancho, alto, fondo) VALUES (5, 849.00, 75.4, 94.5, 66.0)");
			}

			// 3. Tabla de Usuarios
			String sqlUsers = "CREATE TABLE IF NOT EXISTS usuarios (" 
					+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
					+ "username TEXT UNIQUE NOT NULL, " 
					+ "password TEXT NOT NULL, "
					+ "rol TEXT NOT NULL)";
			stmt.execute(sqlUsers);

		} catch (Exception e) {
			System.out.println("Error en conectar(): " + e.getMessage());
		}
		return con;
	}

	public boolean registrarUsuario(String user, String pass, String rol) {
		String sql = "INSERT INTO usuarios (username, password, rol) VALUES (?, ?, ?)";
		try (Connection con = conectar(); 
			 PreparedStatement pstmt = con.prepareStatement(sql)) {
			pstmt.setString(1, user);
			pstmt.setString(2, pass);
			pstmt.setString(3, rol);
			pstmt.executeUpdate();
			return true;
		} catch (Exception e) {
			System.out.println("Usuario ya existente: " + e.getMessage());
			return false;
		}
	}
	
	// CORREGIDO: "string" debe ser "String" con S mayúscula
	public String validarLogin(String user, String pass) {
		String sql = "SELECT rol FROM usuarios WHERE username = ? AND password = ?";
		try (Connection con = conectar(); 
			 PreparedStatement pstmt = con.prepareStatement(sql)) {
			pstmt.setString(1, user);
			pstmt.setString(2, pass);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getString("rol");
			}
		} catch (Exception e) {
			System.out.println("Error al validar registro: " + e.getMessage());
		}
		return null;
	}
	
	public DefaultTableModel obtenerTablaUsuarios() {
	    DefaultTableModel modelo = new DefaultTableModel();
	    modelo.addColumn("ID");
	    modelo.addColumn("Usuario");
	    modelo.addColumn("Rol");
	    // No solemos mostrar la contraseña por seguridad, pero si quieres puedes añadirla

	    String sql = "SELECT id, username, rol FROM usuarios";
	    try (Connection con = conectar(); 
	         Statement stmt = con.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {
	        
	        while (rs.next()) {
	            Object[] fila = { rs.getInt("id"), rs.getString("username"), rs.getString("rol") };
	            modelo.addRow(fila);
	        }
	    } catch (Exception e) {
	        System.out.println("Error al listar usuarios: " + e.getMessage());
	    }
	    return modelo;
	}

}
