package com.example.system_design_practice.parking_lot;

import java.util.*;

public class Solution implements Q07ParkingLotInterface {
    private Helper07 helper;
    public Solution(){}

    public void init(Helper07 helper, Integer [][][] parking) {
        this.helper=helper;
        // helper.println("parking lot initialized");
    }
    // returns spotId, e.g. 2-0-11 which is parking spot at parking[2][0][11]
    public String park(int vehicleType, String vehicleNumber,
                       String ticketId, int parkingStrategy){
        return "";
    }
    // spotId : 2-0-11 which is parking spot at parking[2][0][11]
    public boolean removeVehicle(String spotId){
        return false;
    }

    // query is either vehicleNumber or ticketId
    public String searchVehicle(String query){
        return "";
    }

    public int getFreeSpotsCount(int floor, int vehicleType){
        return 0;
    }
}

// uncomment below code in case you are using your local ide and
// comment it back again back when you are pasting completed solution in the online CodeZym editor
// this will help avoid unwanted compilation errors and get method autocomplete in your local code editor.

 interface Q07ParkingLotInterface {
 void init(Helper07 helper, Integer [][][] parking);
 String park(int vehicleType, String vehicleNumber, String ticketId, int parkingStrategy);
 boolean removeVehicle(String spotId);
 String searchVehicle(String query);
 int getFreeSpotsCount(int floor, int vehicleType);
 }

 class Helper07{
 void print(String s){System.out.print(s);} void println(String s){print(s+"\n");}
 }
