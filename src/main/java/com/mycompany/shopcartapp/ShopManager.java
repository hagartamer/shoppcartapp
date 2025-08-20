package com.mycompany.shopcartapp; 
import java.util.*;

public class ShopManager {
    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    public Product findProductById(int id) {
        return products.get(id);
    }

    public void showCatalog() {
        System.out.println(" Available Products:");
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }
}
