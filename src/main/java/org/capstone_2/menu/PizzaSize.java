package org.capstone_2.menu;

/**
 * Holds the diameter, base price, and premium topping prices for a pizza size.
 */
public class PizzaSize {
    private final int inches;
    private final double basePrice;
    private final double meatPrice;
    private final double extraMeatPrice;
    private final double cheesePrice;
    private final double extraCheesePrice;

    /**
     * Creates a pizza size with its associated pricing.
     *
     * @param inches diameter in inches
     * @param basePrice base pizza price in dollars
     * @param meatPrice price of a standard meat portion
     * @param extraMeatPrice additional charge for extra meat
     * @param cheesePrice price of a standard cheese portion
     * @param extraCheesePrice additional charge for extra cheese
     */
    public PizzaSize(int inches, double basePrice, double meatPrice,
                     double extraMeatPrice, double cheesePrice, double extraCheesePrice) {
        this.inches = inches;
        this.basePrice = basePrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }

    /**
     * Retrieves the pizza diameter in inches.
     *
     * @return the pizza diameter in inches
     */
    public int getInches() {
        return inches;
    }

    /**
     * Retrieves the base pizza price in dollars.
     *
     * @return the base pizza price in dollars
     */
    public double getBasePrice() {
        return basePrice;
    }

    /**
     * Retrieves the price of one standard meat portion.
     *
     * @return the price of one standard meat portion
     */
    public double getMeatPrice() {
        return meatPrice;
    }

    /**
     * Retrieves the additional charge for an extra meat portion.
     *
     * @return the additional charge for an extra meat portion
     */
    public double getExtraMeatPrice() {
        return extraMeatPrice;
    }

    /**
     * Retrieves the price of one standard cheese portion.
     *
     * @return the price of one standard cheese portion
     */
    public double getCheesePrice() {
        return cheesePrice;
    }

    /**
     * Retrieves the additional charge for an extra cheese portion.
     *
     * @return the additional charge for an extra cheese portion
     */
    public double getExtraCheesePrice() {
        return extraCheesePrice;
    }
}
