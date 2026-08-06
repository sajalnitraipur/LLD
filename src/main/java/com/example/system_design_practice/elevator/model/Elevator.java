package com.example.system_design_practice.elevator.model;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;

public class Elevator implements Runnable{

    public int id;

    public AtomicInteger currentFloor;

    public DirectionEnum currentDir;

    public ConcurrentSkipListSet<Integer> upRequest;

    public ConcurrentSkipListSet<Integer> downRequest;

    public Elevator(int id){
        this.id = id;
        this.currentFloor = new AtomicInteger(0);
        this.currentDir = DirectionEnum.IDLE;
        this.upRequest = new ConcurrentSkipListSet<>();
        this.downRequest = new ConcurrentSkipListSet<>((a, b) -> b-a);// desc
    }

    public void addRequest(Request request) {
        if(request.getRequestedFloor() == this.currentFloor.get()) {
            throw new RuntimeException("Cannot process this request");
        }
        if(request.getRequestedFloor() > this.currentFloor.get()) {
            upRequest.add(request.getRequestedFloor());
        }else{
            downRequest.add(request.getRequestedFloor());
        }

        if(this.currentDir == DirectionEnum.IDLE) {
            if(request.getRequestedFloor() > currentFloor.get()){
                currentDir = DirectionEnum.UP;
            }else{
                currentDir = DirectionEnum.DOWN;
            }
        }
    }


    @Override
    public void run() {

        try {
            processRequest();
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

    }

    public void processRequest() throws InterruptedException {

        if(currentDir == DirectionEnum.UP || currentDir == DirectionEnum.IDLE) {
            processUpRequest();
            processDownRequest();
        }else{
            processDownRequest();
            processUpRequest();
        }


    }

    private void processDownRequest() throws InterruptedException {

        while(!this.downRequest.isEmpty()) {
            int nextFloor = downRequest.pollFirst();
            move(nextFloor);
        }
        if(!upRequest.isEmpty()) {
            this.currentDir = DirectionEnum.UP;
        }

    }

    private void move(int nextFloor) throws InterruptedException {

        System.out.println("Moving from " + currentFloor + "to floor " + nextFloor);

        Thread.sleep(1000L);
        this.currentFloor.getAndSet(nextFloor);

    }

    private void processUpRequest() throws InterruptedException {

        while(!this.upRequest.isEmpty()) {
            int nextFloor = upRequest.pollFirst();
            move(nextFloor);
        }
        if(!downRequest.isEmpty()) {
            this.currentDir = DirectionEnum.DOWN;
        }
    }
}
