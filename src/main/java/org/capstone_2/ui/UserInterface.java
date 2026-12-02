package org.capstone_2.ui;

import org.capstone_2.data.ReceiptManager;
import org.capstone_2.menu.DrinkSize;
import org.capstone_2.menu.Menu;
import org.capstone_2.menu.PizzaSize;
import org.capstone_2.models.Drink;
import org.capstone_2.models.GarlicKnot;
import org.capstone_2.models.Order;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.MeatTopping;
import org.capstone_2.models.toppings.RegularTopping;
import org.capstone_2.models.toppings.Topping;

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

        String crust = selectOption(menu.getCrusts(), "Select Crust");
        if (crust == null) {
            return;
        }

        PizzaSize size = selectPizzaSize();
        if (size == null) {
            return;
        }

        Pizza pizza = new Pizza(size, crust);

        selectSauces(pizza);
        selectToppings(pizza);
        selectSides(pizza);

        System.out.print("Would you like stuffed crust? (Y/N): ");
        String choice = scanner.nextLine();
        pizza.setStuffedCrust(choice.equalsIgnoreCase("Y"));

        currentOrder.addItem(pizza);
        System.out.println("Pizza added successfully!");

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
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice == 0) {
                    return null;
                }

                if (choice >= 1 && choice <= options.size()) {
                    return options.get(choice - 1);
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Invalid option, try again.");
        }
    }

    private PizzaSize selectPizzaSize() {
        while (true) {
            System.out.println("\nSelect pizza size:");

            System.out.printf("8) Personal - $%.2f%n", menu.getPizzaSize(8).getBasePrice());
            System.out.printf("12) Medium - $%.2f%n", menu.getPizzaSize(12).getBasePrice());
            System.out.printf("16) Large - $%.2f%n", menu.getPizzaSize(16).getBasePrice());
            System.out.println("0) Back");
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

            } catch (NumberFormatException e) {

            }
            System.out.println("Invalid size, try again.");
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

    }

    private void selectSauces(Pizza pizza) {

    }

    private void selectSides(Pizza pizza) {

    }

    private void checkout() {

    }

    private void cancelOrder() {
        currentOrder = null;
        System.out.println("Order cancelled.");

    }

}
