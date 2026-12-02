package org.capstone_2.models;

public class GarlicKnot implements Product {
    private final double price;

    public GarlicKnot(double price) {
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDetails() {
        return String.format("Garlic Knots - $%.2f", price);
    }
}
