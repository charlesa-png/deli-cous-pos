package com.pluralsight.menu;

public class BuffaloChickenCheeseSteak extends Sandwich {
    public BuffaloChickenCheeseSteak() {
        super("8\"", "White", true);
        addTopping(new Meat("Chicken", false));
        addTopping(new Cheese("Provolone", false));
        addTopping(new RegularTopping("Peppers"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new Sauce("Ranch"));
    }
}