package org.capstone_2.models;
import org.capstone_2.menu.DrinkSize;

/**
 * Represents an ordered drink with a selected size and flavor.
 */
public class Drink implements Product {

    private final DrinkSize size;
    private final String flavor;

    /**
     * Creates a drink with the selected size and flavor.
     *
     * @param size selected drink size
     * @param flavor selected drink flavor
     */
    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    /**
     * Retrieves the selected drink size.
     *
     * @return the size object
     */
    public DrinkSize getSize() {
        return size;
    }

    /**
     * Retrieves the price from the selected drink size.
     *
     * @return drink price in dollars
     */
    @Override
    public double getPrice() {
        return size.getPrice();
    }

    /**
     * Formats the flavor, size name, and price for display.
     *
     * @return formatted drink details
     */
    @Override
    public String getDetails() {
        return String.format("%s (%s) - $%.2f", flavor, size.getName(), getPrice());
    }
}
