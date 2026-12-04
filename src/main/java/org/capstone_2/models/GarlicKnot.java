package org.capstone_2.models;

/**
 * Represents a serving of garlic knots at the supplied price.
 */
public class GarlicKnot implements Product {
    private final double price;

    /**
     * Creates a serving of garlic knots with the supplied price.
     *
     * @param price price of one serving in dollars
     */
    public GarlicKnot(double price) {
        this.price = price;
    }

    /**
     * Retrieves the assigned price.
     *
     * @return price in dollars
     */
    @Override
    public double getPrice() {
        return price;
    }

    /**
     * Formats the product name and price.
     *
     * @return formatted garlic knot details
     */
    @Override
    public String getDetails() {
        return String.format("Garlic Knots - $%.2f", price);
    }
}
