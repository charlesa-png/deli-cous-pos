package com.pluralsight.menu;

    public class BLT extends Sandwich {
        public BLT() {
            super("White", "8\"", true);
            addTopping(new Meat("Bacon", false));
            addTopping(new Cheese("Cheddar", false));
            addTopping(new RegularTopping("Lettuce"));
            addTopping(new RegularTopping("Tomatoes"));
            addTopping(new Sauce("Ranch"));
        }
    }

