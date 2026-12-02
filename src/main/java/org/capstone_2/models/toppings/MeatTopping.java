package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

public class MeatTopping extends Topping {
    public MeatTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(PizzaSize size) {
        double price = size.getMeatPrice();
        if (isExtra()) {
            price += size.getExtraMeatPrice();
        }
        return price;
    }
}
