package cibertec;

import java.awt.BorderLayout;

import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class GuiUsers extends JDialog {

	private static final long serialVersionUID = 1L;
	
	// La tabla debe ser pública para que podamos llenarla desde la otra ventana
	public JTable table;
	private JScrollPane scrollPane;

	public GuiUsers() {
		setTitle("Usuarios Registrados");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());

		// 1. Creamos el scrollPane (importante para ver los encabezados)
		scrollPane = new JScrollPane();
		getContentPane().add(scrollPane, BorderLayout.CENTER);

		// 2. Creamos la tabla
		table = new JTable();
		scrollPane.setViewportView(table);
		
		// 3. Centrar la ventana
		setLocationRelativeTo(null);
	}
}
