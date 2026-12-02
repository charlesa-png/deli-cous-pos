package com.pluralsight.order;

import com.pluralsight.menu.MenuItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items;
    private LocalDateTime orderDateTime;

    public Order() {
        this.items = new ArrayList<>();
        this.orderDateTime = LocalDateTime.now();
    }

    public List<MenuItem> getItems() {
        return items;
    }

//    public void setItems(List<MenuItem> items) {
//        this.items = items;
//    }

    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }

    public void setOrderDateTime(LocalDateTime orderDateTime) {
        this.orderDateTime = orderDateTime;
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
           allItems += item.toString();
        }
        return allItems;
    }
}
