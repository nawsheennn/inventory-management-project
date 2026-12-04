package Main;
public abstract class StockableProduct extends Product implements Stockable{
    int numberOfItemsStocked;

    public StockableProduct(String name, int productId, double price, String genre, int yearPublished, double discount,
            int numberOfItemsStocked) {
        super(name, productId, price, genre, yearPublished, discount);
        this.numberOfItemsStocked = numberOfItemsStocked;
    }

    public StockableProduct(StockableProduct p) {
        super(p.getName(), p.getProductId(), p.getPrice(), p.getGenre(), p.getYearPublished(), p.getDiscount());
        this.numberOfItemsStocked = p.numberOfItemsStocked;
    } //added this constructor to use sortByPrice method in inventory class

    public int getNumberOfItemsStocked() {
        return numberOfItemsStocked;
    }

    public void setNumberOfItemsStocked(int numberOfItemsStocked) {
        this.numberOfItemsStocked = numberOfItemsStocked;
    }

    /*@Override
    public String toString() {
        return "StockableProduct [numberOfItemsStocked=" + numberOfItemsStocked + "]";
    }*/

    @Override
    public String toString() {
        return super.toString() + ", numberOfItemsStocked=" + getNumberOfItemsStocked();
    }

    public void addStock (int num) {
        numberOfItemsStocked = numberOfItemsStocked + num;
    }

    public void removeStock (int num) {
        numberOfItemsStocked = numberOfItemsStocked - num;
    }

    public void editStock (int num) {
        numberOfItemsStocked = num;
    }
}