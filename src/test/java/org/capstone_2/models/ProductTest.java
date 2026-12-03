package org.capstone_2.models;
import org.capstone_2.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Menu menu;

    @BeforeEach
    void setUp() {
        menu = new Menu();
    }

    @Test
    void testSmallDrinkPrice() {
        Product drink = new Drink(menu.getDrinkSize("Small"), "Coke");

        assertEquals(2.00, drink.getPrice(), 0.001);
    }

    @Test
    void testMediumDrinkPrice() {
        Product drink = new Drink(menu.getDrinkSize("Medium"), "Sprite");

        assertEquals(2.50, drink.getPrice(), 0.001);
    }

    @Test
    void testLargeDrinkPrice() {
        Product drink = new Drink(menu.getDrinkSize("Large"), "Fanta");

        assertEquals(3.00, drink.getPrice(), 0.001);
    }

    @Test
    void testFlavorDoesNotAffectPrice() {
        Product coke = new Drink(menu.getDrinkSize("Large"), "Coke");
        Product sprite = new Drink(menu.getDrinkSize("Large"), "Sprite");

        assertEquals(coke.getPrice(), sprite.getPrice(), 0.001);
    }

    @Test
    void testGarlicKnotPrice() {
        Product garlicKnot = new GarlicKnot(menu.getGarlicKnotPrice());

        assertEquals(1.50, garlicKnot.getPrice(), 0.001);
    }

    @Test
    void testDrinkDetails() {
        Product drink = new Drink(menu.getDrinkSize("Large"), "Coke");

        assertTrue(drink.getDetails().contains("Large"));
        assertTrue(drink.getDetails().contains("Coke"));
        assertTrue(drink.getDetails().contains("3.00"));
    }
}