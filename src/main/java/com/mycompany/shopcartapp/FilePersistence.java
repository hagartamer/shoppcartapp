package com.mycompany.shopcartapp;
import java.io.*;
import java.util.List;

public class FilePersistence {
    public static void saveCart(List<CartItem> cartItems, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (CartItem item : cartItems) {
                writer.write(item.getProduct().getId() + "," + item.getQuantity());
                writer.newLine();
            }
        }
    }

    public static void loadCart(Cart cart, ShopManager manager, String filename) throws Exception {
        cart.clear(); 

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int productId = Integer.parseInt(parts[0]);
                int qty = Integer.parseInt(parts[1]);
                Product p = manager.findProductById(productId);
                if (p != null) {
                    cart.addItem(p, qty);
                }
            
            }
    
        }
    }
   

}
