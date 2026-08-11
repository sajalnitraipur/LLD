package com.example.system_design_practice.meetroomreservation.service;

import com.example.system_design_practice.meetroomreservation.model.Booking;
import com.example.system_design_practice.meetroomreservation.model.Employee;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EmployeeService {

    Map<String , Employee> employeeMap;

    public EmployeeService (){
        this.employeeMap = new ConcurrentHashMap<>();
    }

    public void addBookingToEmployee(String empId, Booking booking) {

        employeeMap.get(empId).bookingList.add(booking);
    }

    public void addEmployee(Employee e){
        employeeMap.putIfAbsent(e.id, e);
    }
}
