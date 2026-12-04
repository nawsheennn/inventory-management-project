package Home;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Admin.AdminLoginWindow;
import Admin.LoadAllProducts;
import Cashier.*;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Home extends JFrame {

	private JPanel contentPane;
	private LoadAllProducts loadProducts = new LoadAllProducts();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Home frame = new Home();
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
	public Home() {
		setTitle("HOME");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 516, 327);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 153));
		contentPane.setBorder(new LineBorder(new Color(51, 102, 255), 2, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(204, 204, 255));
		panel.setBorder(new LineBorder(new Color(0, 51, 51), 2, true));
		panel.setBounds(10, 11, 480, 66);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel ShopName = new JLabel("VINYL & CD SHOP");
		ShopName.setForeground(new Color(0, 0, 0));
		ShopName.setFont(new Font("Tahoma", Font.BOLD, 30));
		ShopName.setHorizontalAlignment(SwingConstants.CENTER);
		ShopName.setBounds(109, 11, 289, 44);
		panel.add(ShopName);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 204, 255));
		panel_1.setBorder(new LineBorder(new Color(0, 51, 102), 2, true));
		panel_1.setBounds(10, 88, 480, 189);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnAdminLogin = new JButton("ADMIN LOGIN");
		btnAdminLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AdminLoginWindow adminLogin = new AdminLoginWindow();
				adminLogin.setVisible(true);
			}
		});
		btnAdminLogin.setForeground(new Color(0, 51, 0));
		btnAdminLogin.setBackground(UIManager.getColor("Button.background"));
		btnAdminLogin.setFont(new Font("Tahoma", Font.BOLD, 22));
		btnAdminLogin.setBounds(127, 37, 216, 35);
		panel_1.add(btnAdminLogin);
		
		JButton btnCashierLogin = new JButton("CASHIER LOGIN");
        btnCashierLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				CashierLoginWindow cashierLogin = new CashierLoginWindow();
				cashierLogin.setVisible(true);
			}
		});
		btnCashierLogin.setForeground(new Color(0, 51, 0));
		btnCashierLogin.setFont(new Font("Tahoma", Font.BOLD, 22));
		btnCashierLogin.setBackground(UIManager.getColor("Button.background"));
		btnCashierLogin.setBounds(127, 100, 216, 35);
		panel_1.add(btnCashierLogin);
		
		//Loading All Products From File
		loadProducts.loadGame();
		loadProducts.loadMusic();
		loadProducts.loadMovie();
		
	}
}
