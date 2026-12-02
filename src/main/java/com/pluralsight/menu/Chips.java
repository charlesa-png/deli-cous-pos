package com.pluralsight.menu;

import java.math.BigDecimal;

public class Chips extends MenuItem{
    private String type;

    public Chips(String name, String type) {
        super(name);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return type;
    }
}
