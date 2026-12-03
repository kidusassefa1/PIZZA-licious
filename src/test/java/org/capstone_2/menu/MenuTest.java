package org.capstone_2.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {
    private Menu menu;

    @BeforeEach
    void setUp() {
        menu = new Menu();
    }

    @Test
    void testPersonalPizzaPrice() {
        PizzaSize size = menu.getPizzaSize(8);

        assertEquals(8.50, size.getBasePrice(), 0.001);
    }

    @Test
    void testMediumPizzaPrice() {
        PizzaSize size = menu.getPizzaSize(12);

        assertEquals(12.00, size.getBasePrice(), 0.001);
    }

    @Test
    void testLargePizzaPrice() {
        PizzaSize size = menu.getPizzaSize(16);

        assertEquals(16.50, size.getBasePrice(), 0.001);
    }

    @Test
    void testInvalidPizzaSize() {
        assertNull(menu.getPizzaSize(20));
    }

    @Test
    void testLargeDrinkPrice() {
        assertEquals(3.00,
                menu.getDrinkSize("Large").getPrice(), 0.001);
    }

    @Test
    void testGarlicKnotPrice() {
        assertEquals(1.50, menu.getGarlicKnotPrice(), 0.001);
    }

    @Test
    void testAvailableMeats() {
        assertEquals(6, menu.getMeats().size());
        assertTrue(menu.getMeats().contains("Pepperoni"));
    }
}