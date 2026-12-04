package org.capstone_2.menu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores the available menu choices and pricing information used to create products.
 */
public class Menu {
    private final Map<Integer, PizzaSize> pizzaSizes = new HashMap<>();
    private final Map<String, DrinkSize> drinkSizes = new HashMap<>();
    private final List<String> meats = new ArrayList<>();
    private final List<String> cheeses = new ArrayList<>();
    private final List<String> regularToppings = new ArrayList<>();
    private final List<String> crusts = new ArrayList<>();
    private final List<String> sauces = new ArrayList<>();
    private final List<String> sides = new ArrayList<>();
    private final List<String> drinkFlavors = new ArrayList<>();
    private final double garlicKnotPrice = 1.50;


    /**
     * Initializes the catalog with supported sizes, prices, toppings, crusts, sauces, sides, and drink flavors.
     */
    public Menu() {
        pizzaSizes.put(8, new PizzaSize(8, 8.50, 1.00, 0.50, 0.75, 0.30));
        pizzaSizes.put(12, new PizzaSize(12, 12.00, 2.00, 1.00, 1.50, 0.60));
        pizzaSizes.put(16, new PizzaSize(16, 16.50, 3.00, 1.50, 2.25, 0.90));

        drinkSizes.put("Small", new DrinkSize("Small", 2.00));
        drinkSizes.put("Medium", new DrinkSize("Medium", 2.50));
        drinkSizes.put("Large", new DrinkSize("Large", 3.00));

        meats.addAll(List.of("Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"));

        cheeses.addAll(List.of("Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"));

        regularToppings.addAll(List.of("Onions", "Mushrooms", "Bell Peppers", "Olives", "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"));

        crusts.addAll(List.of("Thin", "Regular", "Thick", "Cauliflower"));

        sauces.addAll(List.of("Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil"));

        sides.addAll(List.of("Red Pepper", "Parmesan"));

        drinkFlavors.addAll(List.of("Coke", "Sprite", "Fanta", "Dr Pepper", "Water"));

    }

    /**
     * Looks up a pizza size by its diameter.
     *
     * @param inches pizza diameter in inches
     * @return the matching size, or {@code null} if not found
     */
    public PizzaSize getPizzaSize(int inches) {
        return pizzaSizes.get(inches);
    }

    /**
     * Looks up a drink size by its exact name.
     *
     * @param name drink size name
     * @return the matching size, or {@code null} if not found
     */
    public DrinkSize getDrinkSize(String name) {
        return drinkSizes.get(name);
    }

    /**
     * Provides the available meat toppings.
     *
     * @return the underlying list of available meat toppings
     */
    public List<String> getMeats() {
        return meats;
    }

    /**
     * Provides the available cheese toppings.
     *
     * @return the underlying list of available cheese toppings
     */
    public List<String> getCheeses() {
        return cheeses;
    }

    /**
     * Provides the available regular toppings.
     *
     * @return the underlying list of available regular toppings
     */
    public List<String> getRegularToppings() {
        return regularToppings;
    }

    /**
     * Provides the available crust types.
     *
     * @return the underlying list of available crust types
     */
    public List<String> getCrusts() {
        return crusts;
    }

    /**
     * Provides the available sauces.
     *
     * @return the underlying list of available sauces
     */
    public List<String> getSauces() {
        return sauces;
    }

    /**
     * Provides the available sides.
     *
     * @return the underlying list of available sides
     */
    public List<String> getSides() {
        return sides;
    }

    /**
     * Provides the available drink flavors.
     *
     * @return the underlying list of available drink flavors
     */
    public List<String> getDrinkFlavors() {
        return drinkFlavors;
    }

    /**
     * Provides the menu price for garlic knots.
     *
     * @return price of one serving in dollars
     */
    public double getGarlicKnotPrice() {
        return garlicKnotPrice;
    }
}
