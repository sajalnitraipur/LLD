package com.example.system_design_practice.elevator.service;

import com.example.system_design_practice.elevator.model.DirectionEnum;
import com.example.system_design_practice.elevator.model.Elevator;
import com.example.system_design_practice.elevator.model.Request;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor

@Getter
@Setter
public class ElevatorService {

    public List<Elevator> elevatorList;

    public int noOfElevator;

    public final DispatcherStrategy dispatcherStrategy;

    public ElevatorService(int n){

        this.dispatcherStrategy = new NearestDispatcherStrategy();
        this.noOfElevator = n;

        for(int i = 1; i<=n ;i++){
            Elevator e = new Elevator(i);
            new Thread(e).start();
        }
    }

    public void addInternalRequest(int elevatorId, int targetFloor) {

        Optional<Elevator> elevatorOptional = elevatorList.stream()
                .filter(e-> e.id == elevatorId).findFirst();
        if(elevatorOptional.isPresent()) {
            DirectionEnum dir = DirectionEnum.IDLE;
            if (elevatorOptional.get().currentFloor.get() > targetFloor) {
                dir = DirectionEnum.UP;
            }else{
                dir = DirectionEnum.DOWN;
            }
            Request request = new Request(targetFloor, dir);

            elevatorOptional.ifPresent(elevator -> elevator.addRequest(request));
        }

    }

    public void addExternalRequest(Request request) {

        Optional<Elevator> optimalElevator = this.getDispatcherStrategy().getOptimalElevator(
                this.elevatorList);
        optimalElevator.ifPresent(elevator -> elevator.addRequest(request));

    }


}
