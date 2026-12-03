package org.capstone_2.models.signaturePizzas;

import org.capstone_2.menu.Menu;
import org.capstone_2.models.Pizza;
import org.capstone_2.models.toppings.CheeseTopping;
import org.capstone_2.models.toppings.RegularTopping;

public class MargheritaPizza extends Pizza {
    public MargheritaPizza(Menu menu) {
        super(menu.getPizzaSize(12), "Regular");
        addTopping(new CheeseTopping("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes", false));
        addTopping(new RegularTopping("Basil", false));

        addSauce("Marinara");
        addSide("Olive Oil");
    }
}
