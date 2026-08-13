package com.example.system_design_practice.zomato.stretagy;

import com.example.system_design_practice.zomato.model.MenuItems;
import com.example.system_design_practice.zomato.model.Resturant;

import java.util.List;

public interface ResturentSelectionStrategy {

    List<Resturant> getResturants(List<Resturant> resturants, List<MenuItems> menuItems);
}
