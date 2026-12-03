package org.capstone_2.models.signaturePizzas;

import org.capstone_2.menu.Menu;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.RegularTopping;

public class VeggiePizza extends Pizza {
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
