package cibertec;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ConfigurarDescuentos extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtDescuento1;
	private JTextField txtDescuento2;
	private JTextField txtDescuento3;
	private JTextField txtDescuento4;

	public static double porcentaje1 = 7.5, porcentaje2 = 10.0, porcentaje3 = 12.5, porcentaje4 = 15.0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConfigurarDescuentos dialog = new ConfigurarDescuentos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConfigurarDescuentos() {
		setModal(true);
		setTitle("Configurar descuentos");
		setBounds(100, 100, 450, 188);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblNewLabel = new JLabel("1 a 5 unidades");
		lblNewLabel.setBounds(10, 11, 105, 22);
		contentPanel.add(lblNewLabel);

		JLabel lblA = new JLabel("6 a 10 unidades");
		lblA.setBounds(10, 44, 105, 22);
		contentPanel.add(lblA);

		JLabel lblA_2 = new JLabel("11 a 15 unidades");
		lblA_2.setBounds(10, 77, 105, 22);
		contentPanel.add(lblA_2);

		JLabel lblA_2_1 = new JLabel("Más de 15 unidades");
		lblA_2_1.setBounds(10, 110, 119, 22);
		contentPanel.add(lblA_2_1);

		txtDescuento1 = new JTextField();
		txtDescuento1.setBounds(138, 12, 96, 20);
		contentPanel.add(txtDescuento1);
		txtDescuento1.setColumns(10);

		txtDescuento2 = new JTextField();
		txtDescuento2.setColumns(10);
		txtDescuento2.setBounds(138, 45, 96, 20);
		contentPanel.add(txtDescuento2);

		txtDescuento3 = new JTextField();
		txtDescuento3.setColumns(10);
		txtDescuento3.setBounds(138, 78, 96, 20);
		contentPanel.add(txtDescuento3);

		txtDescuento4 = new JTextField();
		txtDescuento4.setColumns(10);
		txtDescuento4.setBounds(139, 111, 96, 20);
		contentPanel.add(txtDescuento4);

		JLabel lblNewLabel_1 = new JLabel("%");
		lblNewLabel_1.setBounds(244, 15, 31, 14);
		contentPanel.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("%");
		lblNewLabel_1_1.setBounds(244, 48, 31, 14);
		contentPanel.add(lblNewLabel_1_1);

		JLabel lblNewLabel_1_2 = new JLabel("%");
		lblNewLabel_1_2.setBounds(244, 81, 31, 14);
		contentPanel.add(lblNewLabel_1_2);

		JLabel lblNewLabel_1_3 = new JLabel("%");
		lblNewLabel_1_3.setBounds(244, 114, 31, 14);
		contentPanel.add(lblNewLabel_1_3);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBounds(307, 11, 119, 76);
			contentPanel.add(buttonPane);
			buttonPane.setLayout(null);
			{
				JButton okButton = new JButton("Aceptar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						// 1. GUARDAR lo que el usuario escribió en las variables globales						
						Vender.porcentaje1 = Double.parseDouble(txtDescuento1.getText());
						Vender.porcentaje2 = Double.parseDouble(txtDescuento2.getText());
						Vender.porcentaje3 = Double.parseDouble(txtDescuento3.getText());
						Vender.porcentaje4 = Double.parseDouble(txtDescuento4.getText());
						
						dispose ();
					}
					
				});
				okButton.setBounds(10, 5, 93, 23);
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			mostrarDatos();// <--- Para que cargue el primer modelo apenas abra
			{
				JButton cancelButton = new JButton("Cancelar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						dispose();
					}
				});
				cancelButton.setBounds(10, 31, 93, 23);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		
	}

	public void mostrarDatos() {// <--- Para que cargue el primer modelo apenas abra
		
		txtDescuento1.setText("" + Vender.porcentaje1);
		txtDescuento2.setText("" + Vender.porcentaje2);
		txtDescuento3.setText("" + Vender.porcentaje3);
		txtDescuento4.setText("" + Vender.porcentaje4);
	}
}
