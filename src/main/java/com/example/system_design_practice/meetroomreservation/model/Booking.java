package com.example.system_design_practice.meetroomreservation.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Booking {


    public static final AtomicInteger idGenerator = new AtomicInteger(0);

    public String empId;

    public String meetingRoomId;

    public TimeSlot timeSlot;

    public BookingStatus bookingStatus;


    public Booking(String empId, String meetingRoomId, TimeSlot timeSlot) {
        this.empId = empId;
        this.meetingRoomId = meetingRoomId;
        this.timeSlot = timeSlot;
        this.bookingStatus = BookingStatus.ACTIVE;
        idGenerator.getAndIncrement();
    }
}
