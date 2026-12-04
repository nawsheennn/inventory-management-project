package Main;
public class Game extends StockableProduct {
    private String developer;

    public Game(String name, int productId, double price, String genre, int yearPublished, double discount,
            int numberOfItemsStocked, String developer) {
        super(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked);
        this.developer = developer;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    @Override
    public String toString() {
        return super.toString() + ", Game [developer=" + getDeveloper() + "]";
    }

    /*public String getInfo() {
        return "Game name=" + getName() + ", product Id=" + getProductId() + ", price=" + getPrice() + 
        ", genre=" + getGenre() + ", year published=" + getYearPublished() + ", discount=" + getDiscount() 
        + ", developer=" + getDeveloper();
    }*/

    public String getInfo() {
        return "Name: " + getName() + "\nProduct Id: " + getProductId() + "\nPrice: " + getPrice() + 
        "\nGenre: " + getGenre() + "\nYear of Publish: " + getYearPublished() + "\nDiscount: " + getDiscount() 
        + "\nNo of Items Stocked: " + getNumberOfItemsStocked() + "\nDeveloper: " + getDeveloper();
    }
}
