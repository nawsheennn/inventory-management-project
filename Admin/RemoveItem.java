package Admin;
import java.lang.String.*;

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
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.awt.event.ActionEvent;

import Main.*;

public class RemoveItem extends JFrame {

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
					RemoveItem frame = new RemoveItem();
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
	public RemoveItem() {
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
		
		JButton btnRemoveItem = new JButton("REMOVE ITEM FROM INVENTORY");
		btnRemoveItem.addActionListener(new ActionListener() {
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
						Product p = (Product) game;

                        String fileName = "Game.txt";
                        File file = new File(fileName);
						JOptionPane.showMessageDialog(null, file.exists()
						, "Does file exist!!", JOptionPane.WARNING_MESSAGE);
                        /*FileReader fr = new FileReader(file);
			            BufferedReader br = new BufferedReader(fr);*/

						/*JOptionPane.showMessageDialog(null, "meoww"
						, "Testing!!", JOptionPane.WARNING_MESSAGE); */ //reaches here

                        //String line;
			            String full_file = "";
						Scanner input = new Scanner (file);

						while (input.hasNextLine()){
							full_file = full_file.concat(input.nextLine() + "\n");
							//System.out.println(input.nextLine());
						}

						/*JOptionPane.showMessageDialog(null, "meoww"
						, "Testing!!", JOptionPane.WARNING_MESSAGE);*/ //reaches here

                        /*while ((line = br.readLine()) == null){
                            //full_file = full_file.concat(line + "\n");
							full_file = full_file.concat(line);
							full_file = full_file.concat("\n");
                        }*/
						
						/*JOptionPane.showMessageDialog(null, "meoww"
						, "Testing!!", JOptionPane.WARNING_MESSAGE);*/ //doesnt reach here

                        String info = game.getInfo();
						System.out.println("Info of item:\n" + info);
                        Inventory.getInstance().removeItem(p.getProductId());

                        System.out.println("File string before editing:\n" + full_file);
						//full_file.replaceFirst(info, "SAD");
						String newStr = full_file.replace(info, "");
						System.out.println("File string after editing:\n" + newStr);

						/*JOptionPane.showMessageDialog(null, "meoww"
						, "Testing!!", JOptionPane.WARNING_MESSAGE);*/ //doesnt reach here

                        FileWriter fw = new FileWriter(file, false);
			            BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter pw = new PrintWriter (bw);

                        pw.print(newStr);
						//fw.write("happi happi");
						//fw.write(full_file);

						//br.close();
						//fr.close();
						//fw.close();
						//bw.close();
                        pw.close();
					}

                    else if(category.equals("Music")) {
						developer = textFieldDevArtDir.getText();
						music = new Music(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked, developer);
						Product p = (Product) music;

                        String fileName = "Music.txt";
                        File file = new File(fileName);
                        FileReader fr = new FileReader(file);
			            BufferedReader br = new BufferedReader(fr);

                        String line;
			            String full_file = null;

                        while ((line = br.readLine()) != null){
                            full_file = full_file.concat(line + "\n");
                        }

                        String info = music.getInfo();
                        Inventory.getInstance().removeItem(p.getProductId());

                        full_file.replaceFirst(info, "");

                        FileWriter fw = new FileWriter(file, false);
			            BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter pw = new PrintWriter (bw);

                        pw.print(full_file);

                        br.close();
                        pw.close();
					}

                    else if(category.equals("Movie")) {
						developer = textFieldDevArtDir.getText();
						movie = new Movie(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked, developer);
						Product p = (Product) movie;

                        String fileName = "Movie.txt";
                        File file = new File(fileName);
                        FileReader fr = new FileReader(file);
			            BufferedReader br = new BufferedReader(fr);

                        String line;
			            String full_file = null;

                        while ((line = br.readLine()) != null){
                            full_file = full_file.concat(line + "\n");
                        }

                        String info = movie.getInfo();
                        Inventory.getInstance().removeItem(p.getProductId());

                        full_file.replaceFirst(info, "");

                        FileWriter fw = new FileWriter(file, false);
			            BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter pw = new PrintWriter (bw);

                        pw.print(full_file);

                        br.close();
                        pw.close();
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
		btnRemoveItem.setBackground(UIManager.getColor("Button.background"));
		btnRemoveItem.setForeground(new Color(102, 0, 204));
		btnRemoveItem.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnRemoveItem.setBounds(10, 471, 319, 31);
		panel_1.add(btnRemoveItem);
		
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
}	
