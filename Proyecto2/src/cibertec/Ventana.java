package cibertec;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.table.DefaultTableModel;

public class Ventana {

	JFrame frmTienda;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ventana window = new Ventana();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ventana() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Tienda 1.0");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);

		JMenuBar menuBar = new JMenuBar();
		frmTienda.setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("Archivo");
		menuBar.add(mnNewMenu);

		JMenuItem mntmNewMenuItem = new JMenuItem("Salir");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// SALIR DEL PROGRAMA
				System.exit(0);
			}
		});
		mnNewMenu.add(mntmNewMenuItem);

		JMenu mnNewMenu_1 = new JMenu("Mantenimiento");
		menuBar.add(mnNewMenu_1);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Consultar refrigeradora");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ConsultarRefrigeradora dl = new ConsultarRefrigeradora();
				dl.setLocationRelativeTo(null);// CENTRAR
				dl.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_1);

		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Modificar refrigeradora");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ModificarRefrigeradora dl = new ModificarRefrigeradora();
				dl.setLocationRelativeTo(null); // CENTRAR
				dl.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_2);

		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Listar refrigeradoras");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ListadoRefrigeradoras dl = new ListadoRefrigeradoras();
				dl.setLocationRelativeTo(null); // CENTRAR
				dl.setVisible(true);

			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_3);

		JMenu mnNewMenu_2 = new JMenu("Ventas");
		menuBar.add(mnNewMenu_2);

		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Vender");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				Vender dl = new Vender();
				dl.setLocationRelativeTo(null); // CENTRAR
				dl.setVisible(true);
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_4);

		JMenu mnNewMenu_3 = new JMenu("Configuración");
		menuBar.add(mnNewMenu_3);

		JMenuItem mntmNewMenuItem_5 = new JMenuItem("Configurar descuentos");
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConfigurarDescuentos dl = new ConfigurarDescuentos();
				dl.setLocationRelativeTo(null);// CENTRAR
				dl.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_5);

		JMenuItem mntmConfigurarObsequios = new JMenuItem("Configurar obsequios");
		mntmConfigurarObsequios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ConfigurarObsequios dl = new ConfigurarObsequios();
				dl.setLocationRelativeTo(null); // CENTRAR
				dl.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmConfigurarObsequios);

		JMenu mnNewMenu_4 = new JMenu("Ayuda");
		menuBar.add(mnNewMenu_4);

		JMenuItem mntmNewMenuItem_6 = new JMenuItem("Acerca de tienda");
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// AGREGAR VENTANA
				AcercaTienda dl = new AcercaTienda();
				dl.setLocationRelativeTo(null); // CENTRAR
				dl.setVisible(true);

			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_6);

		JMenu mnNewMenu_5 = new JMenu("Reporte de modificaciones");
		mnNewMenu_4.add(mnNewMenu_5);

		JMenuItem mntmNewMenuItem_7 = new JMenuItem("Ver reporte de ventas");
		mntmNewMenuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReporteVentas r = new ReporteVentas();
				r.setModal(true);
				r.setVisible(true);
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_7);

		JMenuItem mntmNewMenuItem_8 = new JMenuItem("Ver reporte refrigeradoras");
		mntmNewMenuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReporteConfiguracion r = new ReporteConfiguracion();
				r.setModal(true);
				r.setVisible(true);
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_8);

		JMenuItem mntmNewMenuItem_9 = new JMenuItem("Usuarios registrados");
		mntmNewMenuItem_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				GuiUsers r = new GuiUsers();
				Conexion con = new Conexion();
				DefaultTableModel modelo = con.obtenerTablaUsuarios();
		        r.table.setModel(modelo);
		        r.setModal(true);
		        r.setVisible(true);	
			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_9);
	}
}