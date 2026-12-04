package Cashier;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;

import Home.Home;
import Main.*;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.awt.event.ActionEvent;

public class GoToBilling extends JFrame {

	private JPanel contentPane;
	/*private JTextField textFieldProductName;
	private JTextField textFieldProductID;
	private JTextField textFieldPrice;
	private JTextField textFieldGenre;
	private JTextField textFieldYearPublished;
	private JTextField textFieldDiscount;
	private JTextField textFieldItemsStocked;
	private JTextField textFieldCategory;
	private JTextField textFieldDevArtDir;

	private StockableProduct sp;
	private Game game;
	private Music music;
	private Movie movie;*/
	
	/**
	 * Launch the application.
	 */
	/*public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddProduct frame = new AddProduct();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}*/

	/**
	 * Create the frame.
	 */
	public GoToBilling(Invoice invoice) {
		setBackground(Color.LIGHT_GRAY);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 568, 629);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(153, 204, 102));
		contentPane.setBorder(new LineBorder(new Color(0, 51, 0), 2, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 153));
		panel.setBorder(new LineBorder(new Color(102, 102, 255), 2, true));
		panel.setBounds(10, 11, 532, 568);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new LineBorder(new Color(51, 51, 0), 2, true));
		panel_1.setBackground(new Color(255, 204, 255));
		panel_1.setBounds(10, 11, 512, 546);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblInvoice = new JLabel("INVOICE");
		lblInvoice.setForeground(new Color(153, 0, 102));
		lblInvoice.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblInvoice.setHorizontalAlignment(SwingConstants.CENTER);
		lblInvoice.setBounds(154, 11, 239, 22);
		panel_1.add(lblInvoice);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(0, 0, 0));
		separator.setBounds(10, 44, 492, 2);
		panel_1.add(separator);
		
        JPanel panel_2 = new JPanel();
		panel_2.setBorder(new LineBorder(new Color(0, 153, 204), 2, true));
		panel_2.setBackground(new Color(153, 204, 204));
		panel_2.setBounds(239, 11, 275, 307);
		panel.add(panel_2);
		panel_2.setLayout(null);

        JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(UIManager.getBorder("ScrollPane.border"));
		scrollPane.setFont(new Font("Tahoma", Font.PLAIN, 18));
		scrollPane.setBounds(10, 11, 255, 285);
		panel_2.add(scrollPane);

		JTextArea textAreaInventoryInformation = new JTextArea();
		textAreaInventoryInformation.setFont(new Font("Montserrat", Font.PLAIN, 14));
		scrollPane.setViewportView(textAreaInventoryInformation);
        textAreaInventoryInformation.append(invoice.getInvoice());
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(new Color(0, 0, 0));
		separator_1.setBounds(10, 433, 492, 2);
		panel_1.add(separator_1);
		
		JButton btnGoHome = new JButton("HOME");
		btnGoHome.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				Home home = new Home();
				home.main(null);
			}
		});
		btnGoHome.setForeground(new Color(102, 0, 204));
		btnGoHome.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnGoHome.setBackground(UIManager.getColor("Button.background"));
		btnGoHome.setBounds(379, 471, 123, 31);
		panel_1.add(btnGoHome);
	}
}