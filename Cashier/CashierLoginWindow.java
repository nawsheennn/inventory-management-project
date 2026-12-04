package Cashier;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;

import Home.Home;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.awt.event.ActionEvent;

public class CashierLoginWindow extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldUserName;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CashierLoginWindow frame = new CashierLoginWindow();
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
	public CashierLoginWindow() {
		setBackground(new Color(255, 204, 204));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 614, 430);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(153, 255, 153));
		panel.setBorder(new LineBorder(new Color(0, 102, 51), 2, true));
		panel.setBounds(10, 11, 578, 369);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 204, 153));
		panel_1.setBorder(new LineBorder(new Color(0, 102, 102), 2, true));
		panel_1.setBounds(10, 11, 558, 75);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblCashierLogin = new JLabel("CASHIER LOGIN");
		lblCashierLogin.setHorizontalAlignment(SwingConstants.CENTER);
		lblCashierLogin.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblCashierLogin.setBounds(163, 11, 241, 53);
		panel_1.add(lblCashierLogin);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 204, 153));
		panel_2.setBorder(new LineBorder(new Color(0, 0, 102), 2, true));
		panel_2.setBounds(10, 97, 558, 261);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("USER NAME");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel.setBounds(10, 25, 113, 20);
		panel_2.add(lblNewLabel);
		
		JLabel lblPassword = new JLabel("PASSWORD");
		lblPassword.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblPassword.setBounds(10, 67, 113, 20);
		panel_2.add(lblPassword);
		
		textFieldUserName = new JTextField();
		textFieldUserName.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textFieldUserName.setBounds(133, 21, 210, 24);
		panel_2.add(textFieldUserName);
		textFieldUserName.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Tahoma", Font.PLAIN, 18));
		passwordField.setBounds(133, 63, 210, 24);
		panel_2.add(passwordField);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(102, 0, 153));
		separator.setBounds(10, 110, 538, 8);
		panel_2.add(separator);
		
		JButton btnLogin = new JButton("LOGIN");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String userName = textFieldUserName.getText();
				String password = passwordField.getText();
				
				String line;
				String[] values = null;
				
				File file = new File("Cashier.txt");
				FileReader fr = null;
				BufferedReader br = null;
				
				try {
					fr = new FileReader(file);
					br = new BufferedReader(fr);
					
					while((line = br.readLine()) != null) {
						values = line.split(" ");
					}
					
					if(values[0].equals(userName) && values[1].equals(password)) {
						dispose();
						CashierPanelWindow cashierPanel = new CashierPanelWindow();
						cashierPanel.setVisible(true);
					}
					else {
						JOptionPane.showMessageDialog(null, "Wrong Username or Password", "ERROR MESSAGE", JOptionPane.ERROR_MESSAGE);
						textFieldUserName.setText(null);
						passwordField.setText(null);
					}
				}
				catch (FileNotFoundException ex) {
					ex.printStackTrace();
				}
				catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
		btnLogin.setForeground(new Color(153, 0, 153));
		btnLogin.setBackground(UIManager.getColor("Button.background"));
		btnLogin.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnLogin.setBounds(20, 129, 118, 37);
		panel_2.add(btnLogin);
		
		JButton btnReset = new JButton("RESET");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textFieldUserName.setText(null);
				passwordField.setText(null);
			}
		});
		btnReset.setForeground(new Color(153, 0, 153));
		btnReset.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnReset.setBackground(UIManager.getColor("Button.background"));
		btnReset.setBounds(225, 129, 118, 37);
		panel_2.add(btnReset);
		
		JButton btnExit = new JButton("EXIT");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int dialogButton = JOptionPane.showConfirmDialog(null, "Are You Sure?", "CONFIRMATION DIALOG", JOptionPane.YES_NO_OPTION);
				if(dialogButton == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});
		btnExit.setForeground(new Color(153, 0, 153));
		btnExit.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnExit.setBackground(UIManager.getColor("Button.background"));
		btnExit.setBounds(430, 129, 118, 37);
		panel_2.add(btnExit);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(new Color(102, 0, 153));
		separator_1.setBounds(10, 181, 538, 8);
		panel_2.add(separator_1);
		
		JButton btnGoBack = new JButton("GO BACK TO HOME");
		btnGoBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				Home home = new Home();
				home.main(null);
			}
		});
		btnGoBack.setForeground(new Color(153, 0, 153));
		btnGoBack.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnGoBack.setBackground(UIManager.getColor("Button.background"));
		btnGoBack.setBounds(83, 200, 395, 37);
		panel_2.add(btnGoBack);
    }
}
