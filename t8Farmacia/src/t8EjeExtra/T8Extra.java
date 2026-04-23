package t8EjeExtra;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;

class ConnectionSingleton {
	private static Connection con;

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://127.0.0.1:3306/farmacia";
		String user = "root";
		String password = "Reyamster1";
		if (con == null || con.isClosed()) {
			con = DriverManager.getConnection(url, user, password);
		}
		return con;
	}
}

public class T8Extra {

	private JFrame frame;
	private JTable tableMedicamentos;
	private JTable tableStock;
	private JTextField textFieldId;
	private JTextField textFieldNom;
	private JTextField textFieldCad; 

	private void mostrarTablaMedicamentos() {
		try {
			DefaultTableModel model = new DefaultTableModel();
			Connection con = ConnectionSingleton.getConnection();
			model.addColumn("ID");
			model.addColumn("Nombre");
			model.addColumn("Formato");
			model.addColumn("Fecha Caducidad");
			model.addColumn("Stock");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM medicamentos");
			while (rs.next()) {
				Object[] row = new Object[5];
				row[0] = rs.getInt("idMedicamentos");
				row[1] = rs.getString("nombre");
				row[2] = rs.getInt("formato");
				row[3] = rs.getString("fecha_caducidad");
				row[4] = rs.getInt("stock");
				model.addRow(row);
			}
			tableMedicamentos.setModel(model);
			rs.close();
			stmt.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	private void mostrarTablaStock() {
		try {
			DefaultTableModel model = new DefaultTableModel();
			Connection con = ConnectionSingleton.getConnection();
			model.addColumn("ID");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM medicamentos WHERE stock = 0");
			while (rs.next()) {
				Object[] row = new Object[3];
				row[0] = rs.getInt("idMedicamentos");
				model.addRow(row);
			}
			tableStock.setModel(model);
			rs.close();
			stmt.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					T8Extra window = new T8Extra();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public T8Extra() {
		initialize();
	}

	private void initialize() {

		frame = new JFrame();
		frame.setBounds(100, 100, 1136, 494);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(134, 285, 114, 22);
		frame.getContentPane().add(comboBox);
		comboBox.addItem("Pastillas");
		comboBox.addItem("Jarabe");
		comboBox.addItem("Pomada");

		JCheckBox chckbx = new JCheckBox("Tiene stock");
		chckbx.setBounds(117, 358, 97, 23);
		frame.getContentPane().add(chckbx);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(33, 51, 399, 157);
		frame.getContentPane().add(scrollPane);

		JScrollPane scrollPane1 = new JScrollPane();
		scrollPane1.setBounds(496, 51, 228, 157);
		frame.getContentPane().add(scrollPane1);

		tableMedicamentos = new JTable();
		tableMedicamentos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = tableMedicamentos.getSelectedRow();
				TableModel model = tableMedicamentos.getModel();
				textFieldId.setText(model.getValueAt(index, 0).toString());
				textFieldNom.setText(model.getValueAt(index, 1).toString());
				comboBox.setSelectedItem(model.getValueAt(index, 2).toString());
				textFieldCad.setText(model.getValueAt(index, 3).toString());
			}
		});
		scrollPane.setViewportView(tableMedicamentos);

		tableStock = new JTable();
		tableStock.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = tableStock.getSelectedRow();
				TableModel model = tableStock.getModel();
				textFieldId.setText(model.getValueAt(index, 0).toString());
				textFieldNom.setText(model.getValueAt(index, 1).toString());
				textFieldCad.setText(model.getValueAt(index, 2).toString());

			}
		});
		scrollPane1.setViewportView(tableStock);

		// Labels y TextFields (ID, Nombres, etc.)
		JLabel lblIngredientes = new JLabel("Medicamentos");
		lblIngredientes.setBounds(112, 22, 87, 17);
		frame.getContentPane().add(lblIngredientes);

		JLabel lblRecetas = new JLabel("Stock");
		lblRecetas.setBounds(565, 22, 87, 17);
		frame.getContentPane().add(lblRecetas);

		textFieldId = new JTextField();
		textFieldId.setEditable(false);
		textFieldId.setBounds(114, 219, 100, 21);
		frame.getContentPane().add(textFieldId);

		textFieldNom = new JTextField();
		textFieldNom.setBounds(134, 256, 114, 21);
		frame.getContentPane().add(textFieldNom);

		textFieldCad = new JTextField();
		textFieldCad.setBounds(134, 318, 114, 21);
		frame.getContentPane().add(textFieldCad);

		JLabel lblNewLabel = new JLabel("ID");
		lblNewLabel.setBounds(33, 219, 46, 14);
		frame.getContentPane().add(lblNewLabel);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(33, 259, 46, 14);
		frame.getContentPane().add(lblNombre);

		JLabel lblCaducidad = new JLabel("Caducidad");
		lblCaducidad.setBounds(33, 321, 46, 14);
		frame.getContentPane().add(lblCaducidad);

		JLabel lblFormato = new JLabel("Formato");
		lblFormato.setBounds(33, 296, 46, 14);
		frame.getContentPane().add(lblFormato);

		JButton btnNewButton = new JButton("Añadir");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {

					Connection con = ConnectionSingleton.getConnection();
					PreparedStatement ins_pstmt = con.prepareStatement(
							"INSERT INTO medicamentos (nombre, formato, fecha_caducidad, stock) VALUES (?, ?, ?, ?)");
					ins_pstmt.setString(1, textFieldNom.getText());
					ins_pstmt.setInt(2, comboBox.getSelectedIndex() + 1);
					if (!textFieldCad.getText()
							.matches("^(ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC)(27|28|29)$")) {
						JOptionPane.showMessageDialog(null, "Caducidad NO válida");
					} else {
						ins_pstmt.setString(3, textFieldCad.getText());
						ins_pstmt.setBoolean(4, chckbx.isSelected());
						ins_pstmt.executeUpdate();
						ins_pstmt.close();
						JOptionPane.showMessageDialog(null, "Medicamento creado");
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
				mostrarTablaMedicamentos();
				mostrarTablaStock();
			}
		});
		btnNewButton.setBounds(20, 400, 89, 23);
		frame.getContentPane().add(btnNewButton);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Connection con = ConnectionSingleton.getConnection();

					String nombre = textFieldNom.getText();
					String fecha_caducidad = textFieldCad.getText();
					int formato = comboBox.getSelectedIndex() + 1;
					boolean stock = chckbx.isSelected();
					int idMedicamentos = Integer.parseInt(textFieldId.getText());

					PreparedStatement upd_pstmt = con.prepareStatement(
							"UPDATE medicamentos SET nombre = ?, formato = ?, fecha_caducidad = ?, stock = ? WHERE idMedicamentos = ?");

					upd_pstmt.setString(1, nombre);
					upd_pstmt.setInt(2, formato);
					upd_pstmt.setString(3, fecha_caducidad);
					upd_pstmt.setBoolean(4, stock);
					upd_pstmt.setInt(5, idMedicamentos);

					upd_pstmt.executeUpdate();
					upd_pstmt.close();

					JOptionPane.showMessageDialog(null, "Medicamento actualizado");

					mostrarTablaMedicamentos();
					mostrarTablaStock();

				} catch (SQLException ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}
		});
		btnActualizar.setBounds(134, 400, 89, 23);
		frame.getContentPane().add(btnActualizar);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = tableMedicamentos.getSelectedRow();
				TableModel model = tableMedicamentos.getModel();

				try {
					Connection con = ConnectionSingleton.getConnection();

					int id = Integer.parseInt(model.getValueAt(index, 0).toString());
					PreparedStatement dele_pstmt = con
							.prepareStatement("DELETE FROM medicamentos WHERE idMedicamentos = ?");
					dele_pstmt.setInt(1, id);
					dele_pstmt.executeUpdate();
					dele_pstmt.close();

					textFieldId.setText("");
					textFieldNom.setText("");

					Statement stmt = con.createStatement();
					ResultSet rs = stmt.executeQuery("SELECT idMedicamentos FROM medicamentos");

					rs.close();
					stmt.close();
					con.close();
					JOptionPane.showMessageDialog(null, "Medicamentos borrado");
					mostrarTablaMedicamentos();
					mostrarTablaStock();
				} catch (SQLException ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}

		});
		btnBorrar.setBounds(238, 400, 89, 23);
		frame.getContentPane().add(btnBorrar);

		mostrarTablaStock();
		mostrarTablaMedicamentos();
	}
}
