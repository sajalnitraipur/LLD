package com.example.system_design_practice.zomato.model;

import java.util.concurrent.atomic.AtomicInteger;

public class MenuItems {

    public static final AtomicInteger IdGenerator = new AtomicInteger(0);
    public String name;
    public String ingredents;
    public int price;
    public double rating;
    public boolean isAvailable;

    public MenuItems(String name, String ingredents, int price){
        this.ingredents = ingredents;
        this.name = name;
        this.price = price;
        this.rating = 4.0;
        this.isAvailable = true;
    }


}
