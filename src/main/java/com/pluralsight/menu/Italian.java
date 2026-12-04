package com.pluralsight.menu;

public class Italian extends Sandwich {
    public Italian() {
        super("White", "8\"", false);
        addTopping(new Meat("Ham", false));
        addTopping(new Meat("Salami", false));
        addTopping(new Cheese("Provolone", false));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new Sauce("Vinaigrette"));
    }
}