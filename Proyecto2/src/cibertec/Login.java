package cibertec;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUser;
	private JPasswordField txtPass;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Login() {
		setTitle("Iniciar sesión");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Usuario:");
		lblNewLabel.setBounds(104, 61, 94, 14);
		contentPane.add(lblNewLabel);

		JLabel lblContrasea = new JLabel("Contraseña:");
		lblContrasea.setBounds(104, 96, 94, 14);
		contentPane.add(lblContrasea);

		txtUser = new JTextField();
		txtUser.setBounds(185, 58, 137, 20);
		contentPane.add(txtUser);
		txtUser.setColumns(10);

		txtPass = new JPasswordField();
		txtPass.setBounds(185, 93, 137, 20);
		contentPane.add(txtPass);

		JButton btnIngresar = new JButton("Ingresar");
		this.getRootPane().setDefaultButton(btnIngresar);
		btnIngresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				        // 1. Capturamos lo que escribió el usuario
				        String user = txtUser.getText();
				        String pass = new String(txtPass.getPassword()); // Importante usar getPassword()

				        // 2. Validamos con tu clase Conexion
				        Conexion con = new Conexion();
				        String rol = con.validarLogin(user, pass);

				        // 3. Evaluamos el resultado
				        if (rol != null) {
				            JOptionPane.showMessageDialog(null, "¡Bienvenido " + user + "!");
				            
				            if (rol.equalsIgnoreCase("Vendedor")) {
				                // AQUÍ: Crea e invoca tu ventana de Ventas/Admin				                
				            	Ventana window = new Ventana();
								window.frmTienda.setVisible(true);

				            } 
				            else if (rol.equalsIgnoreCase("Cliente")) {
				                // AQUÍ: Crea e invoca tu ventana de Catálogo/Cliente
								VentanaCliente window = new VentanaCliente();
								window.frmTienda.setVisible(true);
				            }
				            
				            dispose(); // Cerramos la ventana de Login actual
				            
				        } else {
				            // Si el login falla
				            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos", 
				                                          "Error de acceso", JOptionPane.ERROR_MESSAGE);
				            txtPass.setText(""); // Limpiamos la clave para reintentar
				        }
				    }
				});
		
		btnIngresar.setBounds(104, 142, 88, 22);
		contentPane.add(btnIngresar);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBounds(234, 142, 88, 22);
		contentPane.add(btnSalir);
	}
}
