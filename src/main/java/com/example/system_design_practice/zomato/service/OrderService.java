package com.example.system_design_practice.zomato.service;

import com.example.system_design_practice.zomato.exception.NoResturantsFound;
import com.example.system_design_practice.zomato.model.Order;
import com.example.system_design_practice.zomato.model.OrderStatus;
import com.example.system_design_practice.zomato.model.Resturant;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.locks.Lock;

public class OrderService {

    private final ResturantService resturantService;
    private Map<Integer, Order> orderMap;


    public OrderService(ResturantService resturantService) {
        this.resturantService = resturantService;
        this.orderMap = new HashMap<>();
    }

    public void placeOrder(Order order) throws NoResturantsFound {
        Optional<Resturant> resturantOptional = resturantService.getResturentById(order.resturantId);

        if(resturantOptional.isEmpty()){
            throw new NoResturantsFound("Resturant not found");
        }

        Lock lock = resturantOptional.get().lock;
        lock.lock();
        try {
            if(resturantOptional.get().processingCapacity < order.menuItemsQuantityMap.size()) {
                System.out.println("Resturant Rejected the Order");
                throw new NoResturantsFound("Resturant cannot serve the order");
            }

            orderMap.putIfAbsent(order.orderId, order);
            resturantOptional.get().processingCapacity -= order.menuItemsQuantityMap.size();
            resturantOptional.get().completedAndInProcessOrders.add(order);

            System.out.println("Order placed orderId: "+ order + "price :" + order.orderPrice);

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }

    }

    public void dispatchOrder(int orderId) throws NoResturantsFound {

        Order order = orderMap.get(orderId);

        order.orderStatus = OrderStatus.DISPATCHED;

        Optional<Resturant> resturant = resturantService.getResturentById(order.resturantId);

        if(resturant.isEmpty()) {
            throw new NoResturantsFound("not found");
        }

        resturant.get().processingCapacity += order.menuItemsQuantityMap.size();


    }
}
