package Main;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class Invoice {
    private ArrayList <Product> items;// = new ArrayList <Product> ();
    private LocalDateTime date;

    /*public Invoice (ArrayList <Product> items){
        this.items = items;
        //date = new localDateTime();
        date = LocalDateTime.now();
    }*/

    public Invoice() {
		items = new ArrayList<Product>();
		date = LocalDateTime.now();
	}
    
    public String getLocalDateTime() {
		DateTimeFormatter form = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String formattedDate = date.format(form);
		return formattedDate;
	}

    /*public String getLocalDateTime(){
        return date.toString();
    }*/

    public void addProduct (Product product){
        items.add(product);
        StockableProduct sp = (StockableProduct) product;
        sp.removeStock(1);
    }

    public void removeProduct (Product product){
        items.remove(product);
        StockableProduct sp = (StockableProduct) product;
        sp.addStock(1);
    }

    public double calculatePriceWithoutDiscount (){
        double total = 0.0;
        for (Product element: items){
            total = total + element.getPrice();
        }
        return total;
    }

    public boolean isFullHouseDiscountAvailable(){
        int[] arr = {0, 0, 0};
        for (Product element: items){
            if (element instanceof Music){
                ++arr[0];
            }
            else if (element instanceof Movie){
                ++arr[1];
            }
            else {++arr[2];}
        }
        if (arr[0]>=2 && arr[1]>=2 && arr[2]>=2){
            return true;
        }
        else return false;
    }

    public double calculateDiscountedPrice(){
        double regularDiscount = 0.0;
        for (Product element: items){
            regularDiscount = regularDiscount + element.getDiscount();
        }

        double fullHouseDiscount = 0.0;
        if (isFullHouseDiscountAvailable() == true){
            fullHouseDiscount = 0.5*calculatePriceWithoutDiscount();
        }

        if (regularDiscount > fullHouseDiscount){
            return calculatePriceWithoutDiscount() - regularDiscount;
        }
        else{
            return calculatePriceWithoutDiscount() - fullHouseDiscount;
        }
    }
   
    public String getInvoice() {
        String str = getLocalDateTime() + "\n";
        for (Product element: items){
            str = str.concat("Name:" + element.getName() + ", Price:" + element.getPrice() + "\n");
        }

        str = str.concat("Total Price: " + calculatePriceWithoutDiscount() + "\n");
        str = str.concat("Price after Discount: " + calculateDiscountedPrice());
        return str;
    }
}
