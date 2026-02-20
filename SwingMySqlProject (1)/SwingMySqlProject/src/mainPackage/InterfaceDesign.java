package mainPackage;
import java.sql.*;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class InterfaceDesign {

	private JFrame frame;
	private JTextField txtPname;
	private JTextField txtQuantity;
	private JTextField txtPrice;
	/**
	 * @wbp.nonvisual location=291,-31
	 */
	private final JLabel label = new JLabel("New label");
	private JTextField txtSearch;
	private JTextField txtSellId;
	private JTextField txtSellQuantity;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InterfaceDesign window = new InterfaceDesign();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public InterfaceDesign() {
		initialize();
		buildConnection();
		loadTable();
	}
	
	Connection con;
	PreparedStatement prestm;
	ResultSet rst;
	private JTable table;
	
	public void buildConnection() {
		
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sampledb", "root", "root");
			System.out.println("Done with the stable conncetion");
		} catch (SQLException e) {
			e.printStackTrace();
		}
			
	}
	
	public void loadTable() {
		
		try {
			prestm = con.prepareStatement("SELECT * FROM sampledb.`inventory table`");
			
			rst = prestm.executeQuery();
			table.setModel(DbUtils.resultSetToTableModel(rst));
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
			
	}
	

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 888, 483);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Inventory Management System");
		lblNewLabel.setBounds(184, 11, 652, 47);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 30));
		frame.getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "Add items", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel.setBounds(21, 66, 296, 144);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Product name");
		lblNewLabel_1.setBounds(10, 22, 116, 14);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Quantity");
		lblNewLabel_1_1.setBounds(10, 47, 78, 14);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Price Per Item");
		lblNewLabel_1_2.setBounds(10, 72, 116, 14);
		panel.add(lblNewLabel_1_2);
		
		txtPname = new JTextField();
		txtPname.setBounds(136, 19, 96, 20);
		panel.add(txtPname);
		txtPname.setColumns(10);
		
		txtQuantity = new JTextField();
		txtQuantity.setColumns(10);
		txtQuantity.setBounds(136, 44, 96, 20);
		panel.add(txtQuantity);
		
		txtPrice = new JTextField();
		txtPrice.setColumns(10);
		txtPrice.setBounds(136, 69, 96, 20);
		panel.add(txtPrice);
		
		JButton btnAddItem = new JButton("Add Item");
		btnAddItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String name,quantity,price;
				
				name = txtPname.getText();
				quantity = txtQuantity.getText();
				price = txtPrice.getText();
				
				try {
					prestm = con.prepareStatement("INSERT INTO `sampledb`.`inventory table`(ProductName, Quantity, PricePerItem)values(?,?,?)");
					prestm.setString(1, name);
					prestm.setString(2, quantity);
					prestm.setString(3, price);
					prestm.executeUpdate();
					
					JOptionPane.showMessageDialog(null,"Item Added!!");
					
					loadTable();
					
					txtPname.setText("");
					txtQuantity.setText("");
					txtPrice.setText("");
					
					txtPname.requestFocus();
					
			
				
				} catch (SQLException e1) {
					
					e1.printStackTrace();
				}
			}
		});
		btnAddItem.setBounds(10, 108, 96, 23);
		panel.add(btnAddItem);
		
		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				txtPname.setText("");
				txtQuantity.setText("");
				txtPrice.setText("");
				
				txtPname.requestFocus();
				
		
				
			}
		});
		btnClear.setBounds(113, 108, 96, 23);
		panel.add(btnClear);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Item Search", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setBounds(21, 215, 296, 86);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1_3 = new JLabel("Enter Product Id");
		lblNewLabel_1_3.setBounds(10, 25, 104, 14);
		panel_1.add(lblNewLabel_1_3);
		
		txtSearch = new JTextField();
		txtSearch.setColumns(10);
		txtSearch.setBounds(124, 22, 112, 20);
		panel_1.add(txtSearch);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String searchId = txtSearch.getText();
				
				try {
					prestm = con.prepareStatement("SELECT * FROM sampledb.`inventory table` where ID=?");
					
					prestm.setString(1, searchId);

					rst = prestm.executeQuery();
					
					if(rst.next()) {
						
						txtPname.setText(rst.getString(2));
						txtQuantity.setText(rst.getString(3));
						txtPrice.setText(rst.getString(4));
						
					}else {
						txtPname.setText("");
						txtQuantity.setText("");
						txtPrice.setText("");
						
						txtPname.requestFocus();
					}
					
					
					
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				
				
			}
		});
		btnSearch.setBounds(71, 53, 94, 23);
		panel_1.add(btnSearch);
		
		JPanel panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Modify Record", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel_3.setBounds(21, 312, 296, 86);
		frame.getContentPane().add(panel_3);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String name,quantity, price, id;
				
				name = txtPname.getText();
				quantity = txtQuantity.getText();
				price = txtPrice.getText();
				
				id = txtSearch.getText();
				
				
				
				try {
					prestm = con.prepareStatement("UPDATE `sampledb`.`inventory table` set ProductName=?, Quantity=?, PricePerItem=? where ID=?");
					
					prestm.setString(1, name);
					prestm.setString(2, quantity);
					prestm.setString(3, price);
					prestm.setString(4, id);
					
					
					prestm.executeUpdate();
					
					JOptionPane.showMessageDialog(null,"Item Updated!!");
					
					loadTable();
					
					txtPname.setText("");
					txtQuantity.setText("");
					txtPrice.setText("");
					
					txtPname.requestFocus();
					
							
				
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnUpdate.setBounds(23, 27, 100, 23);
		panel_3.add(btnUpdate);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String id = txtSearch.getText();
				
				try {
					prestm = con.prepareStatement("DELETE from `sampledb`.`inventory table` where ID=?");
					prestm.setString(1, id);
					
					prestm.executeUpdate();
					
					JOptionPane.showMessageDialog(null,"Item Deleted!!");
					
					loadTable();
					
					txtPname.setText("");
					txtQuantity.setText("");
					txtPrice.setText("");
					
					txtPname.requestFocus();
					
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnDelete.setBounds(156, 27, 100, 23);
		panel_3.add(btnDelete);
		
		JButton btn = new JButton("Exit");
		btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
			}
		});
		btn.setBounds(690, 52, 71, 28);
		frame.getContentPane().add(btn);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBounds(324, 312, 450, 86);
		frame.getContentPane().add(panel_4);
		panel_4.setBorder(new TitledBorder(null, "Sell Items", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_4.setLayout(null);
		
		JLabel lblNewLabel_1_3_1 = new JLabel("Enter Product Id");
		lblNewLabel_1_3_1.setBounds(10, 23, 110, 14);
		panel_4.add(lblNewLabel_1_3_1);
		
		txtSellId = new JTextField();
		txtSellId.setColumns(10);
		txtSellId.setBounds(130, 20, 112, 20);
		panel_4.add(txtSellId);
		
		JLabel lblNewLabel_1_3_1_1 = new JLabel("Quantity");
		lblNewLabel_1_3_1_1.setBounds(10, 48, 82, 14);
		panel_4.add(lblNewLabel_1_3_1_1);
		
		txtSellQuantity = new JTextField();
		txtSellQuantity.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				
				
				String sellId = txtSellId.getText();
				String sellQuantity = txtSellQuantity.getText();
				
				try {
					prestm = con.prepareStatement("SELECT * FROM sampledb.`inventory table` where ID=?");
					
					prestm.setString(1, sellId);

					rst = prestm.executeQuery();
					
					
					
					if(rst.next()) {
						
						if(Integer.parseInt(sellQuantity)<=Integer.parseInt(rst.getString(3))) {
							txtPname.setText(rst.getString(2));
							txtQuantity.setText(rst.getString(3));
							txtPrice.setText(rst.getString(4));
						}else {
							txtPname.setText("");
							txtQuantity.setText("");
							txtPrice.setText("");
							
							txtPname.requestFocus();
						}
						
					}else {
						txtPname.setText("");
						txtQuantity.setText("");
						txtPrice.setText("");
						
						txtPname.requestFocus();
					}
					
					
					
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			
			}
		});
		txtSellQuantity.setColumns(10);
		txtSellQuantity.setBounds(130, 45, 112, 20);
		panel_4.add(txtSellQuantity);
		
		JButton btnSellItem = new JButton("Sell Item");
		btnSellItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
String name,quantity, price, id;
				
				name = txtPname.getText();
				quantity = txtQuantity.getText();
				price = txtPrice.getText();
				
				id = txtSellId.getText();
				String sellQuantity = txtSellQuantity.getText();
				
				Integer diffQuantity = Integer.parseInt(quantity) - Integer.parseInt(sellQuantity);
				
				
				
				try {
					prestm = con.prepareStatement("UPDATE `sampledb`.`inventory table` set Quantity=? where ID=?");
					
					prestm.setString(1, diffQuantity.toString());
					prestm.setString(2, id);
					
					prestm.executeUpdate();
					
					JOptionPane.showMessageDialog(null,"Items Sold!!");
					
					loadTable();
					
					txtPname.setText("");
					txtQuantity.setText("");
					txtPrice.setText("");
					
					txtPname.requestFocus();
					
							
				
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			
			}
		});
		btnSellItem.setBounds(294, 23, 88, 33);
		panel_4.add(btnSellItem);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new TitledBorder(null, "Inventory", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_2.setBounds(327, 80, 471, 221);
		frame.getContentPane().add(panel_2);
		panel_2.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(29, 21, 417, 190);
		panel_2.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
	}
}
