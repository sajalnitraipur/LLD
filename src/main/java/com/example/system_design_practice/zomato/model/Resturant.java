package com.example.system_design_practice.zomato.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Resturant {

    public String id;

    public double rating;

    public String location;

    public List<MenuItems> menuItems;

    public List<Order> completedAndInProcessOrders;

    public int processingCapacity;

    public Lock lock ;

    public Resturant(String id, String location, int processingCapacity) {
        this.completedAndInProcessOrders = new CopyOnWriteArrayList<>();
        this.menuItems = new CopyOnWriteArrayList<>();;
        this.id = id;
        this.location = location;
        this.processingCapacity = processingCapacity;
        this.rating = 4.0;
        this.lock = new ReentrantLock();
    }

}
