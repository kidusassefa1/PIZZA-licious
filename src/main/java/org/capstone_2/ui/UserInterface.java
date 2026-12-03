package org.capstone_2.ui;

import org.capstone_2.data.ReceiptManager;
import org.capstone_2.menu.DrinkSize;
import org.capstone_2.menu.Menu;
import org.capstone_2.menu.PizzaSize;
import org.capstone_2.models.Drink;
import org.capstone_2.models.GarlicKnot;
import org.capstone_2.models.Order;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.signaturePizzas.MargheritaPizza;
import org.capstone_2.models.signaturePizzas.VeggiePizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.MeatTopping;
import org.capstone_2.models.toppings.RegularTopping;
import org.capstone_2.models.toppings.Topping;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    private final Scanner scanner = new Scanner(System.in);
    private final Menu menu = new Menu();
    private Order currentOrder;


    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.display();
    }

    public void display() {

        boolean running = true;

        while (running) {

            displayHomeScreen();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    currentOrder = new Order();
                    displayOrderScreen();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void displayHomeScreen() {
        System.out.println("\n===== PIZZA-LICIOUS =====");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.print("Select an option: ");
    }

    private void displayOrderScreen() {
        while (currentOrder != null) {

            System.out.println("\n===== CURRENT ORDER =====");

            if (currentOrder.isEmpty()) {
                System.out.println("Your order is empty.");
            } else {
                System.out.println(currentOrder.getDetails());
            }

            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addPizza();
                    break;

                case "2":
                    addDrink();
                    break;

                case "3":
                    addGarlicKnots();
                    break;

                case "4":
                    checkout();
                    break;

                case "0":
                    cancelOrder();
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void addPizza() {
        System.out.println("\n===== ADD PIZZA =====");
        System.out.println("1) Custom Pizza");
        System.out.println("2) Margherita Pizza");
        System.out.println("3) Veggie Pizza");
        System.out.println("0) Back");

        System.out.print("Select pizza type: ");
        String choice = scanner.nextLine().trim();

        Pizza pizza;

        switch (choice) {
            case "1":
                pizza = createCustomPizza();
                break;
            case "2":
                pizza = new MargheritaPizza(menu);
                break;
            case "3":
                pizza = new VeggiePizza(menu);
                break;
            case "0":
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        if (pizza == null) {
            return;
        }

        customizePizza(pizza);

        currentOrder.addItem(pizza);
        System.out.println("Pizza added successfully!");
    }

    private Pizza createCustomPizza() {
        String crust = selectOption(menu.getCrusts(), "Select crust");

        if (crust == null) {
            return null;
        }

        PizzaSize size = selectPizzaSize();

        if (size == null) {
            return null;
        }

        return new Pizza(size, crust);
    }

    private void customizePizza(Pizza pizza) {
        while (true) {

            System.out.println("\n===== CUSTOMIZE PIZZA =====");
            System.out.println(pizza.getDetails());

            System.out.println("\n1) Add Toppings");
            System.out.println("2) Remove Toppings");
            System.out.println("3) Add Sauces");
            System.out.println("4) Remove Sauces");
            System.out.println("5) Add Sides");
            System.out.println("6) Remove Sides");
            System.out.println("7) Change Stuffed Crust");
            System.out.println("0) Finish Pizza");

            System.out.print("Select an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    selectToppings(pizza);
                    break;
                case "2":
                    removeToppings(pizza);
                    break;
                case "3":
                    selectSauces(pizza);
                    break;
                case "4":
                    removeSauces(pizza);
                    break;
                case "5":
                    selectSides(pizza);
                    break;
                case "6":
                    removeSides(pizza);
                    break;
                case "7":
                    pizza.setStuffedCrust(askYesNo("Would you like stuffed crust?")
                    );
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private String selectOption(List<String> options, String message){
        while (true) {
            System.out.println(message);
            for (int i = 0; i < options.size(); i++) {
                System.out.println(i + 1 + ") " + options.get(i));
            }

            System.out.println("0) Back");
            System.out.print("Select Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice == 0) {
                    return null;
                }

                if (choice >= 1 && choice <= options.size()) {
                    return options.get(choice - 1);
                }

            } catch (NumberFormatException e) {}
            System.out.println("Invalid option, try again.");
        }
    }

    private PizzaSize selectPizzaSize() {
        while (true) {
            System.out.println("\nSelect pizza size:");

            System.out.printf("8 - Personal(8\") - $%.2f%n", menu.getPizzaSize(8).getBasePrice());
            System.out.printf("12 - Medium(12\") - $%.2f%n", menu.getPizzaSize(12).getBasePrice());
            System.out.printf("16 - Large(16\") - $%.2f%n", menu.getPizzaSize(16).getBasePrice());
            System.out.println("0 - Back");
            System.out.print("Select size (8, 12, 16): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice == 0) {
                    return null;
                }

                PizzaSize size = menu.getPizzaSize(choice);

                if (size != null) {
                    return size;
                }

            } catch (NumberFormatException e) {}
            System.out.println("Invalid size, try again. Please choose 8, 12 or 16.");
        }
    }

    private void addDrink() {
        System.out.println("\n===== ADD DRINK =====");

        System.out.printf("1) Small - $%.2f\n", menu.getDrinkSize("Small").getPrice());
        System.out.printf("2) Medium - $%.2f\n", menu.getDrinkSize("Medium").getPrice());
        System.out.printf("3) Large - $%.2f\n", menu.getDrinkSize("Large").getPrice());
        System.out.println("0) Cancel");

        System.out.print("Select size: ");
        String choice = scanner.nextLine();

        DrinkSize size;

        switch (choice) {
            case "1":
                size = menu.getDrinkSize("Small");
                break;
            case "2":
                size = menu.getDrinkSize("Medium");
                break;
            case "3":
                size = menu.getDrinkSize("Large");
                break;
            case "0":
                return;
            default:
                System.out.println("Invalid size.");
                return;
        }

        List<String> flavors = menu.getDrinkFlavors();

        System.out.println("\nSelect flavor:");

        for (int i = 0; i < flavors.size(); i++) {
            System.out.println((i + 1) + ") " + flavors.get(i));
        }

        System.out.print("Select an option: ");
        int flavorChoice = Integer.parseInt(scanner.nextLine());

        if (flavorChoice < 1 || flavorChoice > flavors.size()) {
            System.out.println("Invalid flavor.");
            return;
        }

        String flavor = flavors.get(flavorChoice - 1);

        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);

        System.out.println("Drink added successfully!");
    }

    private void addGarlicKnots() {

        GarlicKnot garlicKnot = new GarlicKnot(menu.getGarlicKnotPrice());

        currentOrder.addItem(garlicKnot);

        System.out.println("Garlic Knots added successfully!");
    }

    private void selectToppings(Pizza pizza) {
        while (true) {

            System.out.println("\n===== SELECT TOPPINGS =====");
            System.out.println("1) Meat");
            System.out.println("2) Cheese");
            System.out.println("3) Regular Toppings");
            System.out.println("0) Done");

            System.out.print("Select a category: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    selectMeat(pizza);
                    break;

                case "2":
                    selectCheese(pizza);
                    break;

                case "3":
                    selectRegularTopping(pizza);
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void removeToppings(Pizza pizza) {
        List<String> names = pizza.getToppings().stream().map(Topping::getName).toList();

        if (names.isEmpty()) {
            System.out.println("No toppings to remove.");
            return;
        }

        String selected = selectOption(names, "Remove topping");

        if (selected != null) {
            pizza.removeTopping(selected);
            System.out.println(selected + " removed.");
        }
    }

    private void selectMeat(Pizza pizza) {
        String meat = selectOption(menu.getMeats(), "Select Meat:");
        if (meat == null) {
            return;
        }

        boolean extra = askYesNo(String.format("Would you like extra %s?", meat));
        pizza.addTopping(new MeatTopping(meat, extra));

        System.out.printf("%s added successfully!", meat);
    }

    private void selectCheese(Pizza pizza) {
        String cheese = selectOption(menu.getCheeses(), "Select Cheese:");
        if (cheese == null) {
            return;
        }

        boolean extra = askYesNo(String.format("Would you like extra %s?", cheese));
        pizza.addTopping(new CheeseTopping(cheese, extra));

        System.out.printf("%s added successfully!", cheese);
    }

    private void selectRegularTopping(Pizza pizza) {
        while(true) {
            String topping = selectOption(menu.getRegularToppings(), "Select regular topping:");

            if (topping == null) {
                return;
            }

            boolean extra = askYesNo(String.format("Would you like extra %s?", topping));

            pizza.addTopping(new RegularTopping(topping, extra));

            System.out.println(topping + " added successfully!");
        }
    }

    private boolean askYesNo(String message) {
        while (true) {

            System.out.print(message + " (Y/N): ");
            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("Y")) {
                return true;
            }

            if (choice.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Invalid input. Enter Y or N.");
        }
    }

    private void selectSauces(Pizza pizza) {
        while (true) {
            String sauce = selectOption(menu.getSauces(), "\nSelect Sauce:");
            if (sauce == null) {
                return;
            }

            if (pizza.getSauces().contains(sauce)) {
                System.out.println("Sauce already added.");
            } else {
                pizza.addSauce(sauce);
                System.out.printf("%s added successfully!", sauce);
            }
        }
    }

    private void removeSauces(Pizza pizza) {
        if (pizza.getSauces().isEmpty()) {
            System.out.println("No sauces to remove.");
            return;
        }

        String sauce = selectOption(pizza.getSauces(), "Remove sauce");

        if (sauce != null) {
            pizza.removeSauce(sauce);
        }
    }

    private void selectSides(Pizza pizza) {
        while (true) {
            String side = selectOption(menu.getSides(), "Select side");
            if (side == null) {
                return;
            }

            if (pizza.getSides().contains(side)) {
                System.out.println("Side already added.");
            } else {
                pizza.addSide(side);
                System.out.println(side + " added successfully!");
            }
        }
    }

    private void removeSides(Pizza pizza) {
        if (pizza.getSides().isEmpty()) {
            System.out.println("No sides to remove.");
            return;
        }

        String side = selectOption(pizza.getSides(), "Remove side");

        if (side != null) {
            pizza.removeSide(side);
        }
    }

    private void checkout() {
        if (currentOrder.isEmpty()) {
            System.out.println("Cannot checkout an empty order.");
            return;
        }

        while (true) {

            System.out.println("\n===== CHECKOUT =====");
            System.out.println(currentOrder.getDetails());

            System.out.println("\n1) Confirm Order");
            System.out.println("0) Cancel Order");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    ReceiptManager.saveReceipt(currentOrder);
                    System.out.println("Order completed successfully!");
                    currentOrder = null;
                    return;

                case "0":
                    cancelOrder();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void cancelOrder() {
        currentOrder = null;
        System.out.println("Order cancelled.");
    }
}
