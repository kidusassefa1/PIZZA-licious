package org.capstone_2.models.signaturePizzas;

import org.capstone_2.menu.Menu;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.RegularTopping;

/**
 * Creates a customizable 12-inch Margherita pizza with regular crust, mozzarella, tomatoes, basil, marinara, and olive oil as a side.
 */
public class MargheritaPizza extends Pizza {
    /**
     * Builds a 12-inch Margherita pizza with its default ingredients.
     *
     * @param menu menu supplying the pizza size and pricing
     */
    public MargheritaPizza(Menu menu) {
        super(menu.getPizzaSize(12), "Regular");
        addTopping(new CheeseTopping("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes", false));
        addTopping(new RegularTopping("Basil", false));

        addSauce("Marinara");
        addSauce("Olive Oil");
    }
}
