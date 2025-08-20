package com.mycompany.shopcartapp;
import java.util.*;

public class Shopcartapp {
    public static void main(String[] args) {
        ShopManager manager = new ShopManager();
        
        Cart cart = new Cart();
        Scanner input = new Scanner(System.in);

        // Sample Products
        manager.addProduct(new Product(1, " Phone", 2500, 10));
        manager.addProduct(new Product(2, " Laptop", 5500, 5));
        manager.addProduct(new Product(3, " Charger", 250, 20));
        manager.addProduct(new Product(4, " Smart watch", 200, 40));
        manager.addProduct(new Product(5, " Headphone", 500, 10));
        
        while (true) {
            System.out.println("\n Menu:");
            System.out.println("1. View Catalog");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Item");
            System.out.println("5. Save Cart");
            System.out.println("6. Load Cart");
            System.out.println("0. Exit");

            int choice = input.nextInt();
            switch (choice) {
                case 1 -> manager.showCatalog();
                case 2 -> {
                    System.out.print("Enter Product ID: ");
                    int id = input.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = input.nextInt();
                    Product p = manager.findProductById(id);
                    
                    
                    if (p != null) {
                        try{
                       
                        cart.addItem(p, qty);
                        System.out.println(" Added to cart.");
                    }
                    catch (InsufficientStockException e) {
                     System.out.println("out of stock " + e.getMessage()); 
        }
    }
                    
                    else {
                        System.out.println(" Product not found.");
                    }
                }
                case 3 -> cart.viewCart();
                case 4 -> {
                    System.out.print("Enter Product ID to remove: ");
                    int id = input.nextInt();
                    cart.removeItem(id);
                }
                case 5 -> {
                    try {
                        FilePersistence.saveCart(cart.getItems(), "cart.txt");
                        System.out.println(" Cart saved.");
                    } catch (Exception e) {
                        System.out.println(" Error saving cart: " + e.getMessage());
                    }
                }
                case 6 -> {
                      
                    try {
                        FilePersistence.loadCart(cart, manager, "cart.txt");
                        System.out.println("Cart loaded.");
                    } catch (Exception e) {
                        System.out.println("Error loading cart: " + e.getMessage());
                    }
                   
                   
                }
                case 0 -> {
                    System.out.println(" bye");
                    return;
                }
                default -> System.out.println(" Invalid option.");
            }
        }
    }
}
