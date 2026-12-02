package org.capstone_2.models.toppings;

import org.capstone_2.menu.PizzaSize;

public abstract class Topping {
    private String name;
    private boolean isExtra;

    public Topping(String name, boolean isExtra) {
        this.name = name;
        this.isExtra = isExtra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public abstract double getPrice(PizzaSize size);
}
