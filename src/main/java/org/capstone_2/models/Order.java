package org.capstone_2.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> items;
    private LocalDateTime createdAt;

    public Order() {
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    public List<Product> getItems() {
        return items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void addItem(Product product) {
        items.add(product);
    }

    public void removeItem(Product product) {
        items.remove(product);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getTotal() {
        double total = 0.0;
        for (Product product : items) {
            total += product.getPrice();
        }
        return total;
    }

    public String getDetails() {
        String details = "ORDER DETAILS\n";

        for (Product product : items) {
            details += product.getDetails();
            details += "\n------------------------\n";
        }

        details += String.format("Total: $%.2f", getTotal());

        return details;
    }

}
