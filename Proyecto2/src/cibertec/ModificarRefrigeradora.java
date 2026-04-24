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
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ModificarRefrigeradora extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtPrecio;
	private JTextField txtAncho;
	private JTextField txtAlto;
	private JTextField txtFondo;
	private JComboBox<String> cmbModelo;

	// Datos mínimos de la primera refrigeradora
	public static String modelo0 = "LG LTCS20020W";
	public static double precio0 = 949.0;
	public static double fondo0 = 58.6;
	public static double ancho0 = 60.0;
	public static double alto0 = 91.0;
	// Datos mínimos de la segunda refrigeradora
	public static String modelo1 = "Samsung RB195ACRS";
	public static double precio1 = 1089.0;
	public static double ancho1 = 80.0;
	public static double alto1 = 94.0;
	public static double fondo1 = 67.5;
	// Datos mínimos de la tercera refrigeradora
	public static String modelo2 = " Whirlpool WRT318FZDM";
	public static double precio2 = 850.0;
	public static double ancho2 = 60.0;
	public static double alto2 = 90.0;
	public static double fondo2 = 50.0;
	// Datos mínimos de la cuarta refrigeradora
	public static String modelo3 = "Bosch B36BT930NS";
	public static double precio3 = 629.0;
	public static double ancho3 = 61.6;
	public static double alto3 = 95.0;
	public static double fondo3 = 51.5;
	// Datos mínimos de la quinta refrigeradora
	public static String modelo4 = "LG LSXS26366S";
	public static double precio4 = 849.0;
	public static double ancho4 = 75.4;
	public static double alto4 = 94.5;
	public static double fondo4 = 66.0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ModificarRefrigeradora dialog = new ModificarRefrigeradora();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ModificarRefrigeradora() {
		setModal(true); // <--- ESTO bloquea las otras ventanas
		setTitle("Modificar refrigeradora");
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
				JButton okButton = new JButton("Guardar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							int modelo = cmbModelo.getSelectedIndex();
							int id = modelo+1;
							// 1. Obtener datos de los campos de texto
							double pre = Double.parseDouble(txtPrecio.getText());
							double anc = Double.parseDouble(txtAncho.getText());
							double alt = Double.parseDouble(txtAlto.getText());
							double fon = Double.parseDouble(txtFondo.getText());

							// 2. USO DEL DAO (Reemplaza todo el bloque try de SQL que tenías)
							ConfiguracionDAO dao = new ConfiguracionDAO();
							dao.actualizar(id, pre, anc, alt, fon);

					        // 3. Actualizar variables locales para que "Consulta" se entere del cambio
					        actualizarVariablesLocales(modelo, pre, anc, alt, fon);

					        // 4. Mensaje y cerrar
					        JOptionPane.showMessageDialog(ModificarRefrigeradora.this, "¡Datos guardados con éxito!");
					        dispose();

					    } catch (NumberFormatException nfe) {
					        JOptionPane.showMessageDialog(ModificarRefrigeradora.this,
					                "Error: Ingrese solo números (use el punto para decimales)");
					    } catch (Exception ex) {
					        JOptionPane.showMessageDialog(ModificarRefrigeradora.this,
					                "Error de BD: " + ex.getMessage());
					        ex.printStackTrace();
					    }
					}
				});
				okButton.setBounds(10, 39, 95, 23);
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
		txtPrecio.setBounds(131, 42, 146, 20);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);

		txtAncho = new JTextField();
		txtAncho.setColumns(10);
		txtAncho.setBounds(131, 73, 146, 20);
		contentPanel.add(txtAncho);

		txtAlto = new JTextField();
		txtAlto.setColumns(10);
		txtAlto.setBounds(131, 104, 146, 20);
		contentPanel.add(txtAlto);

		txtFondo = new JTextField();
		txtFondo.setColumns(10);
		txtFondo.setBounds(131, 135, 146, 20);
		contentPanel.add(txtFondo);

		cmbModelo = new JComboBox<String>();
		cmbModelo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarPreciosDesdeBD();// primero carga los datos del modelo seleccionado desde la base de datos
				mostrarDatos(); // <--- luego actualiza los campos
			}

		});

		cmbModelo.setModel(new DefaultComboBoxModel<String>(new String[] { "LG LTCS20020W", "Samsung RB195ACRS",
				"Whirlpool WRT318FZDM", "Bosch B36BT930NS", "LG LSXS26366S" }));
		cmbModelo.setBounds(131, 11, 146, 20);
		contentPanel.add(cmbModelo);

		cargarPreciosDesdeBD();
		mostrarDatos(); // <--- Para que cargue el primer modelo apenas abra
	}

	// METODOS
	public void mostrarDatos() {

		int modelo = cmbModelo.getSelectedIndex();
		switch (modelo) {
		case 0:
			txtPrecio.setText(String.format("%.2f", precio0));
			txtAncho.setText("" + ancho0);
			txtAlto.setText("" + alto0);
			txtFondo.setText("" + fondo0);
			break;
		case 1:
			txtPrecio.setText(String.format("%.2f", precio1));
			txtAncho.setText("" + ancho1);
			txtAlto.setText("" + alto1);
			txtFondo.setText("" + fondo1);
			break;
		case 2:
			txtPrecio.setText(String.format("%.2f", precio2));
			txtAncho.setText("" + ancho2);
			txtAlto.setText("" + alto2);
			txtFondo.setText("" + fondo2);
			break;
		case 3:
			txtPrecio.setText(String.format("%.2f", precio3));
			txtAncho.setText("" + ancho3);
			txtAlto.setText("" + alto3);
			txtFondo.setText("" + fondo3);
			break;
		case 4:
			txtPrecio.setText(String.format("%.2f", precio4));
			txtAncho.setText("" + ancho4);
			txtAlto.setText("" + alto4);
			txtFondo.setText("" + fondo4);
			break;
		}
	}

	public void cargarPreciosDesdeBD() {
		int modelo = cmbModelo.getSelectedIndex();
		int id = modelo + 1; // mapeo: id 1 -> modeloIdx 0, etc.
		String sql = "SELECT precio, ancho, alto, fondo FROM configuracion WHERE id = ?";

		try (java.sql.Connection con = Conexion.conectar(); java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (java.sql.ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					// Cargamos los datos de la base de datos a las variables
					double pre = rs.getDouble("precio");
					double anc = rs.getDouble("ancho");
					double alt = rs.getDouble("alto");
					double fon = rs.getDouble("fondo");

					// asignar el modelo correspondiente
					switch (modelo) {
					case 0:
						precio0 = pre;
						ancho0 = anc;
						alto0 = alt;
						fondo0 = fon;
						break;
					case 1:
						precio1 = pre;
						ancho1 = anc;
						alto1 = alt;
						fondo1 = fon;
						break;
					case 2:
						precio2 = pre;
						ancho2 = anc;
						alto2 = alt;
						fondo2 = fon;
						break;
					case 3:
						precio3 = pre;
						ancho3 = anc;
						alto3 = alt;
						fondo3 = fon;
						break;
					case 4:
						precio4 = pre;
						ancho4 = anc;
						alto4 = alt;
						fondo4 = fon;
						break;
					}
					// actualizar los cuadros de texto con los datos cargados
					txtPrecio.setText(String.format("%.2f", pre));
					txtAncho.setText(String.format("%.2f", anc));
					txtAlto.setText(String.format("%.2f", alt));
					txtFondo.setText(String.format("%.2f", fon));
				} else {
					// No hay fila para ese id: dejar valores por defecto o limpiar campos
					// Por ejemplo, limpiar campos:
					txtPrecio.setText("");
					txtAncho.setText("");
					txtAlto.setText("");
					txtFondo.setText("");
				}
			}
		} catch (Exception e) {
			System.out.println("Error al cargar: " + e.getMessage());
			e.printStackTrace();
		}
	}
	private void actualizarVariablesLocales(int modelo, double p, double a, double al, double f) {
	    switch (modelo) {
	        case 0: precio0 = p; ancho0 = a; alto0 = al; fondo0 = f; break;
	        case 1: precio1 = p; ancho1 = a; alto1 = al; fondo1 = f; break;
	        case 2: precio2 = p; ancho2 = a; alto2 = al; fondo2 = f; break;
	        case 3: precio3 = p; ancho3 = a; alto3 = al; fondo3 = f; break;
	        case 4: precio4 = p; ancho4 = a; alto4 = al; fondo4 = f; break;
	    }
	}

}
