package com.example.system_design_practice.zomato.controller;

import com.example.system_design_practice.zomato.exception.NoResturantsFound;
import com.example.system_design_practice.zomato.model.MenuItems;
import com.example.system_design_practice.zomato.model.Order;
import com.example.system_design_practice.zomato.model.Resturant;
import com.example.system_design_practice.zomato.service.OrderService;
import com.example.system_design_practice.zomato.service.ResturantService;
import com.example.system_design_practice.zomato.stretagy.FindByProcessingCapacity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FoodDeliveryController {


    public static void main(String[] args) {

        ResturantService resturantService = new ResturantService(new FindByProcessingCapacity());
        OrderService orderService = new OrderService(resturantService);

        Resturant resturant1 = new Resturant("1", "indranagar", 3);

        Resturant resturant2 = new Resturant("2", "koramangala", 4);


        MenuItems menuItems1 = new MenuItems("paneer butter masala", "paneer", 350);
        MenuItems menuItems2 = new MenuItems("paneer pasanda", "paneer", 450);

        MenuItems menuItems3 = new MenuItems("chicken butter masala", "chicken", 550);
        MenuItems menuItems4 = new MenuItems("chicken pasanda", "chicken", 650);

        resturantService.addResturant(resturant1);

        resturantService.addResturant(resturant2);

        resturantService.addMenuItems(menuItems1, "1");
        resturantService.addMenuItems(menuItems2, "1");
        resturantService.addMenuItems(menuItems3, "1");
        resturantService.addMenuItems(menuItems4, "1");
        resturantService.addMenuItems(menuItems1, "2");
        resturantService.addMenuItems(menuItems2, "2");
        resturantService.addMenuItems(menuItems3, "2");
        resturantService.addMenuItems(menuItems4, "2");

        Map<MenuItems, Integer> menuItemsQuantityMap = new HashMap<>();
        menuItemsQuantityMap.putIfAbsent(menuItems1, 2);
        menuItemsQuantityMap.putIfAbsent(menuItems3, 4);
        Order order = new Order(menuItemsQuantityMap, "1");

        try {
            orderService.placeOrder(order);
            orderService.dispatchOrder(order.orderId);
            //orderService.placeOrder(order);
            List<MenuItems> menuItemsList = new ArrayList<>();
            menuItemsList.add(menuItems1);
            menuItemsList.add(menuItems2);
            List<Resturant> resturants = resturantService.fetchAllResturantsToOrder(menuItemsList);

        } catch (NoResturantsFound e) {
            throw new RuntimeException(e);
        }




    }



}
