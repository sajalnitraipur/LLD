package com.example.system_design_practice.elevator.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Request {

    public int requestedFloor;
    public DirectionEnum directionEnum;

    public Request(int floor, DirectionEnum dir) {
        this.requestedFloor = floor;
        this.directionEnum = dir;
    }
}
