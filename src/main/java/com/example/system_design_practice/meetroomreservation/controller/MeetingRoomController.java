package com.example.system_design_practice.meetroomreservation.controller;

import com.example.system_design_practice.meetroomreservation.model.Employee;
import com.example.system_design_practice.meetroomreservation.model.MeetingRoom;
import com.example.system_design_practice.meetroomreservation.repository.MeetingRoomRepository;
import com.example.system_design_practice.meetroomreservation.service.BookingService;
import com.example.system_design_practice.meetroomreservation.service.EmployeeService;
import com.example.system_design_practice.meetroomreservation.service.MeetingRoomService;

public class MeetingRoomController {

    Employee e1 = new Employee("1", "sajal", "sajal.nitraipur@gmail.com");
    Employee e2 = new Employee("2", "ujjawal", "ujjawal@gmail.com");

    MeetingRoomService meetingRoomService = new MeetingRoomService(
            new MeetingRoomRepository(), new BookingService(), new EmployeeService());

    //meetingRoomService.addMeetingRoom(new MeetingRoom())

}
