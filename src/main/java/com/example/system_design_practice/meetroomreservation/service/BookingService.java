package com.example.system_design_practice.meetroomreservation.service;

import com.example.system_design_practice.meetroomreservation.model.Booking;
import com.example.system_design_practice.meetroomreservation.model.BookingStatus;
import com.example.system_design_practice.meetroomreservation.model.TimeSlot;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BookingService {

    public Map<Integer, Booking> bookingMap;

    public BookingService() {
        this.bookingMap = new ConcurrentHashMap<>();
    }

    public Booking createBooking(String empId, String roomId, TimeSlot timeSlot) {

        Booking booking = new Booking(empId, roomId, timeSlot);

        bookingMap.putIfAbsent(Booking.idGenerator.get(), booking);

        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        return bookingMap.computeIfPresent(Integer.valueOf(bookingId), (k, booking) -> {
            booking.bookingStatus =BookingStatus.CANCELLED;
            return booking;
        }) != null;
    }

    public Booking getBookingById(int bookingId){
        return bookingMap.get(bookingId);
    }
}
