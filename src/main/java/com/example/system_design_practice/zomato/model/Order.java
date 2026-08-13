package com.example.system_design_practice.zomato.model;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Order {

    public static final AtomicInteger IdGenerator = new AtomicInteger(0);

    public Map<MenuItems, Integer> menuItemsQuantityMap;

    public int orderPrice;

    public String resturantId;

    public OrderStatus orderStatus;
    public int orderId;

    public Order(Map<MenuItems, Integer> menuItemsQuantityMap, String resturantId) {
        this.menuItemsQuantityMap = menuItemsQuantityMap;
        this.resturantId = resturantId;
        this.orderPrice =  0;
        for(Map.Entry<MenuItems, Integer> items : menuItemsQuantityMap.entrySet()) {
            orderPrice += items.getKey().price * items.getValue();
        }

        this.orderStatus = OrderStatus.PLACED;
        this.orderId = IdGenerator.getAndIncrement();
    }
}
