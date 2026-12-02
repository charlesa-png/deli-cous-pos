package com.pluralsight.menu;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice(String sandwichSize);
}
