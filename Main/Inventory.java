package Main;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;


public class Inventory implements Iterable<StockableProduct>{
    public static Inventory instance;
    private ArrayList <StockableProduct> items = new ArrayList <StockableProduct> ();

    /*public Inventory(ArrayList<StockableProduct> items) {
        this.items = items;
    }*/

    private Inventory() {
		
	}

	public static Inventory getInstance() {
		if(instance == null) {
			instance = new Inventory();
		}
		return instance;
	}

    public void addItem (StockableProduct product){
        items.add(product);
    }

    public void removeItem (int productId){
        /*items.forEach(
            (element) -> 
            {
                if (element.getProductId() == productId)
                {
                    items.remove(element);
                }
            }
        );*/
        for (StockableProduct element: items){
            if (element.getProductId() == productId){
                items.remove(element);
            }
        }
    }

    public StockableProduct getItem (int productId){
        for (StockableProduct element: items){
            if (element.getProductId() == productId){
                //element.setNumberOfItemsStocked(element.getNumberOfItemsStocked()-1);
                element.removeStock(1);
                return items.get(items.indexOf(element));
            }
        }
        return null;
    }

    public void addProductStock (int productId, int numberOfNewStock){
        for (StockableProduct element: items){
            if (element.getProductId() == productId){
                element.addStock(numberOfNewStock);
            }
        }
    }

    public void sortByPrice(){
        for (int i = 0; i < items.size() - 1; i++) {
            for (int j = 0; j < items.size() - i - 1; j++) {
                if (items.get(j).getPrice() > items.get(j+1).getPrice()) {
                    Collections.swap(items, j, j+1);
                    /*StockableProduct temp = new StockableProduct(items.get(j));
                    new Stoc temp = item[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;*/
                }
            }
        }
    }

    public void sortByAvailableStock(){
        for (int i = 0; i < items.size() - 1; i++) {
            for (int j = 0; j < items.size() - i - 1; j++) {
                if (items.get(j).getNumberOfItemsStocked() > items.get(j+1).getNumberOfItemsStocked()) {
                    Collections.swap(items, j, j+1);
                }
            }
        }
    }

    @Override
	public Iterator<StockableProduct> iterator() {
		return items.iterator();
	}
    /*public int compare (StockableProduct a, StockableProduct b){
        if (a.getPrice() > b.getPrice()){
                return 1;
        }
        else if (a.getPrice() < b.getPrice()){
            return -1;
        }
        else return 0;
    }*/

    /*public static void SortByPrice(){
        //Collections.sort (items, compare());
        List.sort(compare());
    }*/
}
