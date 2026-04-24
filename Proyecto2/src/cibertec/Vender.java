package cibertec;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Vender extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JComboBox<String> cmbModelo;
	JButton okButton;
	JTextArea txtS;

	// Variables globales de Configuración (con valores por defecto)
	// Porcentajes de descuento
	public static double porcentaje1 = 7.5;
	public static double porcentaje2 = 10.0;
	public static double porcentaje3 = 12.5;
	public static double porcentaje4 = 15.0;
	
	// Obsequios
	public static String obsequio1 = "Cafetera";
	public static String obsequio2 = "Licuadora";
	public static String obsequio3 = "Extractor";

	public static int contadorVentas = 0;
	public static double importeTotalAcumulado = 0;
	public static double cuotaDiaria = 50000.0; // Un valor de ejemplo para la cuota

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Vender dialog = new Vender();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Vender() {
		setModal(true); // <--- ESTO bloquea las otras ventanas
		mostrarDatos(); // <--- Para que cargue el primer modelo apenas abra
		setTitle("Vender");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 11, 70, 22);
		contentPanel.add(lblNewLabel);

		JLabel lblPrecios = new JLabel("Precio (S/)");
		lblPrecios.setBounds(10, 44, 70, 22);
		contentPanel.add(lblPrecios);

		JLabel lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(10, 77, 70, 22);
		contentPanel.add(lblCantidad);

		txtPrecio = new JTextField();
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(90, 45, 152, 20);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);

		txtCantidad = new JTextField();
		txtCantidad.setColumns(10);
		txtCantidad.setBounds(90, 78, 152, 20);
		contentPanel.add(txtCantidad);

		cmbModelo = new JComboBox<String>();
		cmbModelo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarDatos(); // <--- Para que cargue el primer modelo apenas abra
				recuperarContador();
			}
		});
		cmbModelo.setModel(new DefaultComboBoxModel<String>(new String[] { "LG LTCS20020W", "Samsung RB195ACRS",
				"Whirlpool WRT318FZDM", "Bosch B36BT930NS", "LG LSXS26366S" }));
		cmbModelo.setBounds(90, 11, 152, 22);
		contentPanel.add(cmbModelo);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBounds(307, 11, 119, 69);
			contentPanel.add(buttonPane);
			buttonPane.setLayout(null);
			{
				okButton = new JButton("Vender");
				okButton.setEnabled(false); // <--- AÑADE ESTA LÍNEA AQUÍ
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						// 1. Lectura y Cálculos (Mantén lo que ya tienes)
						int can = Integer.parseInt(txtCantidad.getText());
						double pre = Double.parseDouble(txtPrecio.getText());
						String mod = cmbModelo.getSelectedItem().toString();

						double impCom = can * pre;
						double impDes = calcularDescuento(impCom, can);
						double impPag = impCom - impDes;
						String obs = determinarObsequio(can);

						// 2. Mostrar Boleta (Mantén tus appends)
						// 2.1. Mostrar en la Boleta (txtS)
						txtS.setText("BOLETA DE VENTA\n\n");
						txtS.append("Modelo\t\t: " + mod + "\n");
						txtS.append("Precio\t\t: S/ " + pf(pre) + "\n");
						txtS.append("Cantidad\t\t: " + can + "\n");
						txtS.append("Importe Compra\t: S/ " + pf(impCom) + "\n");
						txtS.append("Importe Descuento\t: S/ " + pf(impDes) + "\n");
						txtS.append("Importe a Pagar\t: S/ " + pf(impPag) + "\n");
						txtS.append("Obsequio\t\t: " + obs);

						// 3. USO DEL DAO (¡Aquí está la mejora!)
						try {
							VentaDAO dao = new VentaDAO();
							dao.registrarVenta(mod, pre, can, impPag);

							contadorVentas = dao.obtenerTotalVentas(); // Actualiza el contador real
							importeTotalAcumulado += impPag;

							if (contadorVentas % 5 == 0) {
								mostrarAvanceDeVentas();
							}
						} catch (Exception ex) {
							JOptionPane.showMessageDialog(null, "Error al guardar venta: " + ex.getMessage());
						}
					}
				});
				okButton.setBounds(10, 11, 86, 23);
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						dispose();
					}
				});
				cancelButton.setBounds(10, 46, 86, 23);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
				mostrarDatos();
			}
		}

		txtS = new JTextArea();
		txtS.setEditable(false);
		txtS.setBounds(10, 110, 416, 142);
		contentPanel.add(txtS);

		txtCantidad.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
			public void insertUpdate(javax.swing.event.DocumentEvent e) {
				validarBotonVender();
			}

			public void removeUpdate(javax.swing.event.DocumentEvent e) {
				validarBotonVender();
			}

			public void changedUpdate(javax.swing.event.DocumentEvent e) {
				validarBotonVender();
			}
		});
	}

	protected double calcularPreCom(int cantidad, double precio) {
		// METODOS DE CÁLCULO
		return cantidad * precio;
	}

	// METODOS DE APOYO
	public double calcularDescuento(double impCom, int can) {
		if (can >= 1 && can <= 5)
			return impCom * (porcentaje1 / 100.0);
		else if (can >= 6 && can <= 10)
			return impCom * (porcentaje2 / 100.0);
		else if (can >= 11 && can <= 15)
			return impCom * (porcentaje3 / 100.0);
		else
			return impCom * (porcentaje4 / 100.0);
	}

	public String determinarObsequio(int can) {
		if (can == 1)
			return obsequio1;
		else if (can >= 2 && can <= 5)
			return obsequio2;
		else
			return obsequio3;
	}

	public double calcularPrecioFinal(double importeCompra, double descuento) {
		return importeCompra - descuento;
	}

	// METODO
	public void mostrarAvanceDeVentas() {
		double porcentaje = (importeTotalAcumulado / cuotaDiaria) * 100;

		String mensaje = "Venta Nro. " + contadorVentas + "\n" + "Importe total general acumulado : S/. "
				+ String.format("%.2f", importeTotalAcumulado) + "\n" + "Porcentaje de la cuota diaria : "
				+ String.format("%.2f", porcentaje) + "%";

		JOptionPane.showMessageDialog(this, mensaje, "Avance de ventas", JOptionPane.INFORMATION_MESSAGE);
	}

	public String pf(double precio) {
		return String.format("%.2f", precio);
	}

	private void validarBotonVender() {
		try {
			String texto = txtCantidad.getText().trim();

			if (texto.isEmpty()) {
				okButton.setEnabled(false);
				return;
			}
			int cant = Integer.parseInt(texto);
			okButton.setEnabled(cant > 0);
		} catch (NumberFormatException e) {
			okButton.setEnabled(false);
		}
	}

	public void recuperarContador() {
		try {
			java.sql.Connection con = Conexion.conectar();
			java.sql.Statement stmt = con.createStatement();
			// Contamos cuántas filas hay en la tabla ventas
			java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM ventas");

			if (rs.next()) {
				contadorVentas = rs.getInt("total");
			}
			con.close();
		} catch (Exception e) {
			System.out.println("Error al recuperar contador: " + e.getMessage());
		}
	}
	
	public void mostrarDatos() {
	    // Si cmbModelo es null o no tiene selección, salimos para evitar que el programa se cierre
	    if (cmbModelo == null || cmbModelo.getSelectedItem() == null) return;

	    int id = cmbModelo.getSelectedIndex() + 1;
	    try {
	        ConfiguracionDAO dao = new ConfiguracionDAO();
	        java.sql.ResultSet rs = dao.obtenerConfiguracion(id);
	        
	        if (rs != null && rs.next()) {
	            // Solo usa los campos que REALMENTE tienes en tu diseño
	            if (txtPrecio != null) {
	                txtPrecio.setText(String.format("%.2f", rs.getDouble("precio")));
	            }
	        }
	        if (rs != null) rs.getStatement().getConnection().close();
	    } catch (Exception e) {
	        System.out.println("Error al cargar datos iniciales: " + e.getMessage());
	    }
	}
}
