package org.capstone_2.models;

import org.capstone_2.menu.PizzaSize;
import org.capstone_2.models.toppings.Topping;

import javax.swing.text.html.ObjectView;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements Product {
    private PizzaSize size;
    private String crust;
    private boolean stuffedCrust;

    private List<Topping> toppings = new ArrayList<>();
    private List<String> sauces = new ArrayList<>();
    private List<String> sides = new ArrayList<>();

    public Pizza(PizzaSize size, String crust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = false;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(String name) {
        toppings.removeIf(topping ->
                topping.getName().equalsIgnoreCase(name));
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    public void removeSauce(String sauce) {
        sauces.remove(sauce);
    }

    public void addSide(String side) {
        sides.add(side);
    }

    public void removeSide(String side) {
        sides.remove(side);
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    @Override
    public double getPrice() {
        return size.getBasePrice() + toppings.stream().mapToDouble(topping -> topping.getPrice(size)).sum();
    }

    @Override
    public String getDetails() {
        String details = "";

        details += size.getInches() + String.format("\" Pizza - $%.2f", size.getBasePrice()) + "\n";
        details += "Crust: " + crust + "\n";
        details += "Stuffed Crust: " + (stuffedCrust ? "Yes" : "No") + "\n";
        details += "Sauces: " + String.join(", ", sauces) + "\n";

        details += "Toppings:\n";
        for (Topping topping : toppings) {
            details += "- " + topping.getName();

            if (topping.isExtra()) {
                details += " (Extra)";
            }

            details += String.format(" - $%.2f\n", topping.getPrice(size));

        }

        if (!sides.isEmpty()) {
            details += "Sides: " + String.join(", ", sides) + "\n";
        }
        details += String.format("Price: $%.2f", getPrice());

        return details;
    }

    public PizzaSize getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public List<String> getSauces() {
        return sauces;
    }

    public List<String> getSides() {
        return sides;
    }
}
