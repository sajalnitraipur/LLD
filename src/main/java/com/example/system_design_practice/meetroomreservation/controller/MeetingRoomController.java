package com.example.system_design_practice.meetroomreservation.controller;

import com.example.system_design_practice.meetroomreservation.exception.NoMeetingRoomsFoundException;
import com.example.system_design_practice.meetroomreservation.model.Employee;
import com.example.system_design_practice.meetroomreservation.model.MeetingRoom;
import com.example.system_design_practice.meetroomreservation.model.TimeSlot;
import com.example.system_design_practice.meetroomreservation.repository.MeetingRoomRepository;
import com.example.system_design_practice.meetroomreservation.service.BookingService;
import com.example.system_design_practice.meetroomreservation.service.EmployeeService;
import com.example.system_design_practice.meetroomreservation.service.MeetingRoomService;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

@Controller
public class MeetingRoomController {


    public static void main(String[] args) {

        Employee e1 = new Employee("1", "sajal", "sajal.nitraipur@gmail.com");
        Employee e2 = new Employee("2", "ujjawal", "ujjawal@gmail.com");

        EmployeeService employeeService = new EmployeeService();

        employeeService.addEmployee(e1);
        employeeService.addEmployee(e2);
        MeetingRoomService meetingRoomService = new MeetingRoomService(
                new MeetingRoomRepository(), new BookingService(), employeeService);

        meetingRoomService.addMeetingRoom(new MeetingRoom("1", "potanza", "gcc", 100));
        meetingRoomService.addMeetingRoom(new MeetingRoom("2", "ecopia", "gcc", 200));
        meetingRoomService.addMeetingRoom(new MeetingRoom("3", "turanza", "gcc", 300));

        LocalDateTime start = LocalDateTime.of(LocalDate.of(2026, Month.AUGUST, 12),
                LocalTime.of(9, 0));
        LocalDateTime end = LocalDateTime.of(LocalDate.of(2026, Month.AUGUST, 12),
                LocalTime.of(10, 0));

        meetingRoomService.bookMeetingRoom("1", "1",
                new TimeSlot(start, end));
        meetingRoomService.bookMeetingRoom("2", "1",
                new TimeSlot(start, end));

        List<MeetingRoom> meetingRoomList = new ArrayList<>();

        try {
            meetingRoomList = meetingRoomService.getAvailableMeetingRooms(new TimeSlot(start, end));
            for(var room : meetingRoomList){
                System.out.println(room.id);
            }
        } catch (NoMeetingRoomsFoundException e) {
            throw new RuntimeException(e);
        }

    }



}
