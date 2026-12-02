package com.pluralsight.menu;

import java.math.BigDecimal;

public class RegularTopping extends Topping{

    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String sandwichSize) {
        return BigDecimal.ZERO;
    }
}
