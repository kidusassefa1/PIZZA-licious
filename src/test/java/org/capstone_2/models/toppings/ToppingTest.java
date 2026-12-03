package org.capstone_2.models.toppings;

import org.capstone_2.menu.Menu;
import org.capstone_2.menu.PizzaSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ToppingTest {

    private PizzaSize size;

    @BeforeEach
    void setUp() {
        Menu menu = new Menu();
        size = menu.getPizzaSize(12);
    }

    @Test
    void testMeatPrice() {
        Topping topping = new MeatTopping("Pepperoni", false);

        assertEquals(2.00, topping.getPrice(size), 0.001);
    }

    @Test
    void testExtraMeatPrice() {
        Topping topping = new MeatTopping("Pepperoni", true);

        assertEquals(3.00, topping.getPrice(size), 0.001);
    }

    @Test
    void testCheesePrice() {
        Topping topping = new CheeseTopping("Mozzarella", false);

        assertEquals(1.50, topping.getPrice(size), 0.001);
    }

    @Test
    void testExtraCheesePrice() {
        Topping topping = new CheeseTopping("Mozzarella", true);

        assertEquals(2.10, topping.getPrice(size), 0.001);
    }

    @Test
    void testRegularToppingPrice() {
        Topping topping = new RegularTopping("Onions", false);

        assertEquals(0.00, topping.getPrice(size), 0.001);
    }

    @Test
    void testExtraRegularToppingPrice() {
        Topping topping = new RegularTopping("Onions", true);

        assertEquals(0.00, topping.getPrice(size), 0.001);
    }
}