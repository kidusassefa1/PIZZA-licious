package org.capstone_2.models.signaturePizzas;

import org.capstone_2.menu.Menu;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.RegularTopping;

/**
 * Creates a customizable 8-inch veggie pizza with regular crust, bell peppers, spinach, olives, onions, mozzarella, and marinara.
 */
public class VeggiePizza extends Pizza {
    /**
     * Builds a 8-inch veggie pizza with its default ingredients.
     *
     * @param menu menu supplying the pizza size and pricing
     */
    public VeggiePizza(Menu menu) {
        super(menu.getPizzaSize(8), "Regular");
        addTopping(new RegularTopping("Bell Peppers", false));
        addTopping(new RegularTopping("Spinach", false));
        addTopping(new RegularTopping("Olives", false));
        addTopping(new RegularTopping("Onions", false));
        addTopping(new CheeseTopping("Mozzarella", false));
        addSauce("Marinara");
    }
}
