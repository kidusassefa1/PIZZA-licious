package org.capstone_2.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Maintains the products in a customer order in insertion order and calculates the total price.
 */
public class Order {
    private List<Product> items;
    private LocalDateTime createdAt;

    /**
     * Starts an empty order and records its creation time.
     */
    public Order() {
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Provides the products in insertion order.
     *
     * @return the underlying list of ordered products
     */
    public List<Product> getItems() {
        return items;
    }

    /**
     * Retrieves the time the order was started.
     *
     * @return the creation date and time
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Appends a product to the order.
     *
     * @param product product to add
     */
    public void addItem(Product product) {
        items.add(product);
    }

    /**
     * Removes the first matching product from the order, if present.
     *
     * @param product product to remove
     */
    public void removeItem(Product product) {
        items.remove(product);
    }

    /**
     * Checks whether the order contains any products.
     *
     * @return {@code true} if no products have been added or remain
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Sums the current prices of all products using a stream.
     *
     * @return total order price in dollars
     */
    public double getTotal() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    /**
     * Formats the products in order and appends the total price.
     *
     * @return formatted order details
     */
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
