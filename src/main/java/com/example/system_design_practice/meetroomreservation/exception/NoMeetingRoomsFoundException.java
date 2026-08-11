package com.example.system_design_practice.meetroomreservation.exception;

public class NoMeetingRoomsFoundException extends Exception {

    public NoMeetingRoomsFoundException(String message){
        super(message);
    }
}
