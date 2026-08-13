package com.example.system_design_practice.zomato.service;

import com.example.system_design_practice.zomato.exception.NoResturantsFound;
import com.example.system_design_practice.zomato.model.MenuItems;
import com.example.system_design_practice.zomato.model.Order;
import com.example.system_design_practice.zomato.model.OrderStatus;
import com.example.system_design_practice.zomato.model.Resturant;
import com.example.system_design_practice.zomato.stretagy.ResturentSelectionStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;

public class ResturantService {

    private final ResturentSelectionStrategy resturentSelectionStrategy;
    public List<Resturant> allResturants;
    public Map<String , Resturant> resturantMap;

    public ResturantService(ResturentSelectionStrategy resturentSelectionStrategy) {
        this.resturentSelectionStrategy = resturentSelectionStrategy;
        this.allResturants = new ArrayList<>();
        this.resturantMap = new ConcurrentHashMap<>();
    }

    public boolean addResturant(Resturant resturant) {
        this.allResturants.add(resturant);
        this.resturantMap.putIfAbsent(resturant.id, resturant);
        return true;
    }

    public void addMenuItems(MenuItems menuItems, String resturantId) {

        Resturant resturant = resturantMap.get(resturantId);
        resturant.menuItems.add(menuItems);

    }

    public List<Resturant> fetchAllResturantsToOrder(List<MenuItems> menuItems) throws NoResturantsFound {
        List<Resturant> resturants = resturentSelectionStrategy.getResturants(this.allResturants, menuItems);

        if(resturants.isEmpty()) {
            throw new NoResturantsFound("No resturant available with given search conditions");
        }
        for(Resturant resturant : resturants) {
            System.out.println("Resturant " + resturant.location + "processing cap " + resturant.processingCapacity);
        }
        return resturants;
    }

    public Optional<Resturant> getResturentById(String id){
        return resturantMap.get(id) == null ? Optional.empty() : Optional.of(resturantMap.get(id));
    }

    public List<Order> getAllOrdersCompletedByResturant(String resturantId){

        Resturant resturant = resturantMap.get(resturantId);

        Lock lock = resturant.lock;
        lock.lock();
        try {
            List<Order> resturantOrders = resturant.completedAndInProcessOrders;

            List<Order> result = new ArrayList<>();
            for (Order order : resturantOrders) {
                if (order.orderStatus.equals(OrderStatus.DISPATCHED)) {
                    result.add(order);
                }
            }
            return result;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }

    }
}
