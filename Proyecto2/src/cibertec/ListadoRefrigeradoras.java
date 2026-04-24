package cibertec;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

public class ListadoRefrigeradoras extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	JTextArea txtS;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ListadoRefrigeradoras dialog = new ListadoRefrigeradoras();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListadoRefrigeradoras() {
		setTitle("Listar refrigeradoras");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBounds(0, 232, 436, 31);
			contentPanel.add(buttonPane);
			buttonPane.setLayout(null);
			{
				JButton okButton = new JButton("Listar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						txtS.setText("LISTADO DE REFRIGERADORAS\n\n");
						String[] modelos = { "LG LTCS20020W", "Samsung RB195ACRS", "Whirlpool WRT318FZDM",
								"Bosch B36BT930NS", "LG LSXS26366S" };
						
						try {
							ConfiguracionDAO dao = new ConfiguracionDAO();
							ResultSet rs = dao.listarTodo();
							int i = 0;

							while (rs.next()) {
								txtS.append("Modelo\t\t: " + modelos[i] + "\n");
								txtS.append("Precio\t\t: S/ " + String.format("%.2f", rs.getDouble("precio")) + "\n");
								txtS.append("Ancho\t\t: " + rs.getDouble("ancho") + " cm\n");
								txtS.append("Alto\t\t: " + rs.getDouble("alto") + " cm\n");
								txtS.append("Fondo\t\t: " + rs.getDouble("fondo") + " cm\n");
								txtS.append("\n");
								i++;
							}
							rs.getStatement().getConnection().close();
						} catch (Exception ex) {
							txtS.append("Error al cargar datos de la base de datos.");
						}
					}
				});
				okButton.setBounds(233, 5, 87, 23);
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						dispose(); // SOLO CIERRA VENTANA ACTUAL

					}
				});
				cancelButton.setBounds(120, 5, 78, 23);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		{
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 11, 416, 217);
			contentPanel.add(scrollPane);
			{
				txtS = new JTextArea();
				txtS.setFont(new Font("Courier New", Font.PLAIN, 13));
				txtS.setEditable(false);
				scrollPane.setViewportView(txtS);
			}
		}
	}

}
