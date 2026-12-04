# PIZZA-licious 🍕

PIZZA-licious is a Java console-based point-of-sale (POS) application for a pizza shop. I built this project for my second Java capstone to replace a paper-based ordering process with an application that allows customers to customize pizzas, order drinks and garlic knots, and receive a receipt after checkout.

The main focus of this project was applying object-oriented programming to a real-world business scenario while keeping the ordering process simple and the code organized.

## Features

- Create and cancel customer orders.
- Build custom pizzas in three sizes (8", 12", and 16") with four crust options.
- Choose meat, cheese, and regular toppings, including extra portions.
- Add or remove toppings, sauces, and sides, and select stuffed crust.
- Order and customize signature pizzas: Margherita and Veggie.
- Add drinks and garlic knots, including orders without pizza.
- Automatically calculate individual product prices and order totals.
- Review orders before checkout and save confirmed orders as text receipts.

## Technologies Used

- Java 17
- Maven
- JUnit 5
- Git and GitHub
- IntelliJ IDEA

## Documentation

![UML Class Diagram](docs/class-diagram.png)

>[JavaDoc Documentation](docs/javadoc/index.html) can also be found here.

## How to Run

Make sure Java 17 and Maven are installed.

```bash
git clone https://github.com/kidusassefa1/PIZZA-licious.git
cd PIZZA-licious
mvn compile
java -cp target/classes org.capstone_2.ui.UserInterface
```

Alternatively, open the project in IntelliJ IDEA, load the Maven project, and run the `main()` method in `UserInterface.java`.

## Using the Application

1. Select **New Order** from the home screen.
2. Add a custom pizza, signature pizza, drink, or garlic knots.
3. Customize pizzas and review the updated order total.
4. Select **Checkout** and confirm the order, or cancel it.
5. Find the completed receipt in the `receipts/` folder. Receipt filenames use the `yyyyMMdd-HHmmss.txt` format.

## Project Structure

```text
src/
├── main/java/org/capstone_2/
│   ├── menu/                 # Menu options and pricing
│   ├── models/               # Products and order management
│   │   ├── toppings/         # Topping types and pricing
│   │   └── signaturePizzas/  # Predefined pizza recipes
│   ├── data/                 # Receipt generation
│   └── ui/                   # Console interface and entry point
└── test/java/org/capstone_2/  # JUnit tests
```

## Object-Oriented Design

I used the `Product` interface to give pizzas, drinks, and garlic knots a common way to return their prices and details. This allows an order to store different products in a single `ArrayList<Product>`.

The abstract `Topping` class provides shared attributes for all toppings, while its subclasses implement their own pricing rules. The signature pizza classes extend `Pizza` and use its existing customization and pricing methods. A separate `Menu` class uses HashMaps and lists to manage available options and pricing information.

## Interesting Piece of Code

One of my favorite parts of the project is how the order total is calculated using a stream and a method reference:

```java
public double getTotal() {
    return items.stream().mapToDouble(Product::getPrice).sum();
}
```

Instead of checking whether each item is a pizza, drink, or garlic knot, the order calls `getPrice()` through the `Product` interface. Each product handles its own pricing, and the stream adds the results together. This is a simple example of polymorphism and streams working together.

## Testing

JUnit tests cover menu pricing, topping prices and extra portions, custom and signature pizzas, drinks, garlic knots, and receipt generation.

To run the tests:

```bash
mvn test
```

Tests can also be run directly from IntelliJ IDEA.

## Author

Kidus Assefa — Java Capstone 2
