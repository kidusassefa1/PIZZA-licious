package org.capstone_2.models;

/**
 * Defines the common pricing and description operations for purchasable items.
 */
public interface Product {
    /**
     * Calculates or retrieves the current product price.
     *
     * @return product price in dollars
     */
    double getPrice();
    /**
     * Provides a formatted description of the product.
     *
     * @return product details as text
     */
    String getDetails();
}
