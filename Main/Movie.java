package Main;
public class Movie extends StockableProduct {
    private String director;

    public Movie(String name, int productId, double price, String genre, int yearPublished, double discount,
            int numberOfItemsStocked, String director) {
        super(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked);
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String toString() {
        return super.toString() + ", Movie [director=" + getDirector() + "]";
    }

    public String getInfo() {
        return "Movie name=" + getName() + ", product Id=" + getProductId() + ", price=" + getPrice() + 
        ", genre=" + getGenre() + ", year published=" + getYearPublished() + ", discount=" + getDiscount() 
        + ", director=" + getDirector();
    }
}
