package productmanagement;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static ProductDatabase instance;

    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static synchronized ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }


    //Create
    public void addProduct(Product product) {
        products.add(product);
    }

    //Read
    public List<Product> getAllProducts() {
        return products;
    }

    //Tìm kiếm theo ID
    public Product getProductById(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Delete
    public boolean deleteProduct(String id) {
        Product p = getProductById(id);
        if (p != null) {
            products.remove(p);
            return true;
        }
        return false;
    }
}