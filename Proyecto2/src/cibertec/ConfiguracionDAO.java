package cibertec;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConfiguracionDAO {

    // Método para ACTUALIZAR
    public void actualizar(int id, double pre, double anc, double alt, double fon) throws Exception {
        String sql = "REPLACE INTO configuracion (id, precio, ancho, alto, fondo) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar(); 
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setDouble(2, pre);
            ps.setDouble(3, anc);
            ps.setDouble(4, alt);
            ps.setDouble(5, fon);
            ps.executeUpdate();
        }
    }

    // Método para OBTENER (Este es el que te falta para quitar el error de la imagen)
    public ResultSet obtenerConfiguracion(int id) throws Exception {
        String sql = "SELECT precio, ancho, alto, fondo FROM configuracion WHERE id = ?";
        Connection con = Conexion.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeQuery();
    }
    public ResultSet listarTodo() throws Exception {
        String sql = "SELECT * FROM configuracion ORDER BY id ASC";
        Connection con = Conexion.conectar();
        return con.createStatement().executeQuery(sql);
    }
}

