package com.example.system_design_practice.splitwise.model;

public class ExpenseMetaData {

    public String latitude;
    public String longitude;

    public String reason;

    public ExpenseMetaData(String latitude, String longitude, String reason){
        this.latitude = latitude;
        this.longitude = longitude;
        this.reason = reason;
    }
}
