package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

public class CheeseTopping extends Topping {
    public CheeseTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(PizzaSize size) {
        double price = size.getCheesePrice();
        if (isExtra()) {
            price += size.getExtraCheesePrice();
        }
        return price;
    }
}
