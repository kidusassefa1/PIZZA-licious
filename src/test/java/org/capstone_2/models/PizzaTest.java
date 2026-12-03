package org.capstone_2.models;

import org.capstone_2.menu.Menu;
import org.capstone_2.models.signaturePizzas.MargheritaPizza;
import org.capstone_2.models.signaturePizzas.VeggiePizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.MeatTopping;
import org.capstone_2.models.toppings.RegularTopping;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    private Menu menu;

    @BeforeEach
    void setUp() {
        menu = new Menu();
    }

    @Test
    void testCustomPizzaBasePrice() {
        Pizza pizza = new Pizza(menu.getPizzaSize(8), "Thin");

        assertEquals(8.50, pizza.getPrice(), 0.001);
    }

    @Test
    void testCustomPizzaWithToppings() {
        Pizza pizza = new Pizza(menu.getPizzaSize(12), "Regular");

        pizza.addTopping(new MeatTopping("Pepperoni", true));
        pizza.addTopping(new CheeseTopping("Mozzarella", false));
        pizza.addTopping(new RegularTopping("Onions", false));

        assertEquals(16.50, pizza.getPrice(), 0.001);
    }

    @Test
    void testRemoveTopping() {
        Pizza pizza = new Pizza(menu.getPizzaSize(16), "Thin");

        pizza.addTopping(new MeatTopping("Chicken", false));
        pizza.removeTopping("Chicken");

        assertEquals(16.50, pizza.getPrice(), 0.001);
        assertTrue(pizza.getToppings().isEmpty());
    }

    @Test
    void testSaucesAndSidesAreFree() {
        Pizza pizza = new Pizza(menu.getPizzaSize(12), "Regular");

        pizza.addSauce("Marinara");
        pizza.addSide("Parmesan");

        assertEquals(12.00, pizza.getPrice(), 0.001);
    }

    @Test
    void testMargheritaPizza() {
        Pizza pizza = new MargheritaPizza(menu);

        assertEquals(13.50, pizza.getPrice(), 0.001);
    }

    @Test
    void testVeggiePizza() {
        Pizza pizza = new VeggiePizza(menu);

        assertEquals(9.25, pizza.getPrice(), 0.001);
    }

    @Test
    void testCustomizeSignaturePizza() {
        Pizza pizza = new MargheritaPizza(menu);

        pizza.removeTopping("Mozzarella");
        pizza.addTopping(new MeatTopping("Chicken", true));

        assertEquals(15.00, pizza.getPrice(), 0.001);
    }

    @Test
    void testIndependentSignaturePizzas() {
        Pizza pizza1 = new VeggiePizza(menu);
        Pizza pizza2 = new VeggiePizza(menu);

        pizza1.removeTopping("Mozzarella");

        assertEquals(8.50, pizza1.getPrice(), 0.001);
        assertEquals(9.25, pizza2.getPrice(), 0.001);
    }
}