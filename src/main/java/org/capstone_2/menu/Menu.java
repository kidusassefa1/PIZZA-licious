package org.capstone_2.menu;

import org.capstone_2.models.Pizza;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public PizzaSize getPizzaSize(int inches) {
        return pizzaSizes.get(inches);
    }

    public DrinkSize getDrinkSizes(String name) {
        return drinkSizes.get(name);
    }

    public List<String> getMeats() {
        return meats;
    }

    public List<String> getCheeses() {
        return cheeses;
    }

    public List<String> getRegularToppings() {
        return regularToppings;
    }

    public List<String> getCrusts() {
        return crusts;
    }

    public List<String> getSauces() {
        return sauces;
    }

    public List<String> getSides() {
        return sides;
    }

    public List<String> getDrinkFlavors() {
        return drinkFlavors;
    }

    public double getGarlicKnotPrice() {
        return garlicKnotPrice;
    }
}
