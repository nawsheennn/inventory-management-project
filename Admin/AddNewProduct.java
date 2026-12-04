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
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JSeparator;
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

public class AddNewProduct extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldProductName;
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
	private Movie movie;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddNewProduct frame = new AddNewProduct();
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
	public AddNewProduct() {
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
		
		JLabel lblProductInformation = new JLabel("PRODUCT INFORMATION");
		lblProductInformation.setForeground(new Color(153, 0, 102));
		lblProductInformation.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblProductInformation.setHorizontalAlignment(SwingConstants.CENTER);
		lblProductInformation.setBounds(154, 11, 239, 22);
		panel_1.add(lblProductInformation);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(0, 0, 0));
		separator.setBounds(10, 44, 492, 2);
		panel_1.add(separator);
		
		JLabel lblProductName = new JLabel("Name");
		lblProductName.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblProductName.setBounds(10, 57, 62, 22);
		panel_1.add(lblProductName);
		
		JLabel lblProductId = new JLabel("Product ID");
		lblProductId.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblProductId.setBounds(10, 105, 94, 22);
		panel_1.add(lblProductId);
		
		JLabel lblPrice = new JLabel("Price");
		lblPrice.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblPrice.setBounds(10, 144, 49, 22);
		panel_1.add(lblPrice);
		
		JLabel lblGenre = new JLabel("Genre");
		lblGenre.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblGenre.setBounds(10, 184, 55, 22);
		panel_1.add(lblGenre);
		
		JLabel lblYearPublished = new JLabel("Year Published");
		lblYearPublished.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblYearPublished.setBounds(10, 228, 135, 22);
		panel_1.add(lblYearPublished);
		
		JLabel lblDiscount = new JLabel("Discount");
		lblDiscount.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblDiscount.setBounds(10, 271, 80, 22);
		panel_1.add(lblDiscount);
		
		JLabel lblCategory = new JLabel("Category");
		lblCategory.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblCategory.setBounds(10, 314, 83, 22);
		panel_1.add(lblCategory);
		
		JLabel lblDevArtDir = new JLabel("Developer");
		lblDevArtDir.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblDevArtDir.setBounds(10, 356, 135, 22);
		panel_1.add(lblDevArtDir);
		
		textFieldDevArtDir = new JTextField();
		textFieldDevArtDir.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldDevArtDir.setColumns(10);
		textFieldDevArtDir.setBounds(135, 356, 255, 22);
		panel_1.add(textFieldDevArtDir);
		
		JLabel lblNumberOfItems = new JLabel("Number Of Items Stocked");
		lblNumberOfItems.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNumberOfItems.setBounds(10, 400, 222, 22);
		panel_1.add(lblNumberOfItems);
		
		textFieldProductName = new JTextField();
		textFieldProductName.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldProductName.setBounds(82, 57, 308, 22);
		panel_1.add(textFieldProductName);
		textFieldProductName.setColumns(10);
		
		textFieldProductID = new JTextField();
		textFieldProductID.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldProductID.setColumns(10);
		textFieldProductID.setBounds(109, 105, 123, 22);
		panel_1.add(textFieldProductID);
		
		textFieldPrice = new JTextField();
		textFieldPrice.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldPrice.setColumns(10);
		textFieldPrice.setBounds(69, 144, 116, 22);
		panel_1.add(textFieldPrice);
		
		textFieldGenre = new JTextField();
		textFieldGenre.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldGenre.setColumns(10);
		textFieldGenre.setBounds(69, 184, 160, 22);
		panel_1.add(textFieldGenre);
		
		textFieldYearPublished = new JTextField();
		textFieldYearPublished.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldYearPublished.setColumns(10);
		textFieldYearPublished.setBounds(149, 228, 100, 22);
		panel_1.add(textFieldYearPublished);
		
		textFieldDiscount = new JTextField();
		textFieldDiscount.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldDiscount.setColumns(10);
		textFieldDiscount.setBounds(100, 271, 83, 22);
		panel_1.add(textFieldDiscount);
		
		JComboBox comboBoxCategory = new JComboBox();
		comboBoxCategory.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String category = comboBoxCategory.getSelectedItem().toString();
				textFieldCategory.setText(category);
				if (category.equals("Game")) {
					lblDevArtDir.setText("Developer");
				}
				else if(category.equals("Music")) {
					lblDevArtDir.setText("Artist Name");
				}
				else if (category.equals("Movie")) {
					lblDevArtDir.setText("Director");
				}
			}
		});
		comboBoxCategory.setModel(new DefaultComboBoxModel(new String[] {"Game", "Music", "Movie"}));
		comboBoxCategory.setFont(new Font("Tahoma", Font.BOLD, 16));
		comboBoxCategory.setBounds(240, 314, 123, 22);
		panel_1.add(comboBoxCategory);
		
		textFieldItemsStocked = new JTextField();
		textFieldItemsStocked.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldItemsStocked.setColumns(10);
		textFieldItemsStocked.setBounds(242, 400, 83, 22);
		panel_1.add(textFieldItemsStocked);
		
		textFieldCategory = new JTextField();
		textFieldCategory.setText("Game");
		textFieldCategory.setEditable(false);
		textFieldCategory.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldCategory.setColumns(10);
		textFieldCategory.setBounds(103, 314, 100, 22);
		panel_1.add(textFieldCategory);
		
		JButton btnAddProduct = new JButton("ADD PRODUCT TO INVENTORY");
		btnAddProduct.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			
				String name = textFieldProductName.getText();
				int productId = Integer.parseInt(textFieldProductID.getText());
				double price = Double.parseDouble(textFieldPrice.getText());
				String genre = textFieldGenre.getText();
				int yearPublished = Integer.parseInt(textFieldYearPublished.getText());
				double discount = Double.parseDouble(textFieldDiscount.getText());
				int numberOfItemsStocked = Integer.parseInt(textFieldItemsStocked.getText());
				String category = textFieldCategory.getText();
				String developer = null;
				String artistName = null;
				String director = null;
				
				try {
					if(category.equals("Game")) {
						developer = textFieldDevArtDir.getText();
						game = new Game(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked, developer);
						Inventory.getInstance().addItem(game);
						updateProductInfoInFile(game);
					}
					else if (category.equals("Music")) {
						artistName = textFieldDevArtDir.getText();
						music = new Music(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked, artistName);
						Inventory.getInstance().addItem(music);
						updateProductInfoInFile(music);
					}
					else if (category.equals("Movie")){
						director = textFieldDevArtDir.getText();
						movie = new Movie(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked, director);
						Inventory.getInstance().addItem(movie);
						updateProductInfoInFile(movie);
					}
				}
				catch (Exception e) {
					JOptionPane.showMessageDialog(null, "Object Creation Failed!!", "WARNING!!", JOptionPane.WARNING_MESSAGE);
				}
				
				textFieldProductName.setText(null);
				textFieldProductID.setText(null);
				textFieldPrice.setText(null);
				textFieldGenre.setText(null);
				textFieldYearPublished.setText(null);
				textFieldDiscount.setText(null);
				textFieldItemsStocked.setText(null);
				comboBoxCategory.setSelectedIndex(0);
				textFieldDevArtDir.setText(null);
				
			}
		});
		btnAddProduct.setBackground(UIManager.getColor("Button.background"));
		btnAddProduct.setForeground(new Color(102, 0, 204));
		btnAddProduct.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAddProduct.setBounds(10, 471, 319, 31);
		panel_1.add(btnAddProduct);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(new Color(0, 0, 0));
		separator_1.setBounds(10, 433, 492, 2);
		panel_1.add(separator_1);
		
		JButton btnGoBack = new JButton("GO BACK");
		btnGoBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
				AdminPanelWindow adminPanel = new AdminPanelWindow();
				adminPanel.setVisible(true);
			}
		});
		btnGoBack.setForeground(new Color(102, 0, 204));
		btnGoBack.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnGoBack.setBackground(UIManager.getColor("Button.background"));
		btnGoBack.setBounds(379, 471, 123, 31);
		panel_1.add(btnGoBack);
		
	}
	
	public void updateProductInfoInFile(StockableProduct sp) {
		String fileName = null;
		String productInfo = "";
		
		if(sp instanceof Game) {
			fileName = "Game.txt";
			Game game = (Game)sp;
			productInfo = "Name: " + game.getName() + "\n" + "Product Id: " + game.getProductId() + "\n" + "Price: " + game.getPrice() + "\n" + 
					"Genre: " + game.getGenre() + "\n" + "Year of Publish: " + game.getYearPublished() + "\n" + "Discount: " + game.getDiscount() + "\n" +
							"No of Items Stocked: " + game.getNumberOfItemsStocked() + "\n" + "Developer: " + game.getDeveloper() + "\n";
		}
		else if (sp instanceof Music) {
			fileName = "Music.txt";
			Music music = (Music)sp;
			productInfo = "Name: " + music.getName() + "\n" + "Product Id: " + music.getProductId() + "\n" + "Price: " + music.getPrice() + "\n" + 
					"Genre: " + music.getGenre() + "\n" + "Year of Publish: " + music.getYearPublished() + "\n" + "Discount: " + music.getDiscount() + "\n" +
							"No of Items Stocked: " + music.getNumberOfItemsStocked() + "\n" + "Developer: " + music.getArtistName() + "\n";
		}
		else if (sp instanceof Movie) {
			fileName = "Movie.txt";
			Movie movie = (Movie)sp;
			productInfo = "Name: " + movie.getName() + "\n" + "Product Id: " + movie.getProductId() + "\n" + "Price: " + movie.getPrice() + "\n" + 
					"Genre: " + movie.getGenre() + "\n" + "Year of Publish: " + movie.getYearPublished() + "\n" + "Discount: " + movie.getDiscount() + "\n" +
							"No of Items Stocked: " + movie.getNumberOfItemsStocked() + "\n" +"Developer: " + movie.getDirector() + "\n";
		}
		
		File file = new File(fileName);
		FileWriter fw = null;
		BufferedWriter bw = null;
		PrintWriter pw = null;
				 
		
		try {
			fw = new FileWriter(file, true);
			bw = new BufferedWriter(fw);
			pw = new PrintWriter(bw);
			pw.println(productInfo);
		}
		catch (FileNotFoundException ex) {
			ex.printStackTrace();
		}
		catch (IOException ex) {
			ex.printStackTrace();
		}
		finally {
			pw.close();
		}
	}
}
