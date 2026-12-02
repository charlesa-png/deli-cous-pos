package com.pluralsight.menu;

import java.math.BigDecimal;

public class Meat extends Topping{
    private boolean extra = false;

    public Meat(String name, boolean extra) {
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
           case "4\"" -> new BigDecimal("1.00");
           case "8\"" -> new BigDecimal("2.00");
           case "12\"" -> new BigDecimal("3.00");
           default -> BigDecimal.ZERO;
       };

       if (!isExtra()){
           return basePrice;
       }

       BigDecimal extraPrice = switch (sandwichSize){
           case "4\"" -> new BigDecimal("0.50");
           case "8\"" -> new BigDecimal("1.00");
           case "12\"" -> new BigDecimal("1.50");
           default -> BigDecimal.ZERO;
       };

       return basePrice.add(extraPrice);
    }
}
