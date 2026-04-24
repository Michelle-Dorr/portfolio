package cibertec;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ConfigurarObsequios extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtObsequio1;
	private JTextField txtObsequio2;
	private JTextField txtObsequio3;

	// Obsequios
	public static String obsequio1 = "Cafetera";
	public static String obsequio2 = "Licuadora";
	public static String obsequio3 = "Extractor";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConfigurarObsequios dialog = new ConfigurarObsequios();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConfigurarObsequios() {
	    setModal(true); // <--- ESTO bloquea las otras ventanas
		setTitle("Configurar Obsequios");
		setBounds(100, 100, 450, 144);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBounds(308, 11, 118, 71);
			contentPanel.add(buttonPane);
			buttonPane.setLayout(null);
			{
				JButton okButton = new JButton("Aceptar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						Vender.obsequio1 = txtObsequio1.getText();
						Vender.obsequio2 = txtObsequio2.getText();
						Vender.obsequio3 = txtObsequio3.getText();
						
						dispose ();

					}
				});
				okButton.setBounds(10, 5, 93, 23);
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancel");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						dispose();
					}
				});
				cancelButton.setBounds(10, 39, 95, 23);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		{
			JLabel lblNewLabel = new JLabel("1 unidad");
			lblNewLabel.setBounds(10, 11, 105, 25);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblA = new JLabel("2 a 5 unidades");
			lblA.setBounds(10, 41, 105, 25);
			contentPanel.add(lblA);
		}
		{
			JLabel lblAMs = new JLabel("6 a más unidades");
			lblAMs.setBounds(10, 72, 105, 25);
			contentPanel.add(lblAMs);
		}
		{
			txtObsequio1 = new JTextField();
			txtObsequio1.setBounds(125, 13, 118, 20);
			contentPanel.add(txtObsequio1);
			txtObsequio1.setColumns(10);
		}
		{
			txtObsequio2 = new JTextField();
			txtObsequio2.setColumns(10);
			txtObsequio2.setBounds(125, 43, 118, 20);
			contentPanel.add(txtObsequio2);
		}
		{
			txtObsequio3 = new JTextField();
			txtObsequio3.setColumns(10);
			txtObsequio3.setBounds(125, 74, 118, 20);
			contentPanel.add(txtObsequio3);
			mostrarDatos();

		}
	}

	public void mostrarDatos() {

		txtObsequio1.setText("" + Vender.obsequio1);
		txtObsequio2.setText("" + Vender.obsequio2);
		txtObsequio3.setText("" + Vender.obsequio3);

	}

}
