package cibertec;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegistrarUsuario {

	private JFrame frmRegistrarUsuario;
	private JTextField txtNUser;
	private JPasswordField txtNPass;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegistrarUsuario window = new RegistrarUsuario();
					window.frmRegistrarUsuario.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public RegistrarUsuario() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmRegistrarUsuario = new JFrame();
		frmRegistrarUsuario.setTitle("Registrar usuario");
		frmRegistrarUsuario.setBounds(100, 100, 450, 300);
		frmRegistrarUsuario.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmRegistrarUsuario.getContentPane().setLayout(null);

		JLabel lblNewLabel = new JLabel("Nuevo usuario:");
		lblNewLabel.setBounds(67, 91, 138, 14);
		frmRegistrarUsuario.getContentPane().add(lblNewLabel);

		JLabel lblNuevaContrasea = new JLabel("Nueva contraseña:");
		lblNuevaContrasea.setBounds(67, 128, 138, 14);
		frmRegistrarUsuario.getContentPane().add(lblNuevaContrasea);

		txtNUser = new JTextField();
		txtNUser.setBounds(215, 88, 130, 20);
		frmRegistrarUsuario.getContentPane().add(txtNUser);
		txtNUser.setColumns(10);

		txtNPass = new JPasswordField();
		txtNPass.setBounds(215, 125, 130, 20);
		frmRegistrarUsuario.getContentPane().add(txtNPass);

		JComboBox<String> cmbRol = new JComboBox<String>();
		cmbRol.setModel(new DefaultComboBoxModel<String>(new String[] { "Seleccionar rol del usuario", "Vendedor", "Cliente" }));
		cmbRol.setBounds(215, 51, 130, 20);
		frmRegistrarUsuario.getContentPane().add(cmbRol);

		JLabel lblEligeTuRol = new JLabel("Elige tu rol");
		lblEligeTuRol.setBounds(67, 54, 138, 14);
		frmRegistrarUsuario.getContentPane().add(lblEligeTuRol);

		JButton btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (cmbRol.getSelectedIndex() == 0) {
					JOptionPane.showMessageDialog(null, "Por favor, seleccione un rol válido");
					return;
				}

				String user = txtNUser.getText();
				String pass = new String(txtNPass.getPassword());
				String rol = cmbRol.getSelectedItem().toString();

				if (user.isEmpty() || pass.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Complete todos los campos");
					return;
				}

				Conexion con = new Conexion();
				if (con.registrarUsuario(user, pass, rol)) {
					JOptionPane.showMessageDialog(null, "¡Usuario creado con éxito!");
					JOptionPane.showMessageDialog(null, "Inicie sesión para continuar");
					// Opcional: limpiar campos o cerrar ventana
					txtNUser.setText("");
					txtNPass.setText("");
				} else {
					JOptionPane.showMessageDialog(null, "Error: El usuario ya existe");
				}								
			}
		});

		btnRegistrar.setBounds(117, 176, 88, 22);
		frmRegistrarUsuario.getContentPane().add(btnRegistrar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cmbRol.setSelectedIndex(0);
				txtNPass.setText(null);
				txtNUser.setText(null);
				
			}
		});
		btnCancelar.setBounds(236, 176, 88, 22);
		frmRegistrarUsuario.getContentPane().add(btnCancelar);
		
		JButton btnInSe = new JButton("Iniciar sesión");
		btnInSe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Login frame = new Login();
				frame.setVisible(true);
			}
		});
		btnInSe.setBounds(141, 209, 157, 20);
		frmRegistrarUsuario.getContentPane().add(btnInSe);
	}
}
