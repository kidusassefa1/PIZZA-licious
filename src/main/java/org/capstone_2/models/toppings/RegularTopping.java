package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

public class RegularTopping extends Topping {
    public RegularTopping(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(PizzaSize size) {
        return 0.0;
    }
}
