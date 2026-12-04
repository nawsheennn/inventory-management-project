package Admin;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import Main.*;

public class LoadAllProducts {

	private Game game;
	private Movie movie;
	private Music music;
	private StockableProduct sp;
	private Inventory inventory;
	private String name;
	private int productId;
	private double price;
	private String genre;
	private int yearOfPublish;
	private double discount;
	private int numberOfItemsStocked;
	private String developer;
	private String artistName;
	private String director;
	
	public void loadGame() {
		File gameFile = new File("Game.txt");
		FileReader fr = null;
		BufferedReader br = null;

		
		inventory = Inventory.getInstance();

		try {
			fr = new FileReader(gameFile);
			br = new BufferedReader(fr);
			String line;
			String[] values;

			while((line = br.readLine()) != null) {
				values = line.split(":");
				if(!line.isEmpty()) {
					if(values[0].equalsIgnoreCase("Name")) {
						name = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Product Id")) {
						productId = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Price")) {
						price = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Genre")) {
						genre = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Year of Publish")) {
						yearOfPublish = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Discount")) {
						discount = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Number of Items Stocked")) {
						numberOfItemsStocked = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Developer")) {
						developer = values[1].trim();
						game = new Game(name, productId, price, genre, yearOfPublish, discount, numberOfItemsStocked, developer);
						inventory.addItem(game);
					}
				}

			}
		}
		catch (FileNotFoundException ex) {
			ex.printStackTrace();
		}
		catch (IOException ex) {
			ex.printStackTrace();
		}	

	}
	
	public void loadMusic() {
		File musicFile = new File("Music.txt");
		FileReader fr = null;
		BufferedReader br = null;

		
		inventory = Inventory.getInstance();

		try {
			fr = new FileReader(musicFile);
			br = new BufferedReader(fr);
			String line;
			String[] values;

			while((line = br.readLine()) != null) {
				values = line.split(":");
				if(!line.isEmpty()) {
					if(values[0].equalsIgnoreCase("Name")) {
						name = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Product Id")) {
						productId = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Price")) {
						price = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Genre")) {
						genre = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Year of Publish")) {
						yearOfPublish = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Discount")) {
						discount = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Number of Items Stocked")) {
						numberOfItemsStocked = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Artist Name")) {
						artistName = values[1].trim();
						music = new Music(name, productId, price, genre, yearOfPublish, discount, numberOfItemsStocked, artistName);
						inventory.addItem(music);
					}
				}

			}
		}
		catch (FileNotFoundException ex) {
			ex.printStackTrace();
		}
		catch (IOException ex) {
			ex.printStackTrace();
		}	

	}
	
	public void loadMovie() {
		File movieFile = new File("Movie.txt");
		FileReader fr = null;
		BufferedReader br = null;

		
		inventory = Inventory.getInstance();

		try {
			fr = new FileReader(movieFile);
			br = new BufferedReader(fr);
			String line;
			String[] values;

			while((line = br.readLine()) != null) {
				values = line.split(":");
				if(!line.isEmpty()) {
					if(values[0].equalsIgnoreCase("Name")) {
						name = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Product Id")) {
						productId = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Price")) {
						price = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Genre")) {
						genre = values[1].trim();
					}
					else if (values[0].equalsIgnoreCase("Year of Publish")) {
						yearOfPublish = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Discount")) {
						discount = Double.parseDouble(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Number of Items Stocked")) {
						numberOfItemsStocked = Integer.parseInt(values[1].trim());
					}
					else if (values[0].equalsIgnoreCase("Director")) {
						director = values[1].trim();
						movie = new Movie(name, productId, price, genre, yearOfPublish, discount, numberOfItemsStocked, director);
						inventory.addItem(movie);
					}
				}

			}
		}
		catch (FileNotFoundException ex) {
			ex.printStackTrace();
		}
		catch (IOException ex) {
			ex.printStackTrace();
		}
		finally {
			try {
				fr.close();
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}
	
	
}