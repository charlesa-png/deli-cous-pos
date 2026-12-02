package com.pluralsight.menu;

import java.math.BigDecimal;

public class Cheese extends Topping{
    private boolean extra = false;

    public Cheese(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    @Override
    public String getName() {
        return super.getName();
    }

    public boolean isExtra(){
        return extra;
    }

    @Override
    public BigDecimal getPrice(String sandwichSize) {
        BigDecimal basePrice = switch (sandwichSize){
            case "4\"" -> new BigDecimal("0.75");
            case "8\"" -> new BigDecimal("1.50");
            case "12\"" -> new BigDecimal("2.25");
            default -> BigDecimal.ZERO;
        };

        if (!isExtra()){
            return basePrice;
        }

        BigDecimal extraPrice = switch (sandwichSize){
            case "4\"" -> new BigDecimal("0.30");
            case "8\"" -> new BigDecimal("0.60");
            case "12\"" -> new BigDecimal("0.90");
            default -> BigDecimal.ZERO;
        };

        return basePrice.add(extraPrice);
    }
}
