package com.example.system_design_practice.meetroomreservation.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MeetingRoom {

    public String id;
    public String name;
    public String location;
    public int capacity;
    public List<TimeSlot> bookedTimeSlot;
    public Lock lock;

    public MeetingRoom(String id, String name, String location, int capacity){
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.bookedTimeSlot = new CopyOnWriteArrayList<>();
        this.lock = new ReentrantLock();
    }
}
