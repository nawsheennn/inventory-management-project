package Main;
public class Music extends StockableProduct {
    private String artistName;

    public Music (String name, int productId, double price, String genre, int yearPublished, double discount,
            int numberOfItemsStocked, String artistName) {
        super(name, productId, price, genre, yearPublished, discount, numberOfItemsStocked);
        this.artistName = artistName;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName (String artistNameString) {
        this.artistName = artistNameString;
    }

    @Override
    public String toString() {
        return super.toString() + ", Music [artistName =" + getArtistName() + "]";
    }

    public String getInfo() {
        return "Music name=" + getName() + ", product Id=" + getProductId() + ", price=" + getPrice() + 
        ", genre=" + getGenre() + ", year published=" + getYearPublished() + ", discount=" + getDiscount() 
        + ", artist=" + getArtistName();
    }
}
