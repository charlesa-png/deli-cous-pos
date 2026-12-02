package com.pluralsight.menu;

import java.math.BigDecimal;

public class Drink extends MenuItem{
    private String size;
    private String flavor;

    public Drink(String name, String size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal basePrice = switch (size){
            case "Small" -> new BigDecimal("2.00");
            case "Medium" -> new BigDecimal("2.50");
            case "Large" -> new BigDecimal("3.00");
            default -> BigDecimal.ZERO;
        };
        return basePrice;
    }

    @Override
    public String toString() {
        return size + " " + flavor;
    }
}
