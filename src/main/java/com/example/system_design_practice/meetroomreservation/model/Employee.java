package com.example.system_design_practice.meetroomreservation.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Employee {

    public String id;
    public String name;
    public String email;
    public List<Booking> bookingList;

    public Employee(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.bookingList = new CopyOnWriteArrayList<>();
    }
}
