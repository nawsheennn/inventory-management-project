package Admin;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.JobAttributes;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ManageMyStore extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageMyStore frame = new ManageMyStore();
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
	public ManageMyStore() {
		setBackground(new Color(204, 204, 51));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 511, 442);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 153));
		contentPane.setBorder(new LineBorder(new Color(51, 0, 255), 2, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(204, 204, 255));
		panel.setBorder(new LineBorder(new Color(0, 153, 0), 2, true));
		panel.setBounds(10, 11, 475, 68);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblStoreManage = new JLabel("MANAGE MY STORE");
		lblStoreManage.setHorizontalAlignment(SwingConstants.CENTER);
		lblStoreManage.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblStoreManage.setBounds(111, 11, 256, 46);
		panel.add(lblStoreManage);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(204, 255, 255));
		panel_1.setBorder(new LineBorder(new Color(51, 51, 102), 2, true));
		panel_1.setBounds(10, 90, 475, 302);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnAddStock = new JButton("ADD PRODUCT STOCK");
		btnAddStock.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AddProductStock addStock = new AddProductStock();
				addStock.setVisible(true);
			}
		});
		btnAddStock.setForeground(new Color(153, 0, 153));
		btnAddStock.setBackground(UIManager.getColor("Button.background"));
		btnAddStock.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAddStock.setBounds(109, 35, 250, 31);
		panel_1.add(btnAddStock);
		
		JButton btnRemoveItem = new JButton("REMOVE ITEM");
        btnRemoveItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				RemoveItem removeItem = new RemoveItem();
				removeItem.setVisible(true);
			}
		});
		btnRemoveItem.setForeground(new Color(153, 0, 153));
		btnRemoveItem.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnRemoveItem.setBackground(UIManager.getColor("Button.background"));
		btnRemoveItem.setBounds(109, 93, 250, 31);
		panel_1.add(btnRemoveItem);
		
		/*JButton btnLoadAllProducts = new JButton("LOAD ALL PRODUCTS:");
		btnLoadAllProducts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				LoadAllProducts allProducts = new LoadAllProducts();
				allProducts.setVisible(true);
			}
		});
		btnLoadAllProducts.setForeground(new Color(153, 0, 153));
		btnLoadAllProducts.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnLoadAllProducts.setBackground(UIManager.getColor("Button.background"));
		btnLoadAllProducts.setBounds(109, 153, 250, 31);
		panel_1.add(btnLoadAllProducts);*/
		
		JButton btnGoBack = new JButton("RETURN TO ADMIN PANEL");
		btnGoBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int dialogButton = JOptionPane.showConfirmDialog(null, "Are You Sure?", "CONFIRMATION DIALOG", JOptionPane.YES_NO_OPTION);
				if(dialogButton == JOptionPane.YES_OPTION) {
					dispose();
					AdminPanelWindow adminPanel = new AdminPanelWindow();
					adminPanel.setVisible(true);
				}
			}
		});
		btnGoBack.setForeground(new Color(153, 0, 153));
		btnGoBack.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnGoBack.setBackground(UIManager.getColor("Button.background"));
		btnGoBack.setBounds(109, 216, 250, 31);
		panel_1.add(btnGoBack);
	}

}
