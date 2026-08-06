package com.example.system_design_practice.elevator.service;

import com.example.system_design_practice.elevator.model.Elevator;

import java.util.List;
import java.util.Optional;

public class NearestDispatcherStrategy implements DispatcherStrategy {

//    List<Elevator> elevatorList;
//    public NearestDispatcherStrategy(List<Elevator> elevatorList) {
//        this.elevatorList = elevatorList;
//
//    }

    @Override
    public Optional<Elevator> getOptimalElevator(List<Elevator> elevatorList) {
        return Optional.empty();
    }
}
