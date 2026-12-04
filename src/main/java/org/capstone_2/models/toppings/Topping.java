package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

/**
 * Defines the shared name and extra-portion flag for pizza toppings. Subclasses determine pricing based on the pizza size.
 */
public abstract class Topping {
    private String name;
    private boolean isExtra;

    /**
     * Initializes the common topping information.
     *
     * @param name topping name
     * @param isExtra whether an extra portion is requested
     */
    public Topping(String name, boolean isExtra) {
        this.name = name;
        this.isExtra = isExtra;
    }

    /**
     * Retrieves the topping name.
     *
     * @return the topping name
     */
    public String getName() {
        return name;
    }

    /**
     * Checks whether an extra portion is requested.
     *
     * @return {@code true} if the topping is extra
     */
    public boolean isExtra() {
        return isExtra;
    }

    /**
     * Changes the extra-portion selection.
     *
     * @param extra whether an extra portion is requested
     */
    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    /**
     * Determines the topping price for a given pizza size.
     *
     * @param size pizza size supplying the pricing information
     * @return topping price in dollars
     */
    public abstract double getPrice(PizzaSize size);
}
