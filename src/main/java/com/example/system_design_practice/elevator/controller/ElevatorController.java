package com.example.system_design_practice.elevator.controller;

import com.example.system_design_practice.elevator.model.Elevator;

import java.util.List;

public class ElevatorController {

    private static volatile ElevatorController instance;


    private ElevatorController() {

    }

    public synchronized static ElevatorController getInstance(){

        if(instance == null){
            synchronized(ElevatorController.class) {
                instance = new ElevatorController();
            }
        }
        return instance;
    }

    public List<Elevator> elevatorList;


}
