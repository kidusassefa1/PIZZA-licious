package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

/**
 * Represents a premium cheese topping with an optional extra portion.
 */
public class CheeseTopping extends Topping {
    /**
     * Creates a cheese topping with the specified portion selection.
     *
     * @param name topping name
     * @param isExtra whether an extra portion is requested
     */
    public CheeseTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    /**
     * Calculates the cheese price and adds the extra-portion charge when requested.
     *
     * @param size pizza size supplying the topping prices
     * @return topping price in dollars
     */
    @Override
    public double getPrice(PizzaSize size) {
        double price = size.getCheesePrice();
        if (isExtra()) {
            price += size.getExtraCheesePrice();
        }
        return price;
    }
}
