package com.pluralsight.order;

import com.pluralsight.menu.MenuItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items;


    public Order() {
        this.items = new ArrayList<>();

    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void addItem (MenuItem item){
        items.add(item);
    }

    public  boolean isValidOrder(){
        if(!items.isEmpty()){
            return true;
        } else{
            return false;
        }
    }

    public BigDecimal getTotal(){
        BigDecimal totalCost = BigDecimal.ZERO;
        for (MenuItem item : items) {
            totalCost = totalCost.add(item.getPrice());
        }
        return totalCost;
    }

    public String toString() {
        String allItems= "";
        for (MenuItem item : items) {
           allItems += item.toString() + "\n";
        }
//        allItems += "Total: $" + getTotal();
        return allItems;
    }
}
