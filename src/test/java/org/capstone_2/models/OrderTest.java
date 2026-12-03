package org.capstone_2.models;
import org.capstone_2.menu.Menu;
import org.capstone_2.models.signaturePizzas.MargheritaPizza;
import org.capstone_2.models.signaturePizzas.VeggiePizza;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Menu menu;
    private Order order;

    @BeforeEach
    void setUp() {
        menu = new Menu();
        order = new Order();
    }

    @Test
    void testEmptyOrder() {
        assertTrue(order.isEmpty());
        assertEquals(0.00, order.getTotal(), 0.001);
    }

    @Test
    void testAddItem() {
        Pizza pizza = new Pizza(menu.getPizzaSize(12), "Thin");

        order.addItem(pizza);

        assertFalse(order.isEmpty());
        assertEquals(1, order.getItems().size());
        assertTrue(order.getItems().contains(pizza));
    }

    @Test
    void testRemoveItem() {
        Pizza pizza = new Pizza(menu.getPizzaSize(12), "Thin");

        order.addItem(pizza);
        order.removeItem(pizza);

        assertTrue(order.isEmpty());
    }

    @Test
    void testMixedOrderTotal() {
        Pizza pizza = new MargheritaPizza(menu);
        Drink drink = new Drink(menu.getDrinkSize("Large"), "Coke");
        GarlicKnot garlicKnot = new GarlicKnot(menu.getGarlicKnotPrice());

        order.addItem(pizza);
        order.addItem(drink);
        order.addItem(garlicKnot);

        assertEquals(18.00, order.getTotal(), 0.001);
    }

    @Test
    void testOrderWithoutPizza() {
        order.addItem(new Drink(menu.getDrinkSize("Small"), "Coke"));
        order.addItem(new GarlicKnot(menu.getGarlicKnotPrice()));

        assertFalse(order.isEmpty());
        assertEquals(3.50, order.getTotal(), 0.001);
    }

    @Test
    void testInsertionOrder() {
        Pizza pizza = new VeggiePizza(menu);
        Drink drink = new Drink(menu.getDrinkSize("Large"), "Coke");

        order.addItem(pizza);
        order.addItem(drink);

        assertEquals(pizza, order.getItems().get(0));
        assertEquals(drink, order.getItems().get(1));
    }

    @Test
    void testTotalAfterRemovingItem() {
        Pizza pizza = new MargheritaPizza(menu);
        Drink drink = new Drink(menu.getDrinkSize("Large"), "Coke");

        order.addItem(pizza);
        order.addItem(drink);
        order.removeItem(pizza);

        assertEquals(3.00, order.getTotal(), 0.001);
    }
}