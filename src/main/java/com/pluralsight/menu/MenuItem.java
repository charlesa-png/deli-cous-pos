package com.pluralsight.menu;

import java.math.BigDecimal;

public abstract class MenuItem {
    private String name;

    public MenuItem(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public abstract BigDecimal getPrice();

}
