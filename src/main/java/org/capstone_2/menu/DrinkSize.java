package org.capstone_2.menu;

/**
 * Represents a drink size and its associated price.
 */
public class DrinkSize {

    private final String name;
    private final double price;

    /**
     * Creates a drink size with a name and price.
     *
     * @param name size name
     * @param price price in dollars
     */
    public DrinkSize(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Retrieves the size label.
     *
     * @return the size name
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the configured price.
     *
     * @return price in dollars
     */
    public double getPrice() {
        return price;
    }
}
