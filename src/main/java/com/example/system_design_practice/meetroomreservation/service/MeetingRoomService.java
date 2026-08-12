package com.example.system_design_practice.meetroomreservation.service;

import com.example.system_design_practice.meetroomreservation.exception.NoMeetingRoomsFoundException;
import com.example.system_design_practice.meetroomreservation.model.Booking;
import com.example.system_design_practice.meetroomreservation.model.MeetingRoom;
import com.example.system_design_practice.meetroomreservation.model.TimeSlot;
import com.example.system_design_practice.meetroomreservation.repository.MeetingRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.locks.Lock;

@Service
public class MeetingRoomService {

    private final MeetingRoomRepository meetingRoomRepository;
    private final BookingService bookingService;
    private final EmployeeService employeeService;

    public MeetingRoomService(MeetingRoomRepository meetingRoomRepository, BookingService bookingService
    ,EmployeeService employeeService) {
        this.meetingRoomRepository = meetingRoomRepository;
        this.bookingService = bookingService;
        this.employeeService = employeeService;
    }


    public List<MeetingRoom> getAvailableMeetingRooms(TimeSlot timeSlot) throws NoMeetingRoomsFoundException {

        List<MeetingRoom> meetingRooms = meetingRoomRepository.getAllMeetingRoomsAvailableBetween(timeSlot);

        if(meetingRooms.isEmpty()){
            throw new NoMeetingRoomsFoundException("No meeting Rooms are Available in this slot");
        }

        return meetingRooms;
    }

    public boolean bookMeetingRoom(String empId, String roomId, TimeSlot timeSlot) {

        Optional<MeetingRoom> meetingRoomOptional = meetingRoomRepository.getMeetRoomById(roomId);

        if(meetingRoomOptional.isEmpty()) {
            return false;
        }

        Lock lock = meetingRoomOptional.get().lock;


        lock.lock();

        try{
        boolean isSlotAvailable = checkSlot(meetingRoomOptional.get(), timeSlot);


        if(!isSlotAvailable) {
            System.out.println("Room already booked by another emp :");
            return false;
        }

            Booking booking = bookingService.createBooking(empId, roomId, timeSlot);
            employeeService.addBookingToEmployee(empId, booking);
            meetingRoomOptional.get().bookedTimeSlot.add(booking.timeSlot);
            System.out.println("Room Successfully booked by empId  " + booking.empId + "and roomId: " + booking.meetingRoomId);
            return true;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }

    }

    private boolean checkSlot(MeetingRoom meetingRoom, TimeSlot timeSlot) {
        if(meetingRoom.bookedTimeSlot.isEmpty()){
            return true;
        }
        for (TimeSlot bookedSlot : meetingRoom.bookedTimeSlot) {

            if (bookedSlot.startDateTime.isBefore(timeSlot.endDateTime)
                    && bookedSlot.endDateTime.isAfter(timeSlot.startDateTime)) {
                return false;
            }
        }
        return true;

    }

    public void addMeetingRoom(MeetingRoom meetingRoom) {
        meetingRoomRepository.addMeetingRoom(meetingRoom);
    }
}
