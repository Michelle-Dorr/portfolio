package cibertec;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ConsultarRefrigeradora extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtPrecio;
	private JTextField txtAncho;
	private JTextField txtAlto;
	private JTextField txtFondo;
	private JComboBox<String> cmbModelo;
	
	String modelo;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConsultarRefrigeradora dialog = new ConsultarRefrigeradora();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConsultarRefrigeradora() {
		mostrarDatos(); 
		setTitle("Contultar refrigeradora");
		setBounds(100, 100, 450, 211);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBounds(310, 11, 116, 74);
			contentPanel.add(buttonPane);
			buttonPane.setLayout(null);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						dispose();
					}
				});
				cancelButton.setBounds(10, 9, 95, 23);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}

		JLabel lblNewLabel = new JLabel("Modelo ");
		lblNewLabel.setBounds(25, 11, 96, 20);
		contentPanel.add(lblNewLabel);

		JLabel lblPrecio = new JLabel("Precio (S/)");
		lblPrecio.setBounds(25, 42, 96, 20);
		contentPanel.add(lblPrecio);

		JLabel lblAltocm = new JLabel("Ancho (cm)");
		lblAltocm.setBounds(25, 73, 96, 20);
		contentPanel.add(lblAltocm);

		JLabel lblAltocm_2 = new JLabel("Alto (cm)");
		lblAltocm_2.setBounds(25, 104, 96, 20);
		contentPanel.add(lblAltocm_2);

		JLabel lblAltocm_2_1 = new JLabel("Fondo (cm)");
		lblAltocm_2_1.setBounds(25, 135, 96, 20);
		contentPanel.add(lblAltocm_2_1);

		txtPrecio = new JTextField();
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(131, 42, 146, 20);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);

		txtAncho = new JTextField();
		txtAncho.setEditable(false);
		txtAncho.setColumns(10);
		txtAncho.setBounds(131, 73, 146, 20);
		contentPanel.add(txtAncho);

		txtAlto = new JTextField();
		txtAlto.setEditable(false);
		txtAlto.setColumns(10);
		txtAlto.setBounds(131, 104, 146, 20);
		contentPanel.add(txtAlto);

		txtFondo = new JTextField();
		txtFondo.setEditable(false);
		txtFondo.setColumns(10);
		txtFondo.setBounds(131, 135, 146, 20);
		contentPanel.add(txtFondo);

		cmbModelo = new JComboBox<String>();
		cmbModelo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarDatos(); // <--- Llamada aquí
			}
		});

		cmbModelo.setModel(new DefaultComboBoxModel<String>(new String[] { "LG LTCS20020W", "Samsung RB195ACRS",
				"Whirlpool WRT318FZDM", "Bosch B36BT930NS", "LG LSXS26366S" }));
		cmbModelo.setBounds(131, 11, 146, 20);
		contentPanel.add(cmbModelo);

		mostrarDatos(); // <--- Para que cargue el primer modelo apenas abra
	}

	// METODOS
	public void mostrarDatos() {
	    // Si el combo no existe todavía, salimos sin hacer nada (evita el error)
	    if (cmbModelo == null) return; 

	    int id = cmbModelo.getSelectedIndex() + 1;
	    
	    try {
	        ConfiguracionDAO dao = new ConfiguracionDAO();
	        java.sql.ResultSet rs = dao.obtenerConfiguracion(id);

	        if (rs != null && rs.next()) {
	            txtPrecio.setText(String.format("%.2f", rs.getDouble("precio")));
	            txtAncho.setText(String.format("%.1f", rs.getDouble("ancho")));
	            txtAlto.setText(String.format("%.1f", rs.getDouble("alto")));
	            txtFondo.setText(String.format("%.1f", rs.getDouble("fondo")));
	            
	            // Cerramos conexión de forma segura
	            rs.getStatement().getConnection().close();
	        }
	    } catch (Exception ex) {
	        // En lugar de imprimir el error feo, usamos tus valores estáticos como respaldo
	        cargarValoresEstaticos(cmbModelo.getSelectedIndex());
	    }
	}

		void cargarDatosDesdeDB(int idModelo) {
			try (Connection con = Conexion.conectar()) {
				String sql = "SELECT precio, ancho, alto, fondo FROM configuracion WHERE id = ?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, idModelo);
				ResultSet rs = ps.executeQuery();

				if (rs.next()) {
					// Asignar los valores de la DB a los campos de texto
					txtPrecio.setText(String.format("%.2f", rs.getDouble("precio")));
					txtAncho.setText(String.format("%.2f", rs.getDouble("ancho")));
					txtAlto.setText(String.format("%.2f", rs.getDouble("alto")));
					txtFondo.setText(String.format("%.2f", rs.getDouble("fondo")));
				}
			} catch (Exception e) {
				System.out.println("Error al consultar: " + e.getMessage());
			}
		}
		private void cargarValoresEstaticos(int indice) {
		    // Aquí usamos los valores que tú definiste como 'public static'
		    // Ejemplo para el modelo 0:
		    if (indice == 0) {
		        txtPrecio.setText("949.00");
		        txtAncho.setText("60.0");
		        txtAlto.setText("91.0");
		        txtFondo.setText("58.6");
		        } else if (indice == 1) {
		        	txtPrecio.setText("1089.00");
		        	txtAncho.setText("80.0");
		        	txtAlto.setText("94.0");
		        	txtFondo.setText("67.5");
		        	} else if (indice == 2) {
		        		txtPrecio.setText("850.00");
		        		txtAncho.setText("60.0");
		        		txtAlto.setText("90.0");
		        		txtFondo.setText("50.0");
		        	} else if (indice == 3) {
		        		txtPrecio.setText("629.00");
		        		txtAncho.setText("61.6");
		        		txtAlto.setText("95.0");
		        		txtFondo.setText("51.5");
		        	} else if (indice == 4) {
		        		txtPrecio.setText("849.00");
		        		txtAncho.setText("75.4");
		        		txtAlto.setText("94.5");
		        		txtFondo.setText("66.0");
		    }
		}
}
