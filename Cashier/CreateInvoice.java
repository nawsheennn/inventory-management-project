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

import Main.*;

public class CreateInvoice extends JFrame {

	private JPanel contentPane;
    public Invoice invoice;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CreateInvoice frame = new CreateInvoice();
					frame.setVisible(true);
                    //invoice = new Invoice();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CreateInvoice() {

        Invoice invoice = new Invoice();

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
		
		JLabel lblCreateInvoice = new JLabel("CREATE INVOICE");
		lblCreateInvoice.setHorizontalAlignment(SwingConstants.CENTER);
		lblCreateInvoice.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblCreateInvoice.setBounds(111, 11, 256, 46);
		panel.add(lblCreateInvoice);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(204, 255, 255));
		panel_1.setBorder(new LineBorder(new Color(51, 51, 102), 2, true));
		panel_1.setBounds(10, 90, 475, 302);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnAddButton = new JButton("ADD PRODUCT");
		btnAddButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AddProduct added = new AddProduct(invoice);
				added.setVisible(true);
			}
		});
		btnAddButton.setForeground(new Color(153, 0, 153));
		btnAddButton.setBackground(UIManager.getColor("Button.background"));
		btnAddButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAddButton.setBounds(10, 180, 250, 31);
		panel_1.add(btnAddButton);

        JButton btnRemoveButton = new JButton("REMOVE PRODUCT");
		btnRemoveButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				RemoveProduct removed = new RemoveProduct(invoice);
				removed.setVisible(true);
			}
		});
		btnRemoveButton.setForeground(new Color(153, 0, 153));
		btnRemoveButton.setBackground(UIManager.getColor("Button.background"));
		btnRemoveButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnRemoveButton.setBounds(10, 250, 250, 31);
		panel_1.add(btnRemoveButton);
		
		JButton btnNextButton = new JButton("GO TO BILLING");
		btnNextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				GoToBilling billed = new GoToBilling(invoice);
				billed.setVisible(true);
			}
		});
		btnNextButton.setForeground(new Color(153, 0, 153));
		btnNextButton.setBackground(UIManager.getColor("Button.background"));
		btnNextButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNextButton.setBounds(109, 35, 250, 31);
		panel_1.add(btnNextButton);
	}
}
