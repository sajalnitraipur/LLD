package com.example.system_design_practice.zomato.stretagy;

import com.example.system_design_practice.zomato.model.MenuItems;
import com.example.system_design_practice.zomato.model.Resturant;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FindByProcessingCapacity implements ResturentSelectionStrategy{

    @Override
    public List<Resturant> getResturants(List<Resturant> resturants, List<MenuItems> menuItems) {
        List<Resturant> selectedResturants = new ArrayList<>();

        int maxCapacity = menuItems.size();

        for(Resturant resturant : resturants) {

            if(resturant.processingCapacity > maxCapacity) {

                List<MenuItems> items = resturant.menuItems;

                for(MenuItems item : menuItems) {
                    if(!items.contains(item)) {
                        continue;
                    }
                }

                selectedResturants.add(resturant);
            }
        }
        return selectedResturants;
    }
}
