package com.example.system_design_practice.elevator;

import com.example.system_design_practice.elevator.model.Direction;
import com.example.system_design_practice.elevator.model.Elevator;
import com.example.system_design_practice.elevator.model.Request;
import com.example.system_design_practice.elevator.service.ElevatorService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class Controller {

    public static void main(String[] args) throws InterruptedException {

        List<Elevator> elevatorList = new CopyOnWriteArrayList<>();

        ExecutorService es = Executors.newFixedThreadPool(3);

        for(int i =1; i<=3; i++){
            Elevator elevator = new Elevator(i);
            es.submit(elevator);
            elevatorList.add(elevator);
        }

        ElevatorService elevatorService = new ElevatorService(elevatorList);

        elevatorService.addExternalRequest(new Request(Direction.UP, 5));
        Thread.sleep(5000L);

        elevatorService.addExternalRequest(new Request(Direction.UP, 1));
        Thread.sleep(5000L);

        elevatorService.addExternalRequest(new Request(Direction.UP, 2));
        Thread.sleep(5000L);

        elevatorService.addExternalRequest(new Request(Direction.DOWN, -1));
        Thread.sleep(5000L);

        elevatorService.addInternalRequest(1, new Request(null, 4));
        Thread.sleep(10000L);

    }
}
