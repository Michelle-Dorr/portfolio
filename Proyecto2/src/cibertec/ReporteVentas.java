package cibertec;

import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ReporteVentas extends JDialog {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable table;
    private DefaultTableModel model;

    public ReporteVentas() {
        setTitle("Reporte de Ventas");
        setBounds(100, 100, 600, 400);
        getContentPane().setLayout(new BorderLayout());

        // Configuración de la Tabla
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Modelo");
        model.addColumn("Precio");
        model.addColumn("Cant.");
        model.addColumn("Importe");
        model.addColumn("Fecha");
        
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Botón para cargar datos
        JButton btnCargar = new JButton("Actualizar Datos");
        btnCargar.addActionListener(e -> cargarDatos());
        getContentPane().add(btnCargar, BorderLayout.SOUTH);
        
        cargarDatos(); // Carga al abrir
    }

    private void cargarDatos() {
        model.setRowCount(0); // Limpiar tabla
        try {
            Connection con = Conexion.conectar();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ventas");

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id"),
                    rs.getString("modelo"),
                    String.format("%.2f", rs.getDouble("precio")),
                    rs.getInt("cantidad"),
                    rs.getDouble("importe_pagar"),
                    rs.getString("fecha")
                };
                model.addRow(fila);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}