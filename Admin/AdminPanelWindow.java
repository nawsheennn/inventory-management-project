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

public class AdminPanelWindow extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminPanelWindow frame = new AdminPanelWindow();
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
	public AdminPanelWindow() {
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
		
		JLabel lblAdminPanel = new JLabel("ADMIN PANEL");
		lblAdminPanel.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdminPanel.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblAdminPanel.setBounds(111, 11, 256, 46);
		panel.add(lblAdminPanel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(204, 255, 255));
		panel_1.setBorder(new LineBorder(new Color(51, 51, 102), 2, true));
		panel_1.setBounds(10, 90, 475, 302);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnNewButton = new JButton("ADD NEW PRODUCT");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AddNewProduct addProduct = new AddNewProduct();
				addProduct.setVisible(true);
			}
		});
		btnNewButton.setForeground(new Color(153, 0, 153));
		btnNewButton.setBackground(UIManager.getColor("Button.background"));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(109, 35, 250, 31);
		panel_1.add(btnNewButton);
		
		JButton btnManageMyStore = new JButton("MANAGE MY STORE");
        btnManageMyStore.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				ManageMyStore storeManage = new ManageMyStore();
				storeManage.setVisible(true);
			}
		});
		btnManageMyStore.setForeground(new Color(153, 0, 153));
		btnManageMyStore.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnManageMyStore.setBackground(UIManager.getColor("Button.background"));
		btnManageMyStore.setBounds(109, 93, 250, 31);
		panel_1.add(btnManageMyStore);
		
		JButton btnProductInformation = new JButton("INVENTORY INFO");
		btnProductInformation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				InventoryInformation inventoryInfo = new InventoryInformation();
				inventoryInfo.setVisible(true);
			}
		});
		btnProductInformation.setForeground(new Color(153, 0, 153));
		btnProductInformation.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnProductInformation.setBackground(UIManager.getColor("Button.background"));
		btnProductInformation.setBounds(109, 153, 250, 31);
		panel_1.add(btnProductInformation);
		
		JButton btnLogOut = new JButton("LOG OUT");
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int dialogButton = JOptionPane.showConfirmDialog(null, "Are You Sure?", "CONFIRMATION DIALOG", JOptionPane.YES_NO_OPTION);
				if(dialogButton == JOptionPane.YES_OPTION) {
					dispose();
					AdminLoginWindow adminLogin = new AdminLoginWindow();
					adminLogin.setVisible(true);
				}
			}
		});
		btnLogOut.setForeground(new Color(153, 0, 153));
		btnLogOut.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnLogOut.setBackground(UIManager.getColor("Button.background"));
		btnLogOut.setBounds(109, 216, 250, 31);
		panel_1.add(btnLogOut);
	}

}
