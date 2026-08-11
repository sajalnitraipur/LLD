package com.example.system_design_practice.meetroomreservation.repository;

import com.example.system_design_practice.meetroomreservation.model.MeetingRoom;
import com.example.system_design_practice.meetroomreservation.model.TimeSlot;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MeetingRoomRepository {

    public List<MeetingRoom> meetingRooms;
    public Map<String , MeetingRoom> meetingRoomMap;

    public MeetingRoomRepository(){
        this.meetingRooms = new CopyOnWriteArrayList<>();
        this.meetingRoomMap = new ConcurrentHashMap<>();
    }

    public void addMeetingRoom(MeetingRoom meetingRoom) {
        meetingRooms.add(meetingRoom);
        meetingRoomMap.putIfAbsent(meetingRoom.id, meetingRoom);
    }

    public List<MeetingRoom> getAllMeetingRoomsAvailableBetween(TimeSlot timeSlot) {

        List<MeetingRoom> allAvailableRooms = new CopyOnWriteArrayList<>();
        meetingRooms.forEach(meetingRoom ->  {
            meetingRoom.bookedTimeSlot.forEach(bookedSlot -> {
                if(timeSlot.startDateTime.isAfter(bookedSlot.endDateTime)
                || timeSlot.endDateTime.isBefore(bookedSlot.startDateTime)) {
                    allAvailableRooms.add(meetingRoom);
                }
            });
        });
        return allAvailableRooms;

    }

    public Optional<MeetingRoom> getMeetRoomById(String id){
        return !meetingRoomMap.containsKey(id) ? Optional.empty() : Optional.of(meetingRoomMap.get(id));

    }


}
