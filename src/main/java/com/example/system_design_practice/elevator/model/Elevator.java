package com.example.system_design_practice.elevator.model;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Elevator implements Runnable {

    public int id;
    public final AtomicInteger floor;
    public final AtomicReference<Direction> directionAtomicReference;
    public ConcurrentSkipListSet<Integer> upRequest;
    public ConcurrentSkipListSet<Integer> downRequest;

    public Elevator(int id) {
        this.floor = new AtomicInteger(0);
        this.directionAtomicReference = new AtomicReference<>(Direction.IDLE);
        this.id = id;
        this.upRequest = new ConcurrentSkipListSet<>();
        this.downRequest = new ConcurrentSkipListSet<>((a,b) -> b-a);
    }


    @Override
    public void run() {

        while(true){
            process();
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void processRequest(Request request) {

        if(request.requestedFloor == floor.get()) {
            if(!this.directionAtomicReference.get().equals(Direction.IDLE)) {
                throw new RuntimeException("Invalid request");
            }
            upRequest.add(request.requestedFloor);
        }

        else if(request.requestedFloor > floor.get()){
           upRequest.add(request.requestedFloor);
        } else{
            downRequest.add(request.requestedFloor);
        }

    }

    private void process() {

        if(directionAtomicReference.get().equals(Direction.UP)
                || directionAtomicReference.get().equals(Direction.IDLE)) {
            processUpRequest();
            processDownRequest();
        }
        else {
            processDownRequest();
            processUpRequest();
        }

        if(upRequest.isEmpty() && downRequest.isEmpty()) {
            this.directionAtomicReference.set(Direction.IDLE);
        }

    }

    private void processDownRequest() {

        while(!downRequest.isEmpty()) {

            int currFloor = this.floor.get();

            int destFloor = downRequest.pollFirst();

            System.out.println("Elevator " + this.id + " Moving from " + currFloor + " to floor " + destFloor);

            try {
                Thread.sleep(Math.abs(destFloor - currFloor) * 500L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            this.floor.getAndSet(destFloor);
        }

        this.directionAtomicReference.getAndSet(Direction.UP);

    }

    private void processUpRequest() {

        while(!upRequest.isEmpty()) {

            int currFloor = this.floor.get();

            int destFloor = upRequest.pollFirst();

            System.out.println("Elevator " + this.id + " Moving from " + currFloor + " to floor " + destFloor);

            try {
                Thread.sleep(Math.abs(destFloor - currFloor) * 500L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            this.floor.getAndSet(destFloor);
        }

        this.directionAtomicReference.getAndSet(Direction.DOWN);
    }
}
