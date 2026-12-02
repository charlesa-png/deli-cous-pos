package com.pluralsight.menu;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends MenuItem{
   private String breadType;
   private String size;
   private boolean toasted;
   private List<Topping> toppings;

    public Sandwich(String name, String breadType, String size, boolean toasted) {
        super(name);
        this.breadType = breadType;
        this.size = size;
        this.toasted = toasted;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(this.size));
        }
        BigDecimal basePrice = switch (size){
            case "4\"" -> new BigDecimal("5.50");
            case "8\"" -> new BigDecimal("7.00");
            case "12\"" -> new BigDecimal("8.50");
            default -> BigDecimal.ZERO;
        };
        return basePrice.add(total);
    }

    @Override
    public String toString() {
        String allToppings = "";
        for (Topping topping : toppings) {
            allToppings += topping.getName() + ", ";
        }
        return size + " " + breadType + ", " + allToppings.trim() + " Toasted: " + toasted;
    }
}
