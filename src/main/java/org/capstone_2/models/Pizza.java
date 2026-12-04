package org.capstone_2.models;

import org.capstone_2.menu.PizzaSize;
import org.capstone_2.models.toppings.Topping;

import javax.swing.text.html.ObjectView;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customizable pizza with a size, crust, toppings, sauces, and sides. Its price is calculated from the current selections.
 */
public class Pizza implements Product {
    private PizzaSize size;
    private String crust;
    private boolean stuffedCrust;

    private List<Topping> toppings = new ArrayList<>();
    private List<String> sauces = new ArrayList<>();
    private List<String> sides = new ArrayList<>();

    /**
     * Creates a pizza with the selected size and crust, initially without toppings, sauces, sides, or stuffed crust.
     *
     * @param size selected size and pricing information
     * @param crust selected crust type
     */
    public Pizza(PizzaSize size, String crust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = false;
    }

    /**
     * Appends a topping to this pizza.
     *
     * @param topping topping to add
     */
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    /**
     * Removes all toppings whose names match, ignoring case.
     *
     * @param name name of the topping to remove
     */
    public void removeTopping(String name) {
        toppings.removeIf(topping ->
                topping.getName().equalsIgnoreCase(name));
    }

    /**
     * Appends a sauce to this pizza.
     *
     * @param sauce sauce to add
     */
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    /**
     * Removes the first matching sauce from this pizza, if present.
     *
     * @param sauce sauce to remove
     */
    public void removeSauce(String sauce) {
        sauces.remove(sauce);
    }

    /**
     * Appends a side to this pizza.
     *
     * @param side side to add
     */
    public void addSide(String side) {
        sides.add(side);
    }

    /**
     * Removes the first matching side from this pizza, if present.
     *
     * @param side side to remove
     */
    public void removeSide(String side) {
        sides.remove(side);
    }

    /**
     * Updates the stuffed-crust selection.
     *
     * @param stuffedCrust whether stuffed crust is requested
     */
    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    /**
     * Adds the base price to the current topping prices. Sauces, sides, and stuffed crust do not add a charge in this implementation.
     *
     * @return total pizza price in dollars
     */
    @Override
    public double getPrice() {
        return size.getBasePrice() + toppings.stream().mapToDouble(topping -> topping.getPrice(size)).sum();
    }

    /**
     * Formats the size, crust, stuffed-crust selection, sauces, toppings and their prices, optional sides, and total.
     *
     * @return formatted pizza details
     */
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

    /**
     * Retrieves the selected size.
     *
     * @return the pizza size object
     */
    public PizzaSize getSize() {
        return size;
    }

    /**
     * Retrieves the selected crust.
     *
     * @return the crust name
     */
    public String getCrust() {
        return crust;
    }

    /**
     * Checks whether stuffed crust is selected.
     *
     * @return {@code true} if stuffed crust is selected
     */
    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    /**
     * Provides the selected toppings.
     *
     * @return the underlying topping list
     */
    public List<Topping> getToppings() {
        return toppings;
    }

    /**
     * Provides the selected sauces.
     *
     * @return the underlying sauce list
     */
    public List<String> getSauces() {
        return sauces;
    }

    /**
     * Provides the selected sides.
     *
     * @return the underlying side list
     */
    public List<String> getSides() {
        return sides;
    }
}
