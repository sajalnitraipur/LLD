package com.example.system_design_practice.elevator.model;

public class Request {

    public Direction direction;
    public int requestedFloor;

    public Request(Direction direction, int floor){
        this.direction = direction;
        this.requestedFloor = floor;
    }
}
