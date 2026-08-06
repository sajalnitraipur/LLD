package com.example.system_design_practice.elevator.service;

import com.example.system_design_practice.elevator.model.Elevator;

import java.util.List;
import java.util.Optional;

public interface DispatcherStrategy {

    Optional<Elevator> getOptimalElevator(List<Elevator> elevatorList);
}
