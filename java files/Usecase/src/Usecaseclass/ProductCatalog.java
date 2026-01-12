package Usecaseclass;
import java.util.HashMap;
public class ProductCatalog {
	 private HashMap<Integer, Double> productMap;

	    public ProductCatalog() {
	        productMap = new HashMap<Integer, Double>();
	    }

	    public void addProduct(int id, double price) {
	        productMap.put(id, price);
	    }

	    public HashMap<Integer, Double> getProductDetails() {
	        return productMap;
	    }
	}


