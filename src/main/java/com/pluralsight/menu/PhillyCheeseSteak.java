package com.pluralsight.menu;

public class PhillyCheeseSteak extends Sandwich {
    public PhillyCheeseSteak() {
        super("White", "8\"", true);
        addTopping(new Meat("Steak", false));
        addTopping(new Cheese("American", false));
        addTopping(new RegularTopping("Peppers"));
        addTopping(new Sauce("Mayo"));
    }
}