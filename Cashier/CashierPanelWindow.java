package Cashier;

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

public class CashierPanelWindow extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CashierPanelWindow frame = new CashierPanelWindow();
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
	public CashierPanelWindow() {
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
		
		JLabel lblCashierPanel = new JLabel("CASHIER PANEL");
		lblCashierPanel.setHorizontalAlignment(SwingConstants.CENTER);
		lblCashierPanel.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblCashierPanel.setBounds(111, 11, 256, 46);
		panel.add(lblCashierPanel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(204, 255, 255));
		panel_1.setBorder(new LineBorder(new Color(51, 51, 102), 2, true));
		panel_1.setBounds(10, 90, 475, 302);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnNewButton = new JButton("CREATE INVOICE");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				CreateInvoice createInvoice = new CreateInvoice();
				createInvoice.setVisible(true);
                //Invoice invoice = new Invoice(); 
			}
		});
		btnNewButton.setForeground(new Color(153, 0, 153));
		btnNewButton.setBackground(UIManager.getColor("Button.background"));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(109, 35, 250, 31);
		panel_1.add(btnNewButton);
		
		JButton btnLogOut = new JButton("LOG OUT");
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int dialogButton = JOptionPane.showConfirmDialog(null, "Are You Sure?", "CONFIRMATION DIALOG", JOptionPane.YES_NO_OPTION);
				if(dialogButton == JOptionPane.YES_OPTION) {
					dispose();
					CashierLoginWindow cashierLogin = new CashierLoginWindow();
					cashierLogin.setVisible(true);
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
