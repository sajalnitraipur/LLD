package com.example.system_design_practice.meetroomreservation.model;

import java.time.LocalDateTime;

public class TimeSlot {

    public LocalDateTime startDateTime;
    public LocalDateTime endDateTime;

    public TimeSlot(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

}
