package cibertec;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VentaDAO {
    
    // Método para GUARDAR una venta (Lógica que estaba en tu botón)
    public void registrarVenta(String mod, double pre, int can, double impPag) throws Exception {
        String sql = "INSERT INTO ventas (modelo, precio, cantidad, importe_pagar) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mod);
            ps.setDouble(2, pre);
            ps.setInt(3, can);
            ps.setDouble(4, impPag);
            ps.executeUpdate();
        }
    }

    // Método para recuperar el total de ventas (Para el contador)
    public int obtenerTotalVentas() {
        try (Connection con = Conexion.conectar();
             ResultSet rs = con.createStatement().executeQuery("SELECT COUNT(*) as total FROM ventas")) {
            if (rs.next()) return rs.getInt("total");
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }
}
