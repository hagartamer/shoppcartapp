package com.mycompany.shopcartapp;
import java.util.*;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity)throws InsufficientStockException {
      if (product.getStock() < quantity) {
        throw new InsufficientStockException("|"+"product :" + product.getName() +"|"+" available amount " + product.getStock() +" "+
           "|"+ "required: " + quantity);
    }
        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                quantity += item.getQuantity();
                items.remove(item);
                break;
            }
        }
        items.add(new CartItem(product, quantity));
    }
    

    public void removeItem(int productId) {
        items.removeIf(item -> item.getProduct().getId() == productId);
    }
    public void clear() {
    items.clear(); 
}


    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (CartItem item : items) {
                System.out.println(item);
            }
            System.out.println(" Total: " + calculateTotal()+"$");
        }
    }

    public List<CartItem> getItems() {
        return items;
    }
}

