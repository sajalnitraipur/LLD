package com.example.system_design_practice.elevator.service;

import com.example.system_design_practice.elevator.model.Direction;
import com.example.system_design_practice.elevator.model.Elevator;
import com.example.system_design_practice.elevator.model.Request;
import com.example.system_design_practice.elevator.stretagy.DispatchStretagy;
import com.example.system_design_practice.elevator.stretagy.NearestDispatchStretagy;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ElevatorService {

    private final DispatchStretagy dispatchStretagy;
    public final CopyOnWriteArrayList<Elevator> elevatorList;
    public Map<Integer, Elevator> elevatorMap;

    public ElevatorService(List<Elevator> elevatorList) {
        this.dispatchStretagy = new NearestDispatchStretagy();
        this.elevatorList = new CopyOnWriteArrayList<>(elevatorList);
        this.elevatorMap = new ConcurrentHashMap<>();

        for(Elevator elevator : elevatorList) {
            addElevator(elevator);
        }
    }


    public void addExternalRequest(Request request) {
        Elevator elevator = dispatchStretagy.dispatchElevator(this.elevatorList, request);
        elevator.processRequest(request);
    }

    public void addInternalRequest(int elevatorId, Request request) {

        Elevator elevator = elevatorMap.get(elevatorId);

        if(request.requestedFloor >= elevator.floor.get()) {
            request.direction = Direction.UP;
        }else{
            request.direction = Direction.DOWN;
        }
        elevator.processRequest(request);
    }

    public void addElevator(Elevator elevator) {
        this.elevatorList.add(elevator);
        this.elevatorMap.putIfAbsent(elevator.id, elevator);
    }


}
