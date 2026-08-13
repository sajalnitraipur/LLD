package com.example.system_design_practice.elevator.stretagy;

import com.example.system_design_practice.elevator.model.Direction;
import com.example.system_design_practice.elevator.model.Elevator;
import com.example.system_design_practice.elevator.model.Request;

import java.util.List;

public class NearestDispatchStretagy implements DispatchStretagy {
    @Override
    public Elevator dispatchElevator(List<Elevator> elevatorList, Request request) {
        Elevator elevator = null;
        int distance  = Integer.MAX_VALUE;

        for(Elevator elevator1 : elevatorList) {


            if(elevator1.floor.get() < request.requestedFloor &&
                    !elevator1.directionAtomicReference.get().equals(Direction.DOWN)
            || elevator1.floor.get() > request.requestedFloor &&
                    !elevator1.directionAtomicReference.get().equals(Direction.UP)) {

                if(Math.abs(elevator1.floor.get() - request.requestedFloor) < distance) {
                    elevator = elevator1;
                    distance = Math.min(distance, Math.abs(elevator1.floor.get() - request.requestedFloor));
                }

            }

        }
        if(elevator != null){
            return elevator;
        }
        return elevatorList.get(0);
    }
}
