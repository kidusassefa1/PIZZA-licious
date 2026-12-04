package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

/**
 * Represents a regular topping that is included at no additional cost.
 */
public class RegularTopping extends Topping {

    /**
     * Creates a regular topping with the specified portion selection.
     *
     * @param name topping name
     * @param isExtra whether an extra portion is requested
     */
    public RegularTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    /**
     * Returns zero because regular toppings, including extras, are included.
     *
     * @param size pizza size (not used for pricing)
     * @return topping price in dollars
     */
    @Override
    public double getPrice(PizzaSize size) {
        return 0.0;
    }
}
