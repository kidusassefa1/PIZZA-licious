package org.capstone_2.models;

import org.capstone_2.menu.DrinkSize;

public class Drink implements Product {

    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    @Override
    public double getPrice() {
        return size.getPrice();
    }

    @Override
    public String getDetails() {
        return String.format("%s (%s) - $%.2f", flavor, size.getName(), getPrice());
    }
}
