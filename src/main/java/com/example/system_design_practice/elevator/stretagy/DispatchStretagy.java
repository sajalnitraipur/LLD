package com.example.system_design_practice.elevator.stretagy;

import com.example.system_design_practice.elevator.model.Elevator;
import com.example.system_design_practice.elevator.model.Request;

import java.util.List;

public interface DispatchStretagy {

    Elevator dispatchElevator(List<Elevator> elevatorList, Request request);
}
