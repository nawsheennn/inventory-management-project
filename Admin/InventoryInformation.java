package Admin;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.border.LineBorder;

import Main.*;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JSeparator;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import java.awt.SystemColor;

public class InventoryInformation extends JFrame {

	private JPanel contentPane;
	private JRadioButton rdbtnGame;
	private JRadioButton rdbtnMusic;
	private JRadioButton rdbtnMovie;

	private Inventory inventory = Inventory.getInstance();
	private Game game;
	private Music music;
	private Movie movie;
	private String productInfo = "";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InventoryInformation frame = new InventoryInformation();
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
	public InventoryInformation() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 580, 468);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(51, 204, 102));
		contentPane.setBorder(new LineBorder(new Color(0, 51, 51), 2, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 255));
		panel.setBorder(new LineBorder(new Color(51, 0, 255), 2, true));
		panel.setBounds(10, 11, 544, 407);
		contentPane.add(panel);
		panel.setLayout(null);

		JPanel panel_1 = new JPanel();
		panel_1.setBounds(10, 11, 524, 51);
		panel_1.setBackground(new Color(255, 204, 153));
		panel_1.setBorder(new LineBorder(new Color(102, 0, 51), 2, true));
		panel.add(panel_1);
		panel_1.setLayout(null);

		JLabel lblNewLabel = new JLabel("INVENTORY INFORMATION");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
		lblNewLabel.setBounds(61, 11, 421, 29);
		panel_1.add(lblNewLabel);

		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 204, 204));
		panel_2.setBorder(new LineBorder(new Color(153, 0, 255), 2, true));
		panel_2.setBounds(10, 67, 524, 329);
		panel.add(panel_2);
		panel_2.setLayout(null);

		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 11, 219, 307);
		panel_3.setBackground(new Color(255, 255, 204));
		panel_3.setBorder(new LineBorder(new Color(51, 204, 51), 2, true));
		panel_2.add(panel_3);
		panel_3.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("CHOOSE CATEGORY");
		lblNewLabel_1.setBounds(9, 11, 200, 24);
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		panel_3.add(lblNewLabel_1);

		JSeparator separator = new JSeparator();
		separator.setBounds(202, 163, 1, 2);
		panel_3.add(separator);

		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(new Color(0, 0, 0));
		separator_1.setBounds(10, 46, 199, 2);
		panel_3.add(separator_1);

		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new LineBorder(new Color(0, 153, 204), 2, true));
		panel_4.setBackground(new Color(153, 204, 204));
		panel_4.setBounds(239, 11, 275, 307);
		panel_2.add(panel_4);
		panel_4.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(UIManager.getBorder("ScrollPane.border"));
		scrollPane.setFont(new Font("Tahoma", Font.PLAIN, 18));
		scrollPane.setBounds(10, 11, 255, 285);
		panel_4.add(scrollPane);

		JTextArea textAreaInventoryInformation = new JTextArea();
		textAreaInventoryInformation.setFont(new Font("Montserrat", Font.PLAIN, 14));
		scrollPane.setViewportView(textAreaInventoryInformation);


		rdbtnGame = new JRadioButton("GAME");
		rdbtnGame.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				rdbtnMusic.setSelected(false);
				rdbtnMovie.setSelected(false);
				textAreaInventoryInformation.setText(null);
				if(rdbtnGame.isSelected()) {
					for(StockableProduct product : inventory) {
						if(product instanceof Game) {
							game = (Game)product;
							productInfo = "Name: " + game.getName() + "\n" + "Product ID: " + game.getProductId() + "\n" + 
									"Price: " + game.getPrice() + "\n" + "Genre: " + game.getGenre() + "\n" +
									"Year of Published: " + game.getYearPublished() + "\n" + "Discount: " + game.getDiscount() + 
									"\n" + "No of Item Stocked: " + game.getNumberOfItemsStocked() + "\n" + "Developer: " + 
									game.getDeveloper() + "\n\n";
							textAreaInventoryInformation.append(productInfo);
							
						}
					}
					//It will put the scroll bar to top
					textAreaInventoryInformation.setCaretPosition(0);
				}
			}
		});
		rdbtnGame.setBackground(Color.CYAN);
		rdbtnGame.setFont(new Font("Tahoma", Font.BOLD, 18));
		rdbtnGame.setBounds(20, 59, 93, 23);
		panel_3.add(rdbtnGame);

		rdbtnMusic = new JRadioButton("MUSIC");
		rdbtnMusic.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rdbtnGame.setSelected(false);
				rdbtnMovie.setSelected(false);
				textAreaInventoryInformation.setText(null);
				if(rdbtnMusic.isSelected()) {
					for(StockableProduct product : inventory) {
						if(product instanceof Music) {
							music = (Music)product;
							productInfo = "Name: " + music.getName() + "\n" + "Product ID: " + music.getProductId() + "\n" + 
									"Price: " + music.getPrice() + "\n" + "Genre: " + music.getGenre() + "\n" +
									"Year of Published: " + music.getYearPublished() + "\n" + "Discount: " + music.getDiscount() + 
									"\n" + "No of Item Stocked: " + music.getNumberOfItemsStocked() + "\n" + "Developer: " + 
									music.getArtistName() + "\n\n";
							textAreaInventoryInformation.append(productInfo);		
						}
					}
					//It will put the scroll bar to top
					textAreaInventoryInformation.setCaretPosition(0);
				}
			}
		});
		rdbtnMusic.setFont(new Font("Tahoma", Font.BOLD, 18));
		rdbtnMusic.setBackground(Color.CYAN);
		rdbtnMusic.setBounds(20, 96, 93, 23);
		panel_3.add(rdbtnMusic);

		rdbtnMovie = new JRadioButton("MOVIE");
		rdbtnMovie.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rdbtnGame.setSelected(false);
				rdbtnMusic.setSelected(false);
				textAreaInventoryInformation.setText(null);
				if(rdbtnMovie.isSelected()) {
					for(StockableProduct product : inventory) {
						if(product instanceof Movie) {
							movie = (Movie)product;
							productInfo = "Name: " + movie.getName() + "\n" + "Product ID: " + movie.getProductId() + "\n" + 
									"Price: " + movie.getPrice() + "\n" + "Genre: " + movie.getGenre() + "\n" +
									"Year of Published: " + movie.getYearPublished() + "\n" + "Discount: " + movie.getDiscount() + 
									"\n" + "No of Item Stocked: " + movie.getNumberOfItemsStocked() + "\n" + "Developer: " + 
									movie.getDirector() + "\n\n";
							textAreaInventoryInformation.append(productInfo);	
						}
					}
					//It will put the scroll bar to top
					textAreaInventoryInformation.setCaretPosition(0);
				}
			}
		});
		rdbtnMovie.setFont(new Font("Tahoma", Font.BOLD, 18));
		rdbtnMovie.setBackground(Color.CYAN);
		rdbtnMovie.setBounds(20, 132, 93, 23);
		panel_3.add(rdbtnMovie);

		JSeparator separator_2 = new JSeparator();
		separator_2.setForeground(new Color(0, 0, 0));
		separator_2.setBounds(9, 176, 200, 8);
		panel_3.add(separator_2);

		JButton btnGoBack = new JButton("GO BACK");
		btnGoBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AdminPanelWindow adminPanel = new AdminPanelWindow();
				adminPanel.setVisible(true);
				rdbtnGame.setSelected(false);
				rdbtnMusic.setSelected(false);
				rdbtnMovie.setSelected(false);
			}
		});
		btnGoBack.setForeground(SystemColor.textHighlight);
		btnGoBack.setBackground(UIManager.getColor("Button.background"));
		btnGoBack.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnGoBack.setBounds(44, 219, 119, 31);
		panel_3.add(btnGoBack);

	}
}
