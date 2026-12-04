package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

/**
 * Represents a premium meat topping with an optional extra portion.
 */
public class MeatTopping extends Topping {

    /**
     * Creates a meat topping with the specified portion selection.
     *
     * @param name topping name
     * @param isExtra whether an extra portion is requested
     */
    public MeatTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    /**
     * Calculates the meat price and adds the extra-portion charge when requested.
     *
     * @param size pizza size supplying the topping prices
     * @return topping price in dollars
     */
    @Override
    public double getPrice(PizzaSize size) {
        double price = size.getMeatPrice();
        if (isExtra()) {
            price += size.getExtraMeatPrice();
        }
        return price;
    }
}
