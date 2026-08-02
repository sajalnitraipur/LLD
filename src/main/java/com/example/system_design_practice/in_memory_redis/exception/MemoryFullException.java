package com.example.system_design_practice.in_memory_redis.exception;

public class MemoryFullException extends RuntimeException{

    public MemoryFullException(String message){
        super(message);
    }
}
